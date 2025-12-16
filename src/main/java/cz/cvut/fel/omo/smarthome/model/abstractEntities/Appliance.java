package cz.cvut.fel.omo.smarthome.model.abstractEntities;

import cz.cvut.fel.omo.smarthome.model.eventLogic.Event;
import cz.cvut.fel.omo.smarthome.model.observer.Observer;
import cz.cvut.fel.omo.smarthome.model.proxy.ApplianceInterface;
import cz.cvut.fel.omo.smarthome.model.proxy.ApplianceProxy;
import cz.cvut.fel.omo.smarthome.model.state.*;
import cz.cvut.fel.omo.smarthome.model.strategy.NormalPowerStrategy;
import cz.cvut.fel.omo.smarthome.model.strategy.PowerConsumptionStrategy;
import cz.cvut.fel.omo.smarthome.model.strategy.PowerSavingStrategy;
import cz.cvut.fel.omo.smarthome.model.visitor.ConsumptionVisitorInterface;
import cz.cvut.fel.omo.smarthome.simulation.Room;
import lombok.Getter;
import lombok.Setter;
import lombok.extern.java.Log;

import java.util.ArrayList;
import java.util.List;
import java.util.PriorityQueue;
import java.util.Queue;

/**
 * Represents an abstract electrical appliance in the smart home.
 * Contains core logic for power consumption strategies and state management.
 * This is a key class implementing several design patterns: State, Strategy, Proxy, Observer, and Visitor.
 */
@Getter
@Setter
@Log
public abstract class Appliance extends HouseholdItem implements ApplianceInterface, PowerConsumption, Observer {

    /**
     * A flag tracking whether the appliance was used in the current simulation tick
     * to prevent multiple usages within a single step.
     */
    private boolean wasUsedThisTick = false;
    /** Total energy consumed since the start of the simulation. */
    private double totalEnergyConsumed = 0;
    /** The active strategy for calculating power consumption (Normal, PowerSaving, etc.). */
    private PowerConsumptionStrategy powerStrategy;
    /** The consumption threshold for switching to the power saving strategy. If total consumption exceeds this, we try to save power! */
    private static final int POWER_SAVING_THRESHOLD = 25;
    /** The base power consumption of the appliance (kW/tick). */
    protected double powerConsumption;
    /** A queue of pending events that the appliance couldn't process immediately (Priority Queue). */
    protected Queue<Event> todoList;
    /** A list of events that have already been handled by this appliance. */
    protected final List<Event> handledEvents;
    /** The current state of the appliance (On, Off, Broken, etc.). Implements the State pattern. */
    private ApplianceState state = new ApplianceOffState();

    /**
     * Constructs a new Appliance.
     *
     * @param name             The name of the appliance.
     * @param manufacturer     The manufacturer.
     * @param model            The model.
     * @param room             The room location.
     * @param powerConsumption The base power consumption (kW/tick).
     */
    protected Appliance(String name, String manufacturer, String model, Room room, double powerConsumption) {
        super(name, manufacturer, model, room);
        this.handledEvents = new ArrayList<>();
        this.todoList = new PriorityQueue<>();
        // Starts with the normal power strategy by default
        this.powerStrategy = new NormalPowerStrategy();
        this.powerConsumption = powerConsumption;
    }

    /**
     * Implements the Visitor pattern: accepts the consumption visitor.
     * This method specifically delegates to the visitor's {@code visit(Appliance)} method.
     *
     * @param visitor The consumption visitor interface.
     */
    @Override
    public void accept(ConsumptionVisitorInterface visitor) {
        visitor.visit(this);
    }

    /**
     * Receives an event (implementation of the Observer pattern).
     * If the appliance is currently busy (was used this tick), the event is added to the {@code todoList}.
     * Otherwise, it is processed immediately.
     *
     * @param event The received event.
     */
    @Override
    public void update(Event event) {
        log.info("APPLIANCE (" + getName() + "): Received event: " + event.getEventType());

        if (this.wasUsedThisTick) {
            log.info("    APPLIANCE (" + getName() + "): Busy. Adding to to-do list.");
            this.todoList.add(event);
        } else {
            this.setUsedThisTick(true);
            log.info("    APPLIANCE (" + getName() + "): Free. Processing event now.");
            processEvent(event);
        }
    }

    /**
     * Logic executed in every simulation step (tick).
     * This handles:
     * 1. Continuous energy consumption and lifetime decrease if the appliance is ON.
     * 2. Processing a pending event from the {@code todoList} if the appliance becomes free.
     */
    public void updateSimulationTick() {
        // Only ON devices consume power continuously
        if (this.state instanceof ApplianceOnState) {
            this.updatePowerUsageAndLifetime();
        }

        // If not busy, check the queue for old tasks
        if (!wasUsedThisTick && !todoList.isEmpty()) {
            Event eventToProcess = todoList.poll();
            log.info("APPLIANCE (" + getName() + "): Processing old task from queue: " + eventToProcess.getEventType());

            this.use();
            processEvent(eventToProcess);
        }
    }

    /**
     * Marks the current action as complete.
     * This acts as a hook for concrete subclasses to wrap up operations.
     */
    public void completeCurrentAction() {
        log.info("APPLIANCE (" + getName() + "): Completed current action.");
    }

    /**
     * Abstract method for processing a specific event type.
     * The concrete implementation depends on the specific appliance type.
     *
     * @param event The event to process.
     */
    protected abstract void processEvent(Event event);

    /**
     * Calculates the current power consumption based on the active strategy (Strategy pattern).
     *
     * @return The power consumption value (kW/tick).
     */
    @Override
    public double getPowerConsumption() {
        return powerStrategy.calculateConsumption(this.powerConsumption);
    }

    /**
     * Updates the total energy consumed and decreases the usage lifetime.
     * If {@code totalEnergyConsumed} exceeds the {@code POWER_SAVING_THRESHOLD},
     * the consumption strategy is switched to {@code PowerSavingStrategy}.
     */
    @Override
    public void updatePowerUsageAndLifetime() {
        double currentConsumption = getPowerConsumption();
        this.totalEnergyConsumed += currentConsumption;
        decreaseUsageLifetime();

        if (this.totalEnergyConsumed > POWER_SAVING_THRESHOLD && !(powerStrategy instanceof PowerSavingStrategy)) {
            log.info("!!! " + getName() + " exceeded consumption threshold. Switching to POWER SAVING MODE !!!");
            this.setPowerStrategy(new PowerSavingStrategy());
        }
    }

    /**
     * Turns the appliance on. State transition is delegated to the current state object (State pattern).
     */
    public void turnOn() {
        this.state = state.turnOn(this);
    }

    /**
     * Turns the appliance off. State transition is delegated to the current state object (State pattern).
     */
    public void turnOff() {
        this.state = state.turnOff(this);
    }

    /**
     * Uses the appliance. If the appliance is currently off, it automatically turns on.
     * The action is delegated to the current state object (State pattern).
     */
    public void use() {
        if (this.state instanceof ApplianceOffState) {
            log.info("Auto-turning on " + getName() + " for usage.");
            this.turnOn();
        }
        this.state = state.use(this);
    }

    /**
     * Repairs the appliance. The action is delegated to the current state object (State pattern).
     */
    @Override
    public void repair() {
        this.state = state.repair(this);
    }

    /**
     * Decreases the remaining usage lifetime by one unit.
     */
    public void decreaseUsageLifetime() {
        int current = getUsageLifetime();
        setUsageLifetime(current - 1);
    }

    /**
     * Checks if the appliance is available for use (i.e., it is Off or On).
     *
     * @return {@code true} if available, {@code false} otherwise.
     */
    public boolean isAvailable() {
        return this.state instanceof ApplianceOffState || this.state instanceof ApplianceOnState;
    }

    /**
     * Checks if the appliance is broken.
     *
     * @return {@code true} if broken (ApplianceBrokenState), {@code false} otherwise.
     */
    public boolean isBroken() {
        return this.state instanceof ApplianceBrokenState;
    }

    /**
     * Checks if the appliance is off.
     *
     * @return {@code true} if off (ApplianceOffState), {@code false} otherwise.
     */
    public boolean isOff() {
        return this.state instanceof ApplianceOffState;
    }

    /**
     * Performs an instant action using a Proxy object (Proxy pattern).
     * This is useful for direct method calls, ensuring auto-on if the appliance is off,
     * but preventing action if the appliance is already busy this tick.
     *
     * @return {@code true} if the action was successfully performed, {@code false} if busy.
     */
    protected boolean performInstantAction() {
        if (this.wasUsedThisTick) {
            log.info(getName() + " was already used this tick. Cannot perform instant action.");
            return false;
        }

        // Creating a Proxy to delegate the call (good for lazy initialization or access control, here used for consistent usage logic)
        ApplianceInterface proxy = new ApplianceProxy(this);
        if (this.isOff()) {
            log.info("Auto-turning on " + getName() + " to perform action.");
            proxy.turnOn();
        }
        proxy.use();
        return true;
    }

    /**
     * Helper method to transition to the On state.
     *
     * @return {@code true} if the state is now {@code ApplianceOnState}.
     */
    protected boolean turnOnState() {
        this.turnOn();
        return this.state instanceof ApplianceOnState;
    }

    /**
     * Helper method to transition to the Off state.
     *
     * @return {@code true} if the state is now {@code ApplianceOffState}.
     */
    protected boolean turnOffState() {
        this.turnOff();
        return this.state instanceof ApplianceOffState;
    }

    /**
     * Sets the flag indicating whether the appliance was used in the current tick.
     *
     * @param wasUsedThisTick The new state of the usage flag.
     */
    @Override
    public void setUsedThisTick(boolean wasUsedThisTick) {
        this.wasUsedThisTick = wasUsedThisTick;
    }

    /**
     * Resets the usage flag at the beginning of a new simulation tick.
     */
    @Override
    public void resetWasUsedThisTick() {
        this.wasUsedThisTick = false;
    }
}