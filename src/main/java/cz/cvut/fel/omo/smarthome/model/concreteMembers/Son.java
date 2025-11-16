package cz.cvut.fel.omo.smarthome.model.concreteMembers;

import cz.cvut.fel.omo.smarthome.model.*;
import cz.cvut.fel.omo.smarthome.model.visitor.ReportVisitor;

public class Son extends HouseHoldMember {

    protected Son(String name, int age) {
        super(name, age);
    }

    /**
     * Son's unique "brain".
     */
    @Override
    protected void processEvent(Event event) {

        switch (event.getEventType()) {

            case MORNING_ALARM:
                this.turnOffAlarm();
                completeCurrentAction();
                break;

            case PLAY_GAMES:
                this.playOnComputer();
                completeCurrentAction();
                break;

            default:
                System.out.println("    SON: Ignoring event: " + event.getEventType());
                completeCurrentAction();
                break;
        }

        handledEvents.add(event);
    }

    // --- Son's Unique Actions ---

    private void turnOffAlarm(){
        System.out.println("    ...Son hit the snooze button...");
    }

    private void playOnComputer() {
        System.out.println("    ...Son is playing on the computer...");

    }

    // --- Other Inherited Methods (must be here because of MemberActions) ---

    @Override
    public void generateEvent() { }

    @Override
    public void accept(ReportVisitor visitor) {
        visitor.visit(this);
    }

}