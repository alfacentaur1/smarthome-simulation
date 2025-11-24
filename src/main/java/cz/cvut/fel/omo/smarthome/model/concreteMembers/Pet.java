package cz.cvut.fel.omo.smarthome.model.concreteMembers;

import cz.cvut.fel.omo.smarthome.model.abstractEntities.Appliance;
import cz.cvut.fel.omo.smarthome.model.abstractEntities.HouseHoldMember;
import cz.cvut.fel.omo.smarthome.model.abstractEntities.HouseholdItem;
import cz.cvut.fel.omo.smarthome.model.concreteAppliances.Fridge;
import cz.cvut.fel.omo.smarthome.model.concreteAppliances.WateringSystem;
import cz.cvut.fel.omo.smarthome.model.concreteEquipment.JogaMat;
import cz.cvut.fel.omo.smarthome.model.concreteEquipment.Treadmill;
import cz.cvut.fel.omo.smarthome.simulation.Room;
import cz.cvut.fel.omo.smarthome.model.concreteAppliances.PetFeeder;
import cz.cvut.fel.omo.smarthome.model.eventLogic.Event;
import cz.cvut.fel.omo.smarthome.model.eventLogic.EventType;

import java.util.Optional;
import java.util.Set;

public class Pet extends HouseHoldMember {
    private static final Set<Class<? extends HouseholdItem>> DEFAULT_ALLOWED_TYPES = Set.of(
            PetFeeder.class
    );
    public Pet(String name, int age, Room startRoom) {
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
            case PET_NEEDS_FOOD:
                if (itemOpt.isPresent() && itemOpt.get() instanceof Appliance)
                    actionSuccess = this.useAppliance((Appliance) itemOpt.get());
                break;

            case SPORTS_TIME:
                actionSuccess = true;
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

        if (actionSuccess) handledEvents.add(event);
        else todoList.add(event);
        completeCurrentAction();
    }

    @Override
    protected boolean tryAppliance() {
        Optional<Appliance> applianceOpt = getFreeAppliance(this.house.getAllHouseholdItems());
        if (applianceOpt.isPresent() && applianceOpt.get() instanceof PetFeeder) {
            this.update(new Event("YUMMY", applianceOpt.get().getRoom(), 10, EventType.PET_NEEDS_FOOD, Optional.of((HouseholdItem) applianceOpt.get())));
            return true;
        }
        return false;
    }
}