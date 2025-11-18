package cz.cvut.fel.omo.smarthome.model.concreteMembers;

import cz.cvut.fel.omo.smarthome.model.*;
import cz.cvut.fel.omo.smarthome.model.concreteAppliances.Blinds; // Předpokládám existenci, případně uprav
import cz.cvut.fel.omo.smarthome.model.concreteAppliances.Fridge; // Předpokládám existenci, případně uprav
import cz.cvut.fel.omo.smarthome.model.visitor.ReportVisitor;

import java.util.Optional;
import java.util.Random;

public class Daughter extends HouseHoldMember {

    protected Daughter(String name, int age, Room startRoom) {
        super(name, age, startRoom);
    }

    /**
     * Daughter's unique "brain".
     */
    @Override
    protected void processEvent(Event event) {
        Optional<HouseholdItem> itemOpt = event.getItemToUse();
        boolean actionSuccess = false;

        if (itemOpt.isPresent() && itemOpt.get().getRoom() != this.currentRoom) {
            System.out.println("    DAUGHTER: Moving to " + itemOpt.get().getRoom().getName() + " to handle: " + event.getEventType());
            moveToRoom(itemOpt.get().getRoom());
        }

        switch (event.getEventType()) {
            case FIRE_ALARM:
                this.moveToRoom(event.getItemToUse().get().getRoom());
                actionSuccess = true;
                break;

            case TIME_TO_WAKE_UP:
                if (itemOpt.isPresent() && itemOpt.get() instanceof Appliance) {
                    actionSuccess = this.getBlindsUp(event.getRoom(), (Appliance) event.getItemToUse().get());
                }
                break;

            case BURGLAR_ALARM:
                this.moveToRoom(event.getItemToUse().get().getRoom());
                break;

            case HUNGER:
                if (itemOpt.isPresent() && itemOpt.get() instanceof Appliance) {
                    actionSuccess = this.eat((Appliance) event.getItemToUse().get());
                }
                break;

            case SPORTS_TIME:
                actionSuccess = this.startSport(itemOpt);
                break;

            default:
                System.out.println("    DAUGHTER: Ignoring event: " + event.getEventType());
                return;
        }

        if (actionSuccess) {
            handledEvents.add(event);
        } else {
            System.out.println("    DAUGHTER: Action " + event.getEventType() + " failed. Re-queuing.");
            this.todoList.add(event);
        }

        completeCurrentAction();
    }

    @Override
    public void accept(ReportVisitor visitor) {
        visitor.visit(this);
    }

    @Override
    protected boolean tryAppliance() {
        Optional<Appliance> applianceOpt = getFreeAppliance(this.house.getAllHouseholdItems());
        if (applianceOpt.isPresent()) {
            Appliance app = applianceOpt.get();

            if (app instanceof Blinds) {
                Event applianceEvent = new Event(
                        "SUNNY_DAY",
                        app.getRoom(),
                        10,
                        EventType.TIME_TO_WAKE_UP,
                        Optional.of(app)
                );
                this.update(applianceEvent);
                return true;
            }
            else if (app instanceof Fridge) {
                Event applianceEvent = new Event(
                        "SNACK_TIME",
                        app.getRoom(),
                        10,
                        EventType.HUNGER,
                        Optional.of(app)
                );
                this.update(applianceEvent);
                return true;
            }
        }
        return false;
    }

    //TODO implement this using state pattern later
    //based on passed instance, call appropriate method on the current instance

    private boolean startSport(Optional<HouseholdItem> itemOpt) {
        if(itemOpt.isPresent()) {
            return true;
        }
        return false;
    }

    public boolean getBlindsUp(Room room, Appliance blinds) {
        if (blinds.isInUse()) {
            return false;
        }
        if (this.currentRoom != room) {
            this.moveToRoom(room);
        }
        if (blinds.getUsageLifetime() <= 0) {
            return false;
        }
        blinds.setInUse(true);
        blinds.updatePowerAndLifetimeUsage();
        System.out.println("    ...Daughter is raising the blinds...");
        blinds.setInUse(false);
        return true;
    }

    private boolean eat(Appliance fridge) {
        if (fridge.isInUse()) {
            return false;
        }
        if (fridge.getUsageLifetime() <= 0) {
            return false;
        }
        fridge.setInUse(true);
        fridge.updatePowerAndLifetimeUsage();
        System.out.println("    ...Daughter is eating...");
        fridge.setInUse(false);
        return true;
    }
}