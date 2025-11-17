package cz.cvut.fel.omo.smarthome.model.visitor;

public interface Element {
    void accept(ReportVisitor visitor);
}
