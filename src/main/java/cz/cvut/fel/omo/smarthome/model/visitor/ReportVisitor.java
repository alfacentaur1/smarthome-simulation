package cz.cvut.fel.omo.smarthome.model.visitor;

public interface ReportVisitor {
    void visitElement(Object element);
    void getReport();
}
