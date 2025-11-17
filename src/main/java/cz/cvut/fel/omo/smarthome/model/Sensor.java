package cz.cvut.fel.omo.smarthome.model;


import cz.cvut.fel.omo.smarthome.model.observer.Observer;
import cz.cvut.fel.omo.smarthome.model.observer.Subject;

import java.util.List;

public abstract class Sensor implements Subject {
    protected List<Observer> observers;

    private String name;
    private String model;

    public Sensor(String name, String model) {
        this.name = name;
        this.model = model;
    }

    public String getName() {
        return name;
    }

    public String getModel() {
        return model;
    }



}
