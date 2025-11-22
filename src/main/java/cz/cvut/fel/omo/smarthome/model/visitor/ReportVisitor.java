package cz.cvut.fel.omo.smarthome.model.visitor;

import cz.cvut.fel.omo.smarthome.model.Room;
import cz.cvut.fel.omo.smarthome.model.concreteAppliances.*;
import cz.cvut.fel.omo.smarthome.model.concreteMembers.*;

public interface ReportVisitor {
    void visit(Room room);

    void visit(Mom mom);
    void visit(Dad dad);
    void visit(Son son);
    void visit(Daughter daughter);
    void visit(Granny granny);
    void visit(Pet pet);

    void visit(AlarmSystem alarm);
    void visit(Blinds blinds);
    void visit(CoffeeMachine coffee);
    void visit(Door door);
    void visit(Fridge fridge);
    void visit(HeatingSystem heater);
    void visit(LightningSystem lights);
    void visit(PetFeeder feeder);
    void visit(Ventilation ventilation);
    void visit(WateringSystem watering);

    void getReport();
}