package cz.cvut.fel.omo.smarthome.model.proxy;

import cz.cvut.fel.omo.smarthome.model.abstractEntities.Appliance;
import cz.cvut.fel.omo.smarthome.model.abstractEntities.HouseHoldMember;
import cz.cvut.fel.omo.smarthome.simulation.Room;
import cz.cvut.fel.omo.smarthome.model.concreteMembers.Dad;
import cz.cvut.fel.omo.smarthome.model.eventLogic.Event;
import cz.cvut.fel.omo.smarthome.model.eventLogic.EventType;
import lombok.Getter;
import lombok.extern.java.Log;

import java.util.Optional;

/**
 * Proxy for {@link Appliance}.
 * Intercepts the {@code use()} method to check for breakage immediately after use
 * and triggers an urgent repair event if necessary (notifying {@link Dad}).
 * All other methods are delegated directly to the underlying {@link Appliance}.
 * Implements the Proxy pattern.
 */
@Getter
@Log
public class ApplianceProxy implements ApplianceInterface {
    private final Appliance appliance;

    /**
     * Constructs the proxy around a real appliance object.
     *
     * @param appliance The real appliance to delegate calls to.
     */
    public ApplianceProxy(Appliance appliance) {
        this.appliance = appliance;
    }

    /**
     * Intercepts the usage action.
     * 1. Delegates {@code use()} to the real appliance.
     * 2. Delegates consumption update.
     * 3. Checks if the appliance broke during use and notifies {@link Dad} for urgent repair.
     */
    @Override
    public void use() {
        //delegate the actual action to the real appliance
        appliance.use();
        appliance.updatePowerUsageAndLifetime();

        //check if it broke during use
        if (appliance.isBroken()) {
            System.out.println("PROXY: " + appliance.getName() + " broke! Notifying Dad immediately.");
            notifyDadForRepair();
        }
    }

    /**
     * Finds {@link Dad} in the house and sends a high-priority {@code REPAIR_NEEDED} event
     * referencing the broken appliance.
     */
    private void notifyDadForRepair() {
        Room room = appliance.getRoom();
        if (room != null && room.getHouse() != null) {
            //find Dad in the house
            Optional<HouseHoldMember> dadOpt = room.getHouse().getAllMembers().stream()
                    .filter(m -> m instanceof Dad)
                    .findFirst();

            if (dadOpt.isPresent()) {
                Dad dad = (Dad) dadOpt.get();
                //create high priority event with the REAL appliance
                Event repairEvent = new Event(
                        "URGENT_REPAIR",
                        room,
                        1000, //very high priority
                        EventType.REPAIR_NEEDED,
                        Optional.of(appliance)
                );
                dad.update(repairEvent);
            } else {
                log.info("PROXY: Could not find Dad to repair " + appliance.getName());
            }
        }
    }

    /** Delegates to the real appliance. */
    @Override
    public void turnOn() {
        appliance.turnOn();
    }

    /** Delegates to the real appliance. */
    @Override
    public void turnOff() {
        appliance.turnOff();
    }

    /** Delegates to the real appliance. */
    @Override
    public boolean isAvailable() {
        return appliance.isAvailable();
    }

    /** Delegates to the real appliance. */
    @Override
    public void updatePowerUsageAndLifetime() {
        appliance.updatePowerUsageAndLifetime();
    }

    /** Delegates to the real appliance. */
    @Override
    public void setUsedThisTick(boolean wasUsedThisTick) {
        appliance.setUsedThisTick(wasUsedThisTick);
    }

    /** Delegates to the real appliance. */
    @Override
    public void resetWasUsedThisTick() { 
        appliance.resetWasUsedThisTick();
    }

    /** Delegates to the real appliance. */
    @Override
    public void repair() {
        appliance.repair();
    }

    /** Delegates to the real appliance. */
    @Override
    public String getName() {
        return appliance.getName();
    }

    /** Delegates to the real appliance. */
    @Override
    public Room getRoom() {
        return appliance.getRoom();
    }
}