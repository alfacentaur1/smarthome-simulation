package cz.cvut.fel.omo.smarthome.model.visitor;

/**
 * Interface defining the contract for any class responsible for generating a report.
 */
public interface Report {
    /**
     * Executes the report generation and output process (e.g., writing to a file).
     */
    void getReport();
}