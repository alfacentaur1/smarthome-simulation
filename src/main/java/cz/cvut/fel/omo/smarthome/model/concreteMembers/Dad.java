package cz.cvut.fel.omo.smarthome.model.concreteMembers;

import cz.cvut.fel.omo.smarthome.model.abstractEntities.Appliance;
import cz.cvut.fel.omo.smarthome.model.abstractEntities.HouseHoldMember;
import cz.cvut.fel.omo.smarthome.model.abstractEntities.HouseholdItem;
import cz.cvut.fel.omo.smarthome.model.abstractEntities.SportsEquipment;
import cz.cvut.fel.omo.smarthome.model.concreteAppliances.WateringSystem;
import cz.cvut.fel.omo.smarthome.model.proxy.ApplianceInterface;
import cz.cvut.fel.omo.smarthome.model.proxy.ApplianceProxy;
import cz.cvut.fel.omo.smarthome.simulation.Room;
import cz.cvut.fel.omo.smarthome.model.concreteAppliances.CoffeeMachine;
import cz.cvut.fel.omo.smarthome.model.concreteAppliances.Ventilation;
import cz.cvut.fel.omo.smarthome.model.concreteEquipment.*;
import cz.cvut.fel.omo.smarthome.model.eventLogic.Event;
import cz.cvut.fel.omo.smarthome.model.eventLogic.EventType;
import lombok.extern.java.Log;

import java.util.Optional;
import java.util.Set;
@Log
public class Dad extends HouseHoldMember {
    private static final Set<Class<? extends HouseholdItem>> DEFAULT_ALLOWED_TYPES = Set.of(
            PullUpBar.class,
            Dumbbells.class,
            HangBoard.class,
            JogaMat.class,
            Treadmill.class,
            CoffeeMachine.class,
            Ventilation.class,
            WateringSystem.class
    );
    public Dad(String name, int age, Room room) {
        super(name, age, room);
        this.allowedItems.addAll(DEFAULT_ALLOWED_TYPES);
    }

    /**
     * Dad's unique "brain".
     */
    @Override
    protected void processEvent(Event event) {
        Optional<HouseholdItem> itemOpt = event.getItemToUse();
        boolean actionSuccess = false;

        // 1. check if Dad is allowed to use the item or item is not broken
        if (itemOpt.isPresent()) {
            HouseholdItem item = itemOpt.get();


            if (!isAllowedToUse(item) && event.getEventType() != EventType.REPAIR_NEEDED) {
                log.info("    DAD: Can't use this item " + item.getName());
                completeCurrentAction();
                return;
            }
            // if the item is broken and the event is not about repairing, skip it
            if (item.getRoom() != this.currentRoom) {
                moveToRoom(item.getRoom());
            }
        }

        switch (event.getEventType()) {
            case PIPE_LEAK:
                if (itemOpt.isPresent() && itemOpt.get() instanceof Appliance)
                    actionSuccess = this.closeMainWaterValve((Appliance) itemOpt.get());
                break;

            case REPAIR_NEEDED:
                if (itemOpt.isPresent() && itemOpt.get() instanceof Appliance)
                    actionSuccess = this.repairAppliance((Appliance) itemOpt.get());
                break;

            case COFFEE_READY:
            case SHOWERING:
                if (itemOpt.isPresent() && itemOpt.get() instanceof Appliance)
                    actionSuccess = this.useAppliance((Appliance) itemOpt.get());
                break;

            case FIRE_ALARM:
            case BURGLAR_ALARM:
                this.moveToRoom(event.getRoom());
                actionSuccess = true;
                break;

            case SPORTS_TIME:
                if (itemOpt.isPresent() && itemOpt.get() instanceof SportsEquipment) {
                    actionSuccess = this.useSportsEquipment((SportsEquipment) itemOpt.get());
                }
                break;

            default:
                completeCurrentAction();
                return;
        }

        if (actionSuccess) handledEvents.add(event);
        else todoList.add(event);

        // 4. Free up Dad for the next task
        completeCurrentAction();
    }

    // we are not decreasing durability when closing the main water valve
    private boolean closeMainWaterValve(Appliance wateringSystem) {
        ApplianceInterface proxy = new ApplianceProxy(wateringSystem);
        proxy.turnOff();
        log.info("    ...Dad is closing the main water valve...");
        return true;
    }

    private boolean repairAppliance(Appliance item) {
        log.info("    ...Dad is repairing " + item.getName() + "...");
        item.repair();
        return true;
    }

    @Override
    protected boolean tryAppliance() {
        Optional<Appliance> applianceOpt = getFreeAppliance(this.house.getAllHouseholdItems());
        if (applianceOpt.isPresent()) {
            Appliance app = applianceOpt.get();
            if (app instanceof Ventilation) {
                this.update(new Event("SHOWER_TIME", app.getRoom(), 10, EventType.SHOWERING, Optional.of(app)));
                return true;
            } else if (app instanceof CoffeeMachine) {
                this.update(new Event("COFFEE_TIME", app.getRoom(), 5, EventType.COFFEE_READY, Optional.of(app)));
                return true;
            }
        }
        return false;
    }
}