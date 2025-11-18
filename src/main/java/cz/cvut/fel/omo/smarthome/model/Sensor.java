package cz.cvut.fel.omo.smarthome.model;


import cz.cvut.fel.omo.smarthome.model.observer.Observer;
import cz.cvut.fel.omo.smarthome.model.observer.Subject;
import cz.cvut.fel.omo.smarthome.model.proxy.SensorInterface;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Setter
@Getter
public abstract class Sensor implements SensorInterface {
    protected List<Observer> observers;

    private String name;
    private String model;
    private Room room;

    public Sensor(String name, String model, Room room) {
        this.name = name;
        this.model = model;
        observers = new ArrayList<>();
        this.room = room;
    }

    public Sensor(String name, String model){
        this.name = name;
        this.model = model;
        observers = new ArrayList<>();
        this.room = null;
    }

    @Override
    public void attach(Observer observer) {
        if (!observers.contains(observer)) {
            observers.add(observer);
        }
    }

    @Override
    public void detach(Observer observer) {
        observers.remove(observer);
    }

    @Override
    public abstract void notifyObservers(Event event);

    public abstract void generateEvent();

    //method to find an appliance of a specific type in the current room
    protected Optional<HouseholdItem> findApplianceInCurrentRoom(Class<? extends HouseholdItem> applianceType) {
        if (this.room == null) {
            return Optional.empty();
        }
        List<Appliance> appliances = this.room.getAppliances();
        for (HouseholdItem app : appliances) {
            if (applianceType.isInstance(app)) {
                return Optional.of(app);
            }
        }

        return Optional.empty();
    }

    @Override
    public double readValue() {
        return 0;
    }
}
