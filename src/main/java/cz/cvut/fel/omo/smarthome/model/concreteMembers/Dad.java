package cz.cvut.fel.omo.smarthome.model.concreteMembers;

import cz.cvut.fel.omo.smarthome.model.*;
import cz.cvut.fel.omo.smarthome.model.visitor.ReportVisitor;

public class Dad extends HouseHoldMember {

    protected Dad(String name, int age) {
        super(name, age);
    }

    /**
     * Dad's unique "brain".
     */
    @Override
    protected void processEvent(Event event) {

        switch (event.getEventType()) {
            case PIPE_LEAK:
                this.closeMainWaterValve();
                completeCurrentAction();
                break;

            case REPAIR_NEEDED:
                if (event.getItemToUse().isPresent()) {
                    HouseholdItem item = event.getItemToUse().get();
                    this.repairAppliance(item);
                } else {
                    System.out.println("    DAD: Repair needed, but no item specified!");
                }
                completeCurrentAction();
                break;

            case COFFEE_READY:
                this.drinkCoffee();
                completeCurrentAction();
                break;

            default:
                System.out.println("    DAD: Ignoring event: " + event.getEventType());
                completeCurrentAction();
                break;
        }
        handledEvents.add(event);
    }

    @Override
    public void accept(ReportVisitor visitor) {
        visitor.visit(this);
    }

    // --- Dad's Unique Actions ---

    private void closeMainWaterValve() {
        System.out.println("    ...Dad is closing the main water valve...");
    }

    private void repairAppliance(HouseholdItem item) {
        System.out.println("    ...Dad is repairing " + item.getName() + "...");
    }

    private void drinkCoffee() {
        System.out.println("    ...Dad is drinking coffee...");
    }

    // --- Other Inherited Methods (must be here because of MemberActions) ---

    @Override
    public void generateEvent() { }


}