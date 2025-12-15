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

/**
 * Abstract base class for all inhabitants of the house (people and pets).
 * <p>
 * This class handles event processing, movement around the house, and interactions
 * with appliances and equipment. It implements the Observer and Visitor patterns.
 */
@Getter
@Setter
@Log
public abstract class HouseHoldMember implements MemberActions, Observer, Element {

    /** The name of the household member. */
    private String name;
    /** The age of the household member. */
    private int age;
    /** Indicates whether the member is currently performing an action and is 'busy'. */
    protected boolean isInAction = false;
    /** The queue of pending events/tasks (usually prioritized). */
    protected Queue<Event> todoList;
    /** A list of events that have been handled by this member. */
    protected final List<Event> handledEvents;
    /** A set of HouseholdItem classes that this member is allowed to use (e.g., kids might not be allowed near the fancy espresso machine). */
    protected Set<Class<? extends HouseholdItem>> allowedItems = new HashSet<>();

    /** The current room where the member is located. */
    protected Room currentRoom;
    /** A reference to the entire house structure. */
    protected House house;

    /**
     * Constructs a new HouseholdMember.
     *
     * @param name      The member's name.
     * @param age       The member's age.
     * @param startRoom The starting room location.
     */
    protected HouseHoldMember(String name, int age, Room startRoom) {
        this.name = name;
        this.age = age;
        this.currentRoom = startRoom;
        this.handledEvents = new ArrayList<>();
        // Using a PriorityQueue suggests tasks can be prioritized!
        this.todoList = new PriorityQueue<>();
    }

    /**
     * Sets the member's current room location.
     *
     * @param room The new room.
     */
    public void setRoom(Room room) {
        this.currentRoom = room;
    }

    /**
     * Accepts the House Configuration visitor.
     *
     * @param visitor The configuration visitor.
     */
    @Override
    public void accept(HouseConfigVisitorInterface visitor) {
        visitor.visit(this);
    }

    /**
     * Accepts the Activity Report visitor.
     *
     * @param visitor The activity report visitor.
     */
    @Override
    public void accept(ActivityReportVisitorInterface visitor) {
        visitor.visit(this);
    }

    /**
     * Accepts the Event visitor.
     *
     * @param visitor The event visitor.
     */
    @Override
    public void accept(EventVisitorInterface visitor) {
        visitor.visit(this);
    }

    /**
     * Members do not consume electricity directly, so this is a placeholder
     * for the Consumption Visitor.
     *
     * @param visitor The consumption visitor.
     */
    @Override
    public void accept(ConsumptionVisitorInterface visitor) {
        // Members do not consume electricity directly.
    }

    // --- Logic (Implementing the Observer Pattern) ---

    /**
     * Updates the member based on a received event (Observer pattern).
     * <p>
     * Prevents duplicate events and adds the event to the queue if the member is busy.
     *
     * @param event The received event.
     */
    @Override
    public void update(Event event) {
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
        // Note: setting isInAction to false here might be a bug if processEvent takes time.
        this.isInAction = false;
    }

    /**
     * Logic executed in every simulation step (tick).
     * Processes pending tasks from the {@code todoList} if the member is free.
     */
    public void updateSimulationTick() {
        if (!isInAction && !todoList.isEmpty()) {
            Event eventToProcess = todoList.poll();
            log.info(this.name + ": Processing old task from queue: " + eventToProcess.getEventType());
            this.isInAction = true;
            processEvent(eventToProcess);
        }
    }

    /**
     * Marks the current action as complete. Frees up the household member.
     */
    public void completeCurrentAction() {
        log.info(this.name + ": Completed current action.");
        this.isInAction = false;
    }

    /**
     * Abstract method for processing a specific event type.
     * Implementation depends on the concrete member type (e.g., Human vs. Pet).
     *
     * @param event The event to process.
     */
    protected abstract void processEvent(Event event);

    /**
     * Moves the member to a new room.
     * Updates the room status by removing them from the old room and adding them to the new one.
     *
     * @param toRoom The destination room.
     */
    public void moveToRoom(Room toRoom) {
        if (this.currentRoom != null) {
            log.info(this.name + " is moving from " + this.currentRoom.getName() + " to " + toRoom.getName());
            this.currentRoom.removeMember(this);
        }
        toRoom.addMember(this);
        this.currentRoom = toRoom;
    }

    /**
     * Checks if the household member is allowed to use a given item, based on {@code allowedItems}.
     *
     * @param item The item (Appliance, Equipment) to check.
     * @return {@code true} if the item is allowed, {@code false} otherwise.
     */
    protected boolean isAllowedToUse(HouseholdItem item) {
        return this.allowedItems.contains(item.getClass());
    }

