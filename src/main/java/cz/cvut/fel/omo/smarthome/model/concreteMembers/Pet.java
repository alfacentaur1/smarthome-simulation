package cz.cvut.fel.omo.smarthome.model.concreteMembers;

import cz.cvut.fel.omo.smarthome.model.*;
import cz.cvut.fel.omo.smarthome.model.visitor.ReportVisitor;

public class Pet extends HouseHoldMember {

    protected Pet(String name, int age) {
        super(name, age);
    }

    /**
     * Pet's unique "brain".
     */
    @Override
    protected void processEvent(Event event) {

        switch (event.getEventType()) {

            case PET_NEEDS_FOOD:
                System.out.println("    PET (" + getName() + "): Woof! Time to eat.");
                this.eat();
                completeCurrentAction();
                break;

            case FIRE_ALARM:
                System.out.println("    PET (" + getName() + "): BARK BARK BARK!");
                this.panic();
                completeCurrentAction();
                break;

            default:
                // Pets ignore most events
                completeCurrentAction();
                break;
        }
        handledEvents.add(event);
    }

    // --- Pet's Unique Actions ---

    private void eat(){
        System.out.println("    ...Pet is eating...");
    }

    private void panic(){
        System.out.println("    ...Pet is running around panicked...");
    }

    // --- Other Inherited Methods (must be here because of MemberActions) ---

    @Override
    public void generateEvent() { }

    @Override
    public void accept(ReportVisitor visitor) {
        visitor.visit(this);
    }

}


