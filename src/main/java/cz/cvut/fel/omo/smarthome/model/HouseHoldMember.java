package cz.cvut.fel.omo.smarthome.model;

import cz.cvut.fel.omo.smarthome.model.observer.Observer;
import cz.cvut.fel.omo.smarthome.model.proxy.ApplianceInterface;
import cz.cvut.fel.omo.smarthome.model.visitor.Element;
import cz.cvut.fel.omo.smarthome.model.visitor.ReportVisitor;
import lombok.Getter;
import lombok.Setter;

import java.util.*;

import static java.util.Optional.empty;

@Getter
@Setter
public abstract class HouseHoldMember implements MemberActions, Observer, Element {

    private String name;
    private int age;
    protected boolean isInAction = false;
    protected Queue<Event> todoList;
    protected final List<Event> handledEvents;
    protected Set<Class<? extends HouseholdItem>> allowedItems = new HashSet<>();

    protected Room currentRoom;
    //we need to manually call this reference when creating members AFTER creating the house :)
    protected House house;

    protected HouseHoldMember(String name, int age, Room startRoom) {
        this.name = name;
        this.age = age;
        this.currentRoom = startRoom;
        this.handledEvents = new ArrayList<>();
        this.todoList = new PriorityQueue<>();
        startRoom.addMember(this);
    }


    @Override
    public void update(Event event) {
        System.out.println(this.name + ": Received event: " + event.getEventType());
        if (this.isInAction) {
            System.out.println("    " + this.name + ": Busy. Adding to to-do list.");
            this.todoList.add(event);
        } else {
            System.out.println("    " + this.name + ": Free. Processing event now.");
            this.isInAction = true;
            processEvent(event);
        }
    }


    public void updateSimulationTick() {
        if (!isInAction && !todoList.isEmpty()) {
            Event eventToProcess = todoList.poll();
            System.out.println(this.name + ": Processing old task from queue: " + eventToProcess.getEventType());
            this.isInAction = true;
            processEvent(eventToProcess);
        }
    }

    public void completeCurrentAction() {
        System.out.println(this.name + ": Completed current action.");
        this.isInAction = false;
    }

    protected abstract void processEvent(Event event);



    public void moveToRoom(Room toRoom) {
        if (this.currentRoom != null) {
            System.out.println(this.name + " is moving from " + this.currentRoom.getName() + " to " + toRoom.getName());
            this.currentRoom.removeMember(this);
        }
        toRoom.addMember(this);
        this.currentRoom = toRoom;
    };

    //method called by builder
    public void addPermission(Collection<Class<? extends HouseholdItem>> types) {
        if (types != null) {
            this.allowedItems.addAll(types);
        }
    }

    //check if member is allowed to use the item (mainly used for sports equipment)
    protected boolean isAllowedToUse(HouseholdItem item) {
        return this.allowedItems.contains(item.getClass());
    }



    @Override
    public abstract void accept(ReportVisitor visitor);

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

    protected Optional<ApplianceInterface> getFreeAppliance(List<HouseholdItem> appliances) {
        for (HouseholdItem item : appliances) {
            if (item instanceof Appliance appliance) {
                if (appliance.isAvailable() && isAllowedToUse(appliance)) {
                    //wrap the real appliance in a proxy
                    return Optional.of(new cz.cvut.fel.omo.smarthome.model.proxy.ApplianceProxy(appliance));
                }
            }
        }
        return empty(); //no free appliance found
    }

    protected boolean useAppliance(ApplianceInterface appliance) {
        if (!appliance.isAvailable()) {
            return false;
        }
        if (appliance.getUsageLifetime() <= 0) {
            return false;
        }

        System.out.println("    ..." + this.name + " is using " + appliance.getName() + "...");
        appliance.use(); //using (calls proxy)
        appliance.updatePowerAndLifetimeUsage(); // (calls proxy)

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

        // Add a small chance to press the panic button
        if (rand.nextDouble() < 0.01) { // 1% chance
            return Optional.of(pressPanicButton());
        }

        boolean actionStarted = false;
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

    public Event pressPanicButton() {
        System.out.println(this.name + " pressed the panic button!");
        return new Event("BURGLAR_ALARM", this.currentRoom, 1, EventType.BURGLAR_ALARM, Optional.empty());
    }

    public void evacuate() {
        System.out.println(name + " is evacuating the house!");
        //logic for evacuation
    }

    public void hide() {
        System.out.println(name + " is hiding!");
        //logic for hiding
    }


    protected abstract boolean tryAppliance();
}