package cz.cvut.fel.omo.smarthome.model.concreteMembers;

import cz.cvut.fel.omo.smarthome.model.abstractEntities.Appliance;
import cz.cvut.fel.omo.smarthome.model.abstractEntities.HouseHoldMember;
import cz.cvut.fel.omo.smarthome.model.abstractEntities.HouseholdItem;
import cz.cvut.fel.omo.smarthome.model.abstractEntities.SportsEquipment;
import cz.cvut.fel.omo.smarthome.model.concreteAppliances.Door;
import cz.cvut.fel.omo.smarthome.simulation.Room;
import cz.cvut.fel.omo.smarthome.model.concreteAppliances.Fridge;
import cz.cvut.fel.omo.smarthome.model.concreteAppliances.WateringSystem;
import cz.cvut.fel.omo.smarthome.model.concreteEquipment.*;
import cz.cvut.fel.omo.smarthome.model.eventLogic.Event;
import cz.cvut.fel.omo.smarthome.model.eventLogic.EventType;
import lombok.extern.java.Log;

import java.util.Optional;
import java.util.Set;

/**
 * Concrete implementation of a {@link HouseHoldMember} representing the mother/mom.
 * Mom typically handles domestic duties like cooking (fridge), watering plants, light exercise, and general access (door).
 */
@Log
public class Mom extends HouseHoldMember {
    private static final Set<Class<? extends HouseholdItem>> DEFAULT_ALLOWED_TYPES = Set.of(
            YogaMat.class,
            Treadmill.class,
            Fridge.class,
            WateringSystem.class,
            Door.class
    );

    /**
     * Constructs a new Mom member, setting allowed items.
     *
     * @param name The member's name.
     * @param age The member's age.
     * @param startRoom The starting room.
     */
    public Mom(String name, int age, Room startRoom) {
        super(name, age, startRoom);
        this.allowedItems.addAll(DEFAULT_ALLOWED_TYPES);
    }

    /**
     * Mom's event processing logic.
     * Handles cooking (fridge), watering, sports, and emergencies.
     *
     * @param event The event to process.
     */
    @Override
    protected void processEvent(Event event) {
        boolean actionSuccess = false;
        Optional<HouseholdItem> itemOpt = event.getItemToUse();

        // Check for allowed items
        if (itemOpt.isPresent()) {
            HouseholdItem item = itemOpt.get();
            if (!isAllowedToUse(item)) {
                log.info("    " + this.getName() + ": Can't use this item " + item.getName());
                completeCurrentAction();
                return;
            }
            // Move to the item's room if necessary (only if allowed).
            if (item.getRoom() != this.currentRoom) {
                moveToRoom(item.getRoom());
            }
        }

        switch (event.getEventType()) {
            case TIME_TO_COOK:
            case TIME_TO_WATER:
                // Use appliances (Fridge, WateringSystem)
                if (itemOpt.isPresent() && itemOpt.get() instanceof Appliance)
                    actionSuccess = this.useAppliance((Appliance) itemOpt.get());
                break;

            case SPORTS_TIME:
                // Use sports equipment
                if (itemOpt.isPresent() && itemOpt.get() instanceof SportsEquipment) {
                    actionSuccess = this.useSportsEquipment((SportsEquipment) itemOpt.get());
                }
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
     * Attempts to generate a random appliance-related event (Cooking or Watering) if a free appliance is found.
     *
     * @return {@code true} if an event was generated, {@code false} otherwise.
     */
    @Override
    protected boolean tryAppliance() {
        Optional<Appliance> applianceOpt = getFreeAppliance(this.house.getAllHouseholdItems());
        if (applianceOpt.isPresent()) {
            Appliance app = applianceOpt.get();
            if (app instanceof Fridge) {
                this.update(new Event("DINNER_TIME", app.getRoom(), 10, EventType.TIME_TO_COOK, Optional.of(app)));
                return true;
            } else if (app instanceof WateringSystem) {
                this.update(new Event("PLANTS_DRY", app.getRoom(), 10, EventType.TIME_TO_WATER, Optional.of(app)));
                return true;
            }
        }
        return false;
    }
}