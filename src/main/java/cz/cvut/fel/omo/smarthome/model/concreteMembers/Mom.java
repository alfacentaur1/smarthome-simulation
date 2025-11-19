package cz.cvut.fel.omo.smarthome.model.concreteMembers;

import cz.cvut.fel.omo.smarthome.model.*;
import cz.cvut.fel.omo.smarthome.model.concreteAppliances.Fridge;
import cz.cvut.fel.omo.smarthome.model.concreteAppliances.WateringSystem;
import cz.cvut.fel.omo.smarthome.model.concreteEquipment.*;
import cz.cvut.fel.omo.smarthome.model.proxy.ApplianceInterface;
import cz.cvut.fel.omo.smarthome.model.visitor.ReportVisitor;

import java.util.Optional;
import java.util.Set;

public class Mom extends HouseHoldMember {
    private static final Set<Class<? extends HouseholdItem>> DEFAULT_ALLOWED_TYPES = Set.of(
            JogaMat.class,
            Treadmill.class
    );

    protected Mom(String name, int age, Room startRoom) {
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
            case TIME_TO_COOK:
            case TIME_TO_WATER:
                if (itemOpt.isPresent() && itemOpt.get() instanceof Appliance)
                    actionSuccess = this.useAppliance((Appliance) itemOpt.get());
                break;

            case SPORTS_TIME:
                actionSuccess = true;
                break;

            case FIRE_ALARM:
            case BURGLAR_ALARM:
                this.moveToRoom(event.getItemToUse().get().getRoom());
                actionSuccess = true;
                break;

            default: return;
        }

        if (actionSuccess) handledEvents.add(event);
        else todoList.add(event);
        completeCurrentAction();
    }

    @Override
    public void accept(ReportVisitor visitor) { visitor.visit(this); }

    @Override
    protected boolean tryAppliance() {
        Optional<ApplianceInterface> applianceOpt = getFreeAppliance(this.house.getAllHouseholdItems());
        if (applianceOpt.isPresent()) {
            Appliance app = (Appliance) applianceOpt.get();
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