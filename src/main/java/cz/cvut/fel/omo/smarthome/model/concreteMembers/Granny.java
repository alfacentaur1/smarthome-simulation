package cz.cvut.fel.omo.smarthome.model.concreteMembers;

import cz.cvut.fel.omo.smarthome.model.abstractEntities.Appliance;
import cz.cvut.fel.omo.smarthome.model.abstractEntities.HouseHoldMember;
import cz.cvut.fel.omo.smarthome.model.abstractEntities.HouseholdItem;
import cz.cvut.fel.omo.smarthome.model.abstractEntities.SportsEquipment;
import cz.cvut.fel.omo.smarthome.model.concreteAppliances.Door;
import cz.cvut.fel.omo.smarthome.simulation.Room;
import cz.cvut.fel.omo.smarthome.model.concreteAppliances.HeatingSystem;
import cz.cvut.fel.omo.smarthome.model.concreteAppliances.LightningSystem;
import cz.cvut.fel.omo.smarthome.model.concreteEquipment.*;
import cz.cvut.fel.omo.smarthome.model.eventLogic.Event;
import cz.cvut.fel.omo.smarthome.model.eventLogic.EventType;
import lombok.extern.java.Log;

import java.util.List;
import java.util.Optional;
import java.util.Set;
@Log
public class Granny extends HouseHoldMember {
    private static final Set<Class<? extends HouseholdItem>> DEFAULT_ALLOWED_TYPES = Set.of(
            Treadmill.class,
            HeatingSystem.class,
            LightningSystem.class,
            Door.class
    );

    public Granny(String name, int age, Room startRoom) {
        super(name, age, startRoom);
        this.allowedItems.addAll(DEFAULT_ALLOWED_TYPES);
    }

    @Override
    protected void processEvent(Event event) {
        boolean actionSuccess = false;
        Optional<HouseholdItem> itemOpt = event.getItemToUse();

        if (itemOpt.isPresent() && itemOpt.get().getRoom() != this.currentRoom) {
            moveToRoom(itemOpt.get().getRoom());
        }

        switch (event.getEventType()) {
            case TEMPERATURE_LOW:
            case START_KNITTING:
                if (itemOpt.isPresent() && itemOpt.get() instanceof Appliance)
                    actionSuccess = this.useAppliance((Appliance) itemOpt.get());
                break;

            case SPORTS_TIME:
                if (itemOpt.isPresent() && itemOpt.get() instanceof SportsEquipment) {
                    actionSuccess = this.useSportsEquipment((SportsEquipment) itemOpt.get());
                }
                break;

            case FIRE_ALARM:
            case BURGLAR_ALARM:
                this.moveToRoom(event.getRoom());
                actionSuccess = true;
                break;

            default:
                completeCurrentAction();
                return;
        }
        if (actionSuccess) {
            handledEvents.add(event);
        } else {
            log.info("    " + this.getName() + ": Action failed (device busy?), skipping event " + event.getEventType());
        }
        completeCurrentAction();
    }

    @Override
    protected boolean tryAppliance() {
        Optional<Appliance> applianceOpt = getFreeAppliance(this.house.getAllHouseholdItems());
        if (applianceOpt.isPresent()) {
            Appliance app = applianceOpt.get();
            if (app instanceof HeatingSystem) {
                this.update(new Event("COLD_FEET", app.getRoom(), 10, EventType.TEMPERATURE_LOW, Optional.of(app)));
                return true;
            } else if (app instanceof LightningSystem) {
                this.update(new Event("KNITTING_TIME", app.getRoom(), 10, EventType.START_KNITTING, Optional.of(app)));
                return true;
            }
        }
        return false;
    }
}