package cz.cvut.fel.omo.smarthome.model;

import cz.cvut.fel.omo.smarthome.model.observer.Observer;
import cz.cvut.fel.omo.smarthome.model.proxy.ApplianceInterface;
import cz.cvut.fel.omo.smarthome.model.state.*;
import cz.cvut.fel.omo.smarthome.model.strategy.NormalPowerStrategy;
import cz.cvut.fel.omo.smarthome.model.strategy.PowerConsumptionStrategy;
import cz.cvut.fel.omo.smarthome.model.strategy.PowerSavingStrategy;
import cz.cvut.fel.omo.smarthome.model.visitor.Element;
import cz.cvut.fel.omo.smarthome.model.visitor.ReportVisitor;

import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;
import java.util.Queue;
import java.util.PriorityQueue;

@Getter
@Setter
public abstract class Appliance extends HouseholdItem implements ApplianceInterface, PowerConsumption, Observer, Element {

    protected int powerConsumption;
    private int usageLifetime;

    //fields for Strategy
    private int totalEnergyConsumed = 0;
    private PowerConsumptionStrategy powerStrategy;
    private static final int POWER_SAVING_THRESHOLD = 500; //threshold to switch modes

    protected Queue<Event> todoList;
    protected final List<Event> handledEvents;

    private ApplianceState state = new ApplianceOffState();

    public Appliance(String name, String manufacturer, String model, Room room) {
        super(name, manufacturer, model, room);
        this.handledEvents = new ArrayList<>();
        this.todoList = new PriorityQueue<>();
        //default strategy
        this.powerStrategy = new NormalPowerStrategy();
    }

    @Override
    public void update(Event event) {
        System.out.println("APPLIANCE (" + getName() + "): Received event: " + event.getEventType());

        if (this.isInUse()) {
            System.out.println("    APPLIANCE (" + getName() + "): Busy. Adding to to-do list.");
            this.todoList.add(event);
        } else {
            System.out.println("    APPLIANCE (" + getName() + "): Free. Processing event now.");
            this.use();
            processEvent(event);
        }
    }

    public void updateSimulationTick() {
        if (!isInUse() && !todoList.isEmpty()) {
            Event eventToProcess = todoList.poll();
            System.out.println("APPLIANCE (" + getName() + "): Processing old task from queue: " + eventToProcess.getEventType());

            this.use();
            processEvent(eventToProcess);
        }
    }

    public void completeCurrentAction() {
        System.out.println("APPLIANCE (" + getName() + "): Completed current action.");
    }

    protected abstract void processEvent(Event event);

    @Override
    public abstract void accept(ReportVisitor visitor);

    @Override
    public int getPowerConsumption() {
        return powerStrategy.calculateConsumption(this.powerConsumption);
    }

    @Override
    public void updatePowerUsageAndLifetime() {
        int currentConsumption = getPowerConsumption();
        this.totalEnergyConsumed += currentConsumption;
        decreaseUsageLifetime();

        if (this.totalEnergyConsumed > POWER_SAVING_THRESHOLD && !(powerStrategy instanceof PowerSavingStrategy)) {
            System.out.println("!!! " + getName() + " exceeded consumption threshold. Switching to POWER SAVING MODE !!!");
            this.setPowerStrategy(new PowerSavingStrategy());
        }
    }

    // state pattern methods
    public void turnOn(){ this.state = state.turnOn(this); }
    public void turnOff(){ this.state = state.turnOff(this); }
    public void use(){ this.state = state.use(this); }
    public void repair(){ this.state = state.repair(this); }

    public void decreaseUsageLifetime() {
        int current = getUsageLifetime();
        setUsageLifetime(current - 1);
    }

    public boolean isAvailable(){
        return this.state.isAvailable();
    }

    public boolean isInUse(){
        return this.state.isInUse();
    }

    public boolean isBroken(){
        return this.state.isBroken();
    }

    protected boolean performInstantAction() {
        this.use();
        return !this.isInUse();
    }

    protected boolean turnOnState() {
        this.turnOn();
        return this.state instanceof ApplianceOnState;
    }

    protected boolean turnOffState() {
        this.turnOff();
        return this.state instanceof ApplianceOffState;
    }
}