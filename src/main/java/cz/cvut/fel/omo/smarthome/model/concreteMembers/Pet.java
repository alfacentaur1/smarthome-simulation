package cz.cvut.fel.omo.smarthome.model.concreteMembers;

import cz.cvut.fel.omo.smarthome.model.abstractEntities.Appliance;
import cz.cvut.fel.omo.smarthome.model.abstractEntities.HouseHoldMember;
import cz.cvut.fel.omo.smarthome.model.abstractEntities.HouseholdItem;
import cz.cvut.fel.omo.smarthome.model.concreteAppliances.Door;
import cz.cvut.fel.omo.smarthome.simulation.Room;
import cz.cvut.fel.omo.smarthome.model.concreteAppliances.PetFeeder;
import cz.cvut.fel.omo.smarthome.model.eventLogic.Event;
import cz.cvut.fel.omo.smarthome.model.eventLogic.EventType;
import lombok.extern.java.Log;

import java.util.Optional;
import java.util.Set;

/**
 * Concrete implementation of a {@link HouseHoldMember} representing a pet.
 * Pets are typically only allowed to interact with the {@link PetFeeder} and potentially {@link Door}.
 */
@Log
public class Pet extends HouseHoldMember {
    private static final Set<Class<? extends HouseholdItem>> DEFAULT_ALLOWED_TYPES = Set.of(
            PetFeeder.class,
            Door.class
    );

    /**
     * Constructs a new Pet member, setting allowed items.
     *
     * @param name The member's name.
     * @param age The member's age (often conceptual for pets).
     * @param startRoom The starting room.
     */
    public Pet(String name, int age, Room startRoom) {
        super(name, age, startRoom);
        this.allowedItems.addAll(DEFAULT_ALLOWED_TYPES);
    }

    /**
     * Pet's event processing logic.
     * Handles feeding ({@code PET_NEEDS_FOOD}) and emergencies.
     *
     * @param event The event to process.
     */
    @Override
    protected void processEvent(Event event) {
        boolean actionSuccess = false;
        Optional<HouseholdItem> itemOpt = event.getItemToUse();

        if (itemOpt.isPresent()) {
            HouseholdItem item = itemOpt.get();
            if (!isAllowedToUse(item)) {
                log.info("    " + this.getName() + ": Can't use this item " + item.getName());
                completeCurrentAction();
                return;
            }
            if (item.getRoom() != this.currentRoom) {
                moveToRoom(item.getRoom());
            }
        }

        switch (event.getEventType()) {
            case PET_NEEDS_FOOD:
                // Use the PetFeeder
                if (itemOpt.isPresent() && itemOpt.get() instanceof Appliance)
                    actionSuccess = this.useAppliance((Appliance) itemOpt.get());
                break;

            case FIRE_ALARM:
            case BURGLAR_ALARM:
                // Emergency: move to the source room
                this.moveToRoom(event.getRoom());
                actionSuccess = true;
                break;

            default:
                completeCurrentAction();
                return;
        }

        // Re-queue logic
        if (actionSuccess) {
            handledEvents.add(event);
        } else {
            log.info("    " + this.getName() + ": Action failed (device busy?), re-queuing event " + event.getEventType());
            this.todoList.add(event);
        }
        completeCurrentAction();
    }

    /**
     * Attempts to generate a random {@code PET_NEEDS_FOOD} event if a free {@link PetFeeder} is found.
     *
     * @return {@code true} if an event was generated, {@code false} otherwise.
     */
    @Override
    protected boolean tryAppliance() {
        for (HouseholdItem item : this.house.getAllHouseholdItems()) {
            if (item instanceof PetFeeder && item instanceof Appliance appliance && !appliance.isWasUsedThisTick()) { //changed before visitor
                if (appliance.isAvailable()) {
                    if (appliance.isOff()) {
                        appliance.turnOn();
                    }
                    this.update(new Event("YUMMY", appliance.getRoom(), 10, EventType.PET_NEEDS_FOOD, Optional.of(item)));
                    return true;
                }
            }
        }
        return false;
    }
}