    /**
     * Finds a free piece of sports equipment that the member is allowed to use.
     *
     * @param sportsEquipments A list of sports equipment in the house.
     * @return An {@code Optional} containing free equipment, if available.
     */
    protected Optional<SportsEquipment> getFreeSportsEquipment(List<HouseholdItem> sportsEquipments) {
        for (HouseholdItem item : sportsEquipments) {
            if (item instanceof SportsEquipment equipment) {
                if (equipment.isAvailable() && isAllowedToUse(equipment)) {
                    return Optional.of(equipment);
                }
            }
        }
        return empty();
    }

    /**
     * Finds a free and available appliance that the member is allowed to use.
     * Chooses randomly from available candidates.
     *
     * @param appliances A list of appliances in the house.
     * @return An {@code Optional} containing a free appliance, if available.
     */
    protected Optional<Appliance> getFreeAppliance(List<HouseholdItem> appliances) {
        List<Appliance> candidates = new ArrayList<>();
        for (HouseholdItem item : appliances) {
            if (item instanceof Appliance appliance) {
                // Must be available (On/Off) and not used in this specific tick
                if (appliance.isAvailable() && isAllowedToUse(appliance) && !appliance.isWasUsedThisTick()) {
                    candidates.add(appliance);
                }
            }
        }
        if (candidates.isEmpty()) {
            return Optional.empty();
        }
        Random rand = new Random();
        // Picking a random appliance from the available pool
        return Optional.of(candidates.get(rand.nextInt(candidates.size())));
    }

    /**
     * Uses the given sports equipment.
     *
     * @param equipment The equipment to use.
     * @return {@code true} if the usage was successful, {@code false} otherwise.
     */
    protected boolean useSportsEquipment(SportsEquipment equipment) {
        if (!equipment.isAvailable()) {
            return false;
        }
        log.info("    ..." + this.name + " is using " + equipment.getName() + "...");
        equipment.use();
        return true;
    }

    /**
     * Uses the given appliance.
     * Uses an {@code ApplianceProxy} object to ensure consistent invocation of the {@code use()} method.
     *
     * @param appliance The appliance to use.
     * @return {@code true} if the usage was successful, {@code false} otherwise.
     */
    protected boolean useAppliance(Appliance appliance) {
        if (!appliance.isAvailable()) {
            return false;
        }

        if (appliance.isOff()) {
            appliance.turnOn(); // Auto-turn on if it's off
        }

        log.info("    ..." + this.name + " is using " + appliance.getName() + "...");

        // Using the Proxy for action delegation (ApplianceProxy handles access/timing constraints)
        ApplianceInterface proxy = new ApplianceProxy(appliance);
        proxy.use();

        return true;
    }

    /**
     * Generates a random event/action for the household member.
     * This action could be sporting activity or appliance usage.
     *
     * @return An {@code Optional} containing a newly generated event, or empty if no action was triggered.
     */
    public Optional<Event> generateEvent() {
        Random rand = new Random();
        if (this.isInAction) {
            return Optional.empty();
        }

        double dice = rand.nextDouble();
        // Small chance the member just chills and does nothing this tick.
        if (dice > 0.4) {
            return Optional.empty();
        }

        if (this.house == null) {
            return Optional.empty();
        }

        boolean actionStarted;
        // Randomly prioritize either sport or appliance usage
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
        return Optional.empty(); // The action was handled internally by calling update/processEvent
    }

    /**
     * Attempts to start a sports activity if suitable equipment is available.
     *
     * @return {@code true} if an activity was successfully initiated, {@code false} otherwise.
     */
    protected boolean trySport() {
        Optional<SportsEquipment> equipmentOpt = getFreeSportsEquipment(this.house.getAllHouseholdItems());

        if (equipmentOpt.isPresent()) {
            Event sportEvent = new Event(
                    "SPORTS_ACTIVITY",
                    equipmentOpt.get().getRoom(),
                    10, // Activity duration
                    EventType.SPORTS_TIME,
                    Optional.of(equipmentOpt.get())
            );
            // The event is sent to oneself for asynchronous processing (Observer)
            this.update(sportEvent);
            return true;
        }
        return false;
    }

    /**
     * Abstract method to attempt using an appliance.
     * Implementation is specific to concrete subclasses (e.g., defining which appliance to choose).
     *
     * @return {@code true} if appliance usage was successfully initiated, {@code false} otherwise.
     */
    protected abstract boolean tryAppliance();
}