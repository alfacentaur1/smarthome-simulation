package cz.cvut.fel.omo.smarthome.model.abstractEntities;

import cz.cvut.fel.omo.smarthome.model.eventLogic.Event;
import cz.cvut.fel.omo.smarthome.model.observer.Observer;
import cz.cvut.fel.omo.smarthome.model.proxy.ApplianceInterface;
import cz.cvut.fel.omo.smarthome.model.proxy.ApplianceProxy;
import cz.cvut.fel.omo.smarthome.model.state.*;
import cz.cvut.fel.omo.smarthome.model.strategy.NormalPowerStrategy;
import cz.cvut.fel.omo.smarthome.model.strategy.PowerConsumptionStrategy;
import cz.cvut.fel.omo.smarthome.model.strategy.PowerSavingStrategy;
import cz.cvut.fel.omo.smarthome.model.visitor.*;

import cz.cvut.fel.omo.smarthome.simulation.Room;
import lombok.Getter;
import lombok.Setter;
import lombok.extern.java.Log;

import java.util.ArrayList;
import java.util.List;
import java.util.Queue;
import java.util.PriorityQueue;

@Getter
@Setter
@Log
public abstract class Appliance extends HouseholdItem implements ApplianceInterface, PowerConsumption, Observer, Element {

    private boolean wasUsedThisTick = false;

    //fields for Strategy
    private double totalEnergyConsumed = 0;
    private PowerConsumptionStrategy powerStrategy;
    private static final int POWER_SAVING_THRESHOLD = 25; //threshold to switch modes
    protected double powerConsumption;

    protected Queue<Event> todoList;
    protected final List<Event> handledEvents;

    private ApplianceState state = new ApplianceOffState();

    public Appliance(String name, String manufacturer, String model, Room room, double powerConsumption) {
        super(name, manufacturer, model, room);
        this.handledEvents = new ArrayList<>();
        this.todoList = new PriorityQueue<>();
        //default strategy
        this.powerStrategy = new NormalPowerStrategy();
        this.powerConsumption = powerConsumption;
    }

    @Override
    public void accept(Report visitor) {
        if (visitor instanceof ConsumptionVisitorInterface) {
            accept((ConsumptionVisitorInterface) visitor);
        } else {
            super.accept(visitor);
        }
    }

    public void accept(ConsumptionVisitorInterface visitor) {
        visitor.visit(this);
    }

    @Override
    public void update(Event event) {
        log.info("APPLIANCE (" + getName() + "): Received event: " + event.getEventType());

        if (this.wasUsedThisTick) {
            log.info("    APPLIANCE (" + getName() + "): Busy. Adding to to-do list.");
            this.todoList.add(event);
        } else {
            log.info("    APPLIANCE (" + getName() + "): Free. Processing event now.");
            processEvent(event);
        }
    }

    public void updateSimulationTick() {
        if (!wasUsedThisTick && !todoList.isEmpty()) {
            Event eventToProcess = todoList.poll();
            log.info("APPLIANCE (" + getName() + "): Processing old task from queue: " + eventToProcess.getEventType());

            this.use();
            processEvent(eventToProcess);
        }
    }

    public void completeCurrentAction() {
        log.info("APPLIANCE (" + getName() + "): Completed current action.");
    }

    protected abstract void processEvent(Event event);

    @Override
    public double getPowerConsumption() {
        return powerStrategy.calculateConsumption(this.powerConsumption);
    }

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

    // state pattern methods
    public void turnOn(){ this.state = state.turnOn(this); }
    public void turnOff(){ this.state = state.turnOff(this); }
    public void use() {
        if (this.state instanceof ApplianceOffState) {
            log.info("Auto-turning on " + getName() + " for usage.");
            this.turnOn();
        }

        this.state = state.use(this);
    }
    public void repair(){ this.state = state.repair(this); }

    public void decreaseUsageLifetime() {
        int current = getUsageLifetime();
        setUsageLifetime(current - 1);
    }

    public boolean isAvailable() {
        return this.state instanceof ApplianceOffState || this.state instanceof ApplianceOnState;
    }

    public boolean isBroken(){
        return this.state instanceof ApplianceBrokenState;
    }

    public boolean isOff() { return this.state instanceof ApplianceOffState; }

    protected boolean performInstantAction() {
        if (this.wasUsedThisTick) {
            log.info(getName() + " was already used this tick. Cannot perform instant action.");
            return false;
        }

        ApplianceInterface proxy = new ApplianceProxy(this);
        if (this.isOff()) {
            log.info("Auto-turning on " + getName() + " to perform action.");
            proxy.turnOn();
        }
        proxy.use();
        //the 'use' method sets wasUsedThisTick to true, we return true to indicate success
        return true;
    }

    protected boolean turnOnState() {
        this.turnOn();
        return this.state instanceof ApplianceOnState;
    }

    protected boolean turnOffState() {
        this.turnOff();
        return this.state instanceof ApplianceOffState;
    }

    @Override
    public void setUsedThisTick(boolean wasUsedThisTick) {
        this.wasUsedThisTick = wasUsedThisTick;
    }

    @Override
    public void resetWasUsedThisTick() {
        this.wasUsedThisTick = false;
    }
}