package cz.cvut.fel.omo.smarthome.model.abstractEntities;

import cz.cvut.fel.omo.smarthome.model.eventLogic.Event;
import cz.cvut.fel.omo.smarthome.model.visitor.Element;
import cz.cvut.fel.omo.smarthome.model.visitor.EventVisitorInterface;
import cz.cvut.fel.omo.smarthome.model.visitor.HouseConfigVisitorInterface;
import cz.cvut.fel.omo.smarthome.model.visitor.Report;
import cz.cvut.fel.omo.smarthome.simulation.Room;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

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

    public HouseholdItem(String name, String manufacturer, String model, Room room) {
        this.name = name;
        this.manufacturer = manufacturer;
        this.model = model;
        this.room = room;
        this.usageLifetime = 10;
    }

    @Override
    public void accept(Report visitor) {
        if (visitor instanceof EventVisitorInterface) {
            accept((EventVisitorInterface) visitor);
        } else if (visitor instanceof HouseConfigVisitorInterface) {
            accept((HouseConfigVisitorInterface) visitor);
        }
    }

    public void accept(EventVisitorInterface visitor) {
        visitor.visit(this);
    }

    // 3. Konkrétní metoda pro Config
    public void accept(HouseConfigVisitorInterface visitor) {
        visitor.visit(this);
    }

    public void repair() {
        this.usageLifetime = 10;
    }

    public void resetUsageLifetime() {
        this.usageLifetime = 10;
    }

}