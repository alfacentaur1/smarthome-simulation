package cz.cvut.fel.omo.smarthome.model.abstractEntities;

import cz.cvut.fel.omo.smarthome.model.eventLogic.Event;
import cz.cvut.fel.omo.smarthome.model.visitor.*;
import cz.cvut.fel.omo.smarthome.simulation.Room;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

/**
 * Abstract base class for all items in the household (Appliances, Sports Equipment).
 * Implements the {@link Element} interface.
 */
@Getter
@Setter
@NoArgsConstructor
public abstract class HouseholdItem implements Element {
    private String name;
    private String manufacturer;
    private List<Event> handledEvents = new ArrayList<>();
    private String model;
    private Room room;
    @Getter
    private int usageLifetime;
    private boolean wasUsedThisTick = false;

    /**
     * Constructs a new HouseholdItem.
     *
     * @param name         the name of the item
     * @param manufacturer the manufacturer of the item
     * @param model        the model identifier
     * @param room         the room where the item is located
     */
    public HouseholdItem(String name, String manufacturer, String model, Room room) {
        this.name = name;
        this.manufacturer = manufacturer;
        this.model = model;
        this.room = room;
        this.usageLifetime = 10;
    }

    /**
     * Repairs the item, resetting its lifetime.
     */
    public void repair() {
        this.usageLifetime = 10;
    }

    /**
     * Resets the usage lifetime to the default value.
     */
    public void resetUsageLifetime() {
        this.usageLifetime = 10;
    }

    /**
     * Accepts the configuration visitor.
     *
     * @param visitor the visitor interface
     */
    @Override
    public void accept(HouseConfigVisitorInterface visitor) {
        visitor.visit(this);
    }

    /**
     * Accepts the event visitor.
     *
     * @param visitor the visitor interface
     */
    @Override
    public void accept(EventVisitorInterface visitor) {
        visitor.visit(this);
    }

    /**
     * Accepts the consumption visitor.
     * By default, household items do not consume energy (overridden by Appliance).
     *
     * @param visitor the visitor interface
     */
    @Override
    public void accept(ConsumptionVisitorInterface visitor) {
        // By default, household items do not consume energy
    }
    /**
     * Accepts the activity report visitor.
     * Items are not active participants, so they are ignored by this visitor.
     *
     * @param visitor the visitor interface
     */
    @Override
    public void accept(ActivityReportVisitorInterface visitor) {
        // Not relevant for items
    }
}