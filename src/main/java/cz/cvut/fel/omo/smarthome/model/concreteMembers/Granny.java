package cz.cvut.fel.omo.smarthome.model.concreteMembers;

import cz.cvut.fel.omo.smarthome.model.*;
import cz.cvut.fel.omo.smarthome.model.visitor.ReportVisitor;

import java.util.Optional;

public class Granny extends HouseHoldMember {

    protected Granny(String name, int age, Room startRoom) {
        super(name, age, startRoom);
    }

    /**
     * Granny's unique "brain".
     */
    @Override
    protected void processEvent(Event event) {
        boolean actionSuccess = false;
        Optional<HouseholdItem> itemOpt = event.getItemToUse();

        // 1. check if the event is in a different room, if so, move there
        if (itemOpt.isPresent() && itemOpt.get().getRoom() != this.currentRoom) {
            System.out.println("    GRANNY: Moving to " + itemOpt.get().getRoom().getName() + " to handle: " + event.getEventType());
            moveToRoom(itemOpt.get().getRoom());
        }
        switch (event.getEventType()) {

            case TEMPERATURE_LOW:
                if (itemOpt.isPresent() && itemOpt.get() instanceof Appliance) {
                    actionSuccess = this.putOnSweater((Appliance) itemOpt.get());
                }
                break;

            case START_KNITTING:
                if (itemOpt.isPresent() && itemOpt.get() instanceof Appliance) {
                    actionSuccess = this.startKnitting((Appliance) itemOpt.get());
                }
                break;

            case FIRE_ALARM:
                this.moveToRoom(event.getItemToUse().get().getRoom());
                actionSuccess = true;
                break;

            case BURGLAR_ALARM:
                this.moveToRoom(event.getItemToUse().get().getRoom());
                actionSuccess = true;
                break;

            default:
                System.out.println("    GRANNY: Ignoring event: " + event.getEventType());
                return;
        }

        if (actionSuccess) {
            handledEvents.add(event);
        } else {
            System.out.println("    GRANNY: Action " + event.getEventType() + " failed. Re-queuing.");
            this.todoList.add(event);
        }

        completeCurrentAction();
    }

    @Override
    public void accept(ReportVisitor visitor) {
        visitor.visit(this);
    }

    // --- Granny's Unique Actions ---

    private boolean putOnSweater(Appliance heatingSystem) {
        System.out.println("    ...Granny is putting on a sweater...");
        if( heatingSystem.isInUse() || heatingSystem.getUsageLifetime() <=0) {
            System.out.println("    ...Heater is broken or in use...");
            return false;
        }
        heatingSystem.setInUse(true);
        heatingSystem.updatePowerAndLifetimeUsage();
        heatingSystem.setInUse(false);
        return true;
    }

    private boolean startKnitting( Appliance lightingSystem) {
        if(lightingSystem.isInUse()){
            return false;
        }
        if(lightingSystem.getUsageLifetime() <=0){
            return false;
        }
        lightingSystem.setInUse(true);
        lightingSystem.updatePowerAndLifetimeUsage();
        lightingSystem.setInUse(false);

        System.out.println("    ...Granny is starting to knit...");
        return true;
    }
    private boolean runToGarden(Room room){
        this.moveToRoom(room);
        System.out.println("    ...GRANNY is running to the garden...");
        return true;
    }

    // --- Other Inherited Methods ---

    @Override
    public void generateEvent() {
    }
}