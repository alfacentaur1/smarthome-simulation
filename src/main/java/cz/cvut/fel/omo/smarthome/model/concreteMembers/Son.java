package cz.cvut.fel.omo.smarthome.model.concreteMembers;

import cz.cvut.fel.omo.smarthome.model.*;
import cz.cvut.fel.omo.smarthome.model.visitor.ReportVisitor;

public class Son extends HouseHoldMember {

    protected Son(String name, int age, Room startRoom) {
        super(name, age, startRoom);
    }

    /**
     * Son's unique "brain".
     */
    @Override
    protected void processEvent(Event event) {
        boolean actionSuccess = false;

        switch (event.getEventType()) {

            case MORNING_ALARM:
                actionSuccess = this.turnOffAlarm();
                break;

            case PLAY_GAMES:
                actionSuccess = this.playOnComputer();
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
                System.out.println("    SON: Ignoring event: " + event.getEventType());
                actionSuccess = true;
                break;
        }


        if (actionSuccess) {
            handledEvents.add(event);
        } else {
            System.out.println("    SON: Action " + event.getEventType() + " failed. Re-queuing.");
            this.todoList.add(event);
        }

        completeCurrentAction();
    }

    @Override
    public void accept(ReportVisitor visitor) {
        visitor.visit(this);
    }

    // --- Son's Unique Actions ---

    private boolean turnOffAlarm(){
        System.out.println("    ...Son hit the snooze button...");
        return true;
    }

    private boolean playOnComputer() {
        System.out.println("    ...Son is playing on the computer...");
        return true;
    }
    private boolean runToGarden(Room room){
        this.moveToRoom(room);
        System.out.println("    ...Son is running to the garden...");
        return true;
    }

    // --- Other Inherited Methods ---

    @Override
    public void generateEvent() { }

}