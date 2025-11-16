package cz.cvut.fel.omo.smarthome.model.concreteMembers;

import cz.cvut.fel.omo.smarthome.model.*;
import cz.cvut.fel.omo.smarthome.model.visitor.ReportVisitor;

public class Daughter extends HouseHoldMember {

    protected Daughter(String name, int age) {
        super(name, age);
    }

    /**
     * Daughter's unique "brain".
     */
    @Override
    protected void processEvent(Event event) {

        switch (event.getEventType()) {

            case FIRE_ALARM:
                this.saveHamster();
                completeCurrentAction();
                break;

            case TIME_TO_WAKE_UP:
                this.turnOffComputer(); // Calls specific method
                completeCurrentAction();
                break;

            default:
                System.out.println("    DAUGHTER: Ignoring event: " + event.getEventType());
                completeCurrentAction();
                break;
        }
        handledEvents.add(event);
    }

    // --- Daughter's Unique Actions ---

    private void turnOffComputer() {
        System.out.println("    ...Daughter is turning off the computer...");
    }

    private void saveHamster() {
        System.out.println("    ...Daughter is saving the hamster!...");
    }

    // --- Other Inherited Methods (must be here because of MemberActions) ---

    @Override
    public void generateEvent() {
    }
    @Override
    public void accept(ReportVisitor visitor) {
        visitor.visit(this);
    }


}

