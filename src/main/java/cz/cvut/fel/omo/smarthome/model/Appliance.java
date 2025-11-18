package cz.cvut.fel.omo.smarthome.model;

import cz.cvut.fel.omo.smarthome.model.observer.Observer;
import cz.cvut.fel.omo.smarthome.model.proxy.ApplianceInterface;
import cz.cvut.fel.omo.smarthome.model.state.ApplianceInUseState;
import cz.cvut.fel.omo.smarthome.model.state.ApplianceOffState;
import cz.cvut.fel.omo.smarthome.model.state.ApplianceState;
import cz.cvut.fel.omo.smarthome.model.strategy.ElectricityPricingStrategy;
import cz.cvut.fel.omo.smarthome.model.visitor.Element;
import cz.cvut.fel.omo.smarthome.model.visitor.ReportVisitor;

import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;
import java.util.Queue;
import java.util.PriorityQueue;

/**
 * The base abstract class for all appliances.
 * It is also an Observer and can process events from a queue.
 */
@Getter
@Setter
public abstract class Appliance extends HouseholdItem implements ApplianceInterface, PowerConsumption, Observer, Element {

    protected int powerConsumption;
    protected int totalEnergyConsumed = 0;
    private int usageLifetime;

    protected boolean isInAction = false;
    protected Queue<Event> todoList;
    protected final List<Event> handledEvents;

    private ApplianceState state = new ApplianceOffState();

    public Appliance(String name, String manufacturer, String model, Room room) {
        super(name, manufacturer, model, room);
        this.handledEvents = new ArrayList<>();
        this.todoList = new PriorityQueue<>();
        this.usageLifetime = 10; // Default usage lifetime
    }

    public boolean isAvailable(){
        return this.state instanceof ApplianceOffState;
    }

    /**
     * Called directly by a Sensor (Subject).
     */
    @Override
    public void update(Event event) {
        System.out.println("APPLIANCE (" + getName() + "): Received event: " + event.getEventType());

        if (this.isInAction) {
            System.out.println("    APPLIANCE (" + getName() + "): Busy. Adding to to-do list.");
            this.todoList.add(event);
        } else {
            System.out.println("    APPLIANCE (" + getName() + "): Free. Processing event now.");
            this.isInAction = true;
            processEvent(event);
        }
    }
    /**
     * Called by the main Simulation (House) in each tick.
     */
    public void updateSimulationTick() {
        if (!isInAction && !todoList.isEmpty()) {
            Event eventToProcess = todoList.poll();
            System.out.println("APPLIANCE (" + getName() + "): Processing old task from queue: " + eventToProcess.getEventType());

            this.isInAction = true;
            processEvent(eventToProcess);
        }
    }

    /**
     * Called by this appliance when an action is finished.
     */
    public void completeCurrentAction() {
        System.out.println("APPLIANCE (" + getName() + "): Completed current action.");
        this.isInAction = false;
    }

    /**
     * The unique "brain" for each appliance.
     */
    protected abstract void processEvent(Event event);


    @Override
    public abstract void accept(ReportVisitor visitor);

    public double getConsumptionCost(ElectricityPricingStrategy strategy) {
        if (strategy != null) {
            return totalEnergyConsumed * strategy.calculateElectricityPrice();
        }
        return 0;
    }

    @Override
    public int getPowerConsumption() {return powerConsumption; }

    public void updatePowerAndLifetimeUsage() {
        this.totalEnergyConsumed += powerConsumption;
        this.decreaseUsageLifetime();
    }

    public void turnOn(){
        this.state = state.turnOn(this);
    }

    public void turnOff(){
        this.state = state.turnOff(this);
    }

    public void use(){
        this.state = state.use(this);
    }

    @Override
    public boolean isInUse(){
        if (this.getState() instanceof ApplianceInUseState) {
            return true;
        }
        return false;
    }

    public void repair(){
        this.state = state.repair(this);
    }

    public void decreaseUsageLifetime() {
        this.usageLifetime--;
    }

    public void setState(ApplianceState state) {
        this.state = state;
    }
}