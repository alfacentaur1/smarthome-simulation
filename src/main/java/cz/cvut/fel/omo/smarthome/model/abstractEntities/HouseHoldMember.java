package cz.cvut.fel.omo.smarthome.model.abstractEntities;

import cz.cvut.fel.omo.smarthome.model.eventLogic.Event;
import cz.cvut.fel.omo.smarthome.model.eventLogic.EventType;
import cz.cvut.fel.omo.smarthome.model.observer.Observer;
import cz.cvut.fel.omo.smarthome.model.proxy.ApplianceInterface;
import cz.cvut.fel.omo.smarthome.model.proxy.ApplianceProxy;
import cz.cvut.fel.omo.smarthome.model.visitor.*;
import cz.cvut.fel.omo.smarthome.simulation.House;
import cz.cvut.fel.omo.smarthome.simulation.Room;
import lombok.Getter;
import lombok.Setter;
import lombok.extern.java.Log;

import java.util.*;

import static java.util.Optional.empty;

@Getter
@Setter
@Log
public abstract class HouseHoldMember implements MemberActions, Observer, Element {

    private String name;
    private int age;
    protected boolean isInAction = false;
    protected Queue<Event> todoList;
    protected final List<Event> handledEvents;
    protected Set<Class<? extends HouseholdItem>> allowedItems = new HashSet<>();

    protected Room currentRoom;
    protected House house;

    protected HouseHoldMember(String name, int age, Room startRoom) {
        this.name = name;
        this.age = age;
        this.currentRoom = startRoom;
        this.handledEvents = new ArrayList<>();
        this.todoList = new PriorityQueue<>();
    }

    public void setRoom(Room room) {
        this.currentRoom = room;
    }

    @Override
    public void accept(Report visitor) {
        if (visitor instanceof ActivityReportVisitorInterface) {
            accept((ActivityReportVisitorInterface) visitor);
        }
        else if (visitor instanceof EventVisitorInterface) {
            accept((EventVisitorInterface) visitor);
        }
        else if (visitor instanceof HouseConfigVisitorInterface) {
            accept((HouseConfigVisitorInterface) visitor);
        }
    }

    public void accept(ActivityReportVisitorInterface visitor) {
        visitor.visit(this);
    }

    public void accept(EventVisitorInterface visitor) {
        visitor.visit(this);
    }

    public void accept(HouseConfigVisitorInterface visitor) {
        visitor.visit(this);
    }

    @Override
    public void update(Event event) {
        //if duplicate event type is already in the queue, ignore it - prevent spamming
        boolean alreadyInQueue = todoList.stream()
                .anyMatch(e -> e.getEventType() == event.getEventType());
        if (alreadyInQueue) {
              log.info(this.name + ": Event " + event.getEventType() + " is already in the to-do list. Ignoring duplicate.");
                return;
        }
       log.info(this.name + ": Received event: " + event.getEventType());
        if (this.isInAction) {
           log.info("    " + this.name + ": Busy. Adding to to-do list.");
            this.todoList.add(event);
        } else {
           log.info("    " + this.name + ": Free. Processing event now.");
            this.isInAction = true;
            processEvent(event);
        }
        this.isInAction = false;
    }


    public void updateSimulationTick() {
        if (!isInAction && !todoList.isEmpty()) {
            Event eventToProcess = todoList.poll();
           log.info(this.name + ": Processing old task from queue: " + eventToProcess.getEventType());
            this.isInAction = true;
            processEvent(eventToProcess);
        }
    }

    public void completeCurrentAction() {
       log.info(this.name + ": Completed current action.");
        this.isInAction = false;
    }

    protected abstract void processEvent(Event event);

    public void moveToRoom(Room toRoom) {
        if (this.currentRoom != null) {
           log.info(this.name + " is moving from " + this.currentRoom.getName() + " to " + toRoom.getName());
            this.currentRoom.removeMember(this);
        }
        toRoom.addMember(this);
        this.currentRoom = toRoom;
    }


    protected boolean isAllowedToUse(HouseholdItem item) {
        return this.allowedItems.contains(item.getClass());
    }


    protected Optional<SportsEquipment> getFreeSportsEquipment(List<HouseholdItem> sportsEquipments) {
        for (HouseholdItem item : sportsEquipments) {
            if (item instanceof SportsEquipment equipment) {
                if (equipment.isAvailable() && isAllowedToUse(equipment)) {
                    return Optional.of(equipment);
                }
            }
        }
        return empty(); //no free equipment found
    }

    /**
     * Retrieves a concrete Appliance. No Proxy wrapping here.
     */
    protected Optional<Appliance> getFreeAppliance(List<HouseholdItem> appliances) {
       //instead of returning the first available, return a random one
        List<Appliance> candidates = new ArrayList<>();
        for (HouseholdItem item : appliances) {
            if (item instanceof Appliance appliance) {
                if (appliance.isAvailable() && isAllowedToUse(appliance) && !appliance.isWasUsedThisTick()) { //changed before visitor
                    candidates.add(appliance);
                }
            }
        }
        if (candidates.isEmpty()) {
            return Optional.empty();
        }
        Random rand = new Random();
        return Optional.of(candidates.get(rand.nextInt(candidates.size())));
    }

    protected boolean useSportsEquipment(SportsEquipment equipment) {
        if (!equipment.isAvailable()) {
            return false;
        }
       log.info("    ..." + this.name + " is using " + equipment.getName() + "...");
        equipment.use();
        return true;
    }

    /**
     * Uses the appliance via a one use Proxy.
     */
    protected boolean useAppliance(Appliance appliance) {
        if (!appliance.isAvailable()) {
            return false;
        }

        if (appliance.isOff()) {
            appliance.turnOn();
        }

       log.info("    ..." + this.name + " is using " + appliance.getName() + "...");

        //create Proxy just for this usage
        ApplianceInterface proxy = new ApplianceProxy(appliance);
        proxy.use(); //updates power and usage auto

        return true;
    }

    public Optional<Event> generateEvent() {
        Random rand = new Random();
        if (this.isInAction) {
            return Optional.empty();
        }

        double dice = rand.nextDouble();
        if (dice > 0.4) {
            return Optional.empty();
        }

        if (this.house == null) {
            return Optional.empty();
        }

        boolean actionStarted;
        if (dice < 0.2) {
            actionStarted = trySport();
            if (!actionStarted) {
                actionStarted = tryAppliance();
            }
        } else {
            actionStarted = tryAppliance();
            if (!actionStarted) {
                actionStarted = trySport();
            }
        }
        return Optional.empty();
    }

    protected boolean trySport() {
        Optional<SportsEquipment> equipmentOpt = getFreeSportsEquipment(this.house.getAllHouseholdItems());

        if (equipmentOpt.isPresent()) {
            Event sportEvent = new Event(
                    "SPORTS_ACTIVITY",
                    equipmentOpt.get().getRoom(),
                    10,
                    EventType.SPORTS_TIME,
                    Optional.of(equipmentOpt.get())
            );
            this.update(sportEvent);
            return true;
        }
        return false;
    }

    protected abstract boolean tryAppliance();
}