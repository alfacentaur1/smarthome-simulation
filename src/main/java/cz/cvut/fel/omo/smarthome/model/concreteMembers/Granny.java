package cz.cvut.fel.omo.smarthome.model.concreteMembers;

import cz.cvut.fel.omo.smarthome.model.abstractEntities.Appliance;
import cz.cvut.fel.omo.smarthome.model.abstractEntities.HouseHoldMember;
import cz.cvut.fel.omo.smarthome.model.abstractEntities.HouseholdItem;
import cz.cvut.fel.omo.smarthome.model.abstractEntities.SportsEquipment;
import cz.cvut.fel.omo.smarthome.model.concreteAppliances.Door;
import cz.cvut.fel.omo.smarthome.simulation.Room;
import cz.cvut.fel.omo.smarthome.model.concreteAppliances.HeatingSystem;
import cz.cvut.fel.omo.smarthome.model.concreteAppliances.LightingSystem;
import cz.cvut.fel.omo.smarthome.model.concreteEquipment.*;
import cz.cvut.fel.omo.smarthome.model.eventLogic.Event;
import cz.cvut.fel.omo.smarthome.model.eventLogic.EventType;
import lombok.extern.java.Log;

import java.util.Optional;
import java.util.Set;

/**
 * Concrete implementation of a {@link HouseHoldMember} representing the grandmother/granny.
 * Granny uses light exercise equipment and often controls temperature and lighting for comfort (knitting).
 */
@Log
public class Granny extends HouseHoldMember {
    private static final Set<Class<? extends HouseholdItem>> DEFAULT_ALLOWED_TYPES = Set.of(
            Treadmill.class,
            HeatingSystem.class,
            LightingSystem.class,
            Door.class
    );

    /**
     * Constructs a new Granny member, setting allowed items.
     *
     * @param name The member's name.
     * @param age The member's age.
     * @param startRoom The starting room.
     */
    public Granny(String name, int age, Room startRoom) {
        super(name, age, startRoom);
        this.allowedItems.addAll(DEFAULT_ALLOWED_TYPES);
    }

    /**
     * Granny's event processing logic.
     * Handles low temperature (heating), knitting (lighting), sports, and emergencies.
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
            case TEMPERATURE_LOW:
            case START_KNITTING:
                // Use appliances for comfort (HeatingSystem, LightningSystem)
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

        // Re-queue logic added here
        if (actionSuccess) {
            handledEvents.add(event);
        } else {
            log.info("    " + this.getName() + ": Action failed (device busy?), re-queuing event " + event.getEventType());
            this.todoList.add(event);
        }
        completeCurrentAction();
    }

    /**
     * Attempts to generate a random appliance-related event (Heating or Lighting) if a free appliance is found.
     *
     * @return {@code true} if an event was generated, {@code false} otherwise.
     */
    @Override
    protected boolean tryAppliance() {
        Optional<Appliance> applianceOpt = getFreeAppliance(this.house.getAllHouseholdItems());
        if (applianceOpt.isPresent()) {
            Appliance app = applianceOpt.get();
            if (app instanceof HeatingSystem) {
                this.update(new Event("COLD_FEET", app.getRoom(), 10, EventType.TEMPERATURE_LOW, Optional.of(app)));
                return true;
            } else if (app instanceof LightingSystem) {
                this.update(new Event("KNITTING_TIME", app.getRoom(), 10, EventType.START_KNITTING, Optional.of(app)));
                return true;
            }
        }
        return false;
    }
}