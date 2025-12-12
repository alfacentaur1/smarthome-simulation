package cz.cvut.fel.omo.smarthome.model.visitor;

/**
 * Interface for elements that can be visited by various visitors.
 * Defines specific accept methods for each supported visitor interface to ensure type safety without casting.
 */
public interface Element {

    /**
     * Accepts a configuration visitor.
     *
     * @param visitor the configuration visitor
     */
    void accept(HouseConfigVisitorInterface visitor);

    /**
     * Accepts a consumption visitor.
     *
     * @param visitor the consumption visitor
     */
    void accept(ConsumptionVisitorInterface visitor);

    /**
     * Accepts an event visitor.
     *
     * @param visitor the event visitor
     */
    void accept(EventVisitorInterface visitor);

    /**
     * Accepts an activity report visitor.
     *
     * @param visitor the activity report visitor
     */
    void accept(ActivityReportVisitorInterface visitor);
}