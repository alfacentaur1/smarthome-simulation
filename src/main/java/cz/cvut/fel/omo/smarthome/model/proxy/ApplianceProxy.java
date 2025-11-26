package cz.cvut.fel.omo.smarthome.model.proxy;

import cz.cvut.fel.omo.smarthome.model.abstractEntities.Appliance;
import cz.cvut.fel.omo.smarthome.model.abstractEntities.HouseHoldMember;
import cz.cvut.fel.omo.smarthome.simulation.Room;
import cz.cvut.fel.omo.smarthome.model.concreteMembers.Dad;
import cz.cvut.fel.omo.smarthome.model.eventLogic.Event;
import cz.cvut.fel.omo.smarthome.model.eventLogic.EventType;
import lombok.Getter;

import java.util.Optional;

/**
 * Proxy for Appliance.
 * Intercepts the use() method to check for breakage and triggers urgent repairs.
 * All other methods are delegated directly to the underlying Appliance.
 */
@Getter
public class ApplianceProxy implements ApplianceInterface {
    private final Appliance appliance;

    public ApplianceProxy(Appliance appliance) {
        this.appliance = appliance;
    }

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
                System.out.println("PROXY: Could not find Dad to repair " + appliance.getName());
            }
        }
    }

    @Override
    public void turnOn() {
        appliance.turnOn();
    }

    @Override
    public void turnOff() {
        appliance.turnOff();
    }

    @Override
    public boolean isAvailable() {
        return appliance.isAvailable();
    }

    @Override
    public void updatePowerUsageAndLifetime() {
        appliance.updatePowerUsageAndLifetime();
    }

    @Override
    public void setUsedThisTick(boolean wasUsedThisTick) {
        appliance.setUsedThisTick(wasUsedThisTick);
    }

    @Override
    public void resetWasUsedThisTick() {
        appliance.resetWasUsedThisTick();
    }

    @Override
    public void repair() {
        appliance.repair();
    }

    @Override
    public String getName() {
        return appliance.getName();
    }

    @Override
    public Room getRoom() {
        return appliance.getRoom();
    }
}