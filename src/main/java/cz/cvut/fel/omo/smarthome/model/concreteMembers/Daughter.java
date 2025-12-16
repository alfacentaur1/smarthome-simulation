package cz.cvut.fel.omo.smarthome.model.concreteMembers;

import cz.cvut.fel.omo.smarthome.model.abstractEntities.Appliance;
import cz.cvut.fel.omo.smarthome.model.abstractEntities.HouseHoldMember;
import cz.cvut.fel.omo.smarthome.model.abstractEntities.HouseholdItem;
import cz.cvut.fel.omo.smarthome.model.abstractEntities.SportsEquipment;
import cz.cvut.fel.omo.smarthome.model.concreteAppliances.Door;
import cz.cvut.fel.omo.smarthome.simulation.Room;
import cz.cvut.fel.omo.smarthome.model.concreteAppliances.Blinds;
import cz.cvut.fel.omo.smarthome.model.concreteAppliances.Fridge;
import cz.cvut.fel.omo.smarthome.model.concreteEquipment.*;
import cz.cvut.fel.omo.smarthome.model.eventLogic.Event;
import cz.cvut.fel.omo.smarthome.model.eventLogic.EventType;
import lombok.extern.java.Log;

import java.util.Optional;
import java.util.Set;

/**
 * Concrete implementation of a {@link HouseHoldMember} representing the daughter.
 * Daughter is typically allowed to use light sports equipment and interacts with comfort appliances (blinds, fridge).
 */
@Log
public class Daughter extends HouseHoldMember {
    private static final Set<Class<? extends HouseholdItem>> DEFAULT_ALLOWED_TYPES = Set.of(
            Dumbbells.class,
            YogaMat.class,
            Blinds.class,
            Fridge.class,
            Door.class
    );

    /**
     * Constructs a new Daughter member, setting allowed items.
     *
     * @param name The member's name.
     * @param age The member's age.
     * @param startRoom The starting room.
     */
    public Daughter(String name, int age, Room startRoom) {
        super(name, age, startRoom);
        this.allowedItems.addAll(DEFAULT_ALLOWED_TYPES);
    }

    /**
     * Daughter's event processing logic.
     * Handles wake-up (blinds), hunger (fridge), sports, and emergencies.
     *
     * @param event The event to process.
     */
    @Override
    protected void processEvent(Event event) {
        Optional<HouseholdItem> itemOpt = event.getItemToUse();
        boolean actionSuccess = false;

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
            case TIME_TO_WAKE_UP:
            case HUNGER:
                // Use comfort appliances (Blinds, Fridge)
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
     * Attempts to generate a random appliance-related event (Blinds or Fridge) if a free appliance is found.
     *
     * @return {@code true} if an event was generated, {@code false} otherwise.
     */
    @Override
    protected boolean tryAppliance() {
        Optional<Appliance> applianceOpt = getFreeAppliance(this.house.getAllHouseholdItems());
        if (applianceOpt.isPresent()) {
            Appliance app = applianceOpt.get();
            if (app instanceof Blinds) {
                this.update(new Event("SUNNY_DAY", app.getRoom(), 10, EventType.TIME_TO_WAKE_UP, Optional.of(app)));
                return true;
            } else if (app instanceof Fridge) {
                this.update(new Event("SNACK_TIME", app.getRoom(), 10, EventType.HUNGER, Optional.of(app)));
                return true;
            }
        }
        return false;
    }
}