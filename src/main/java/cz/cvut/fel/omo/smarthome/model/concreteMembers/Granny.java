package cz.cvut.fel.omo.smarthome.model.concreteMembers;

import cz.cvut.fel.omo.smarthome.model.*;
import cz.cvut.fel.omo.smarthome.model.concreteAppliances.HeatingSystem; // Uprav dle potřeby
import cz.cvut.fel.omo.smarthome.model.concreteAppliances.LightningSystem; // Uprav dle potřeby
import cz.cvut.fel.omo.smarthome.model.concreteEquipment.*;
import cz.cvut.fel.omo.smarthome.model.proxy.ApplianceInterface;
import cz.cvut.fel.omo.smarthome.model.visitor.ReportVisitor;

import java.util.Optional;
import java.util.Set;

public class Granny extends HouseHoldMember {
    private static final Set<Class<? extends HouseholdItem>> DEFAULT_ALLOWED_TYPES = Set.of(
            Treadmill.class
    );

    protected Granny(String name, int age, Room startRoom) {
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