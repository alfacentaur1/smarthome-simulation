package cz.cvut.fel.omo.smarthome.model.concreteMembers;

import cz.cvut.fel.omo.smarthome.model.*;
import cz.cvut.fel.omo.smarthome.model.visitor.ReportVisitor;

public class Granny extends HouseHoldMember {

    protected Granny(String name, int age) {
        super(name, age);
    }

    /**
     * Granny's unique "brain".
     */
    @Override
    protected void processEvent(Event event) {

        switch (event.getEventType()) {

            case TEMPERATURE_LOW:
                System.out.println("    GRANNY: Brr, it's cold.");
                this.putOnSweater();
                completeCurrentAction();
                break;

            case TIME_TO_COOK:
                System.out.println("    GRANNY: It's time to cook, dear.");
                this.startCooking();
                completeCurrentAction();
                break;

            default:
                System.out.println("    GRANNY: Ignoring event: " + event.getEventType());
                completeCurrentAction();
                break;
        }
        handledEvents.add(event);
    }

    // --- Granny's Unique Actions ---

    private void putOnSweater() {
        System.out.println("    ...Granny is putting on a sweater...");
    }


    private void startCooking() {
        System.out.println("    ...Granny is starting to cook dinner...");
        // This method must eventually call completeCurrentAction() itself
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

