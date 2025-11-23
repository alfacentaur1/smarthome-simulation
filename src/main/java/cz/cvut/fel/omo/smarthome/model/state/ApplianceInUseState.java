package cz.cvut.fel.omo.smarthome.model.state;

    import cz.cvut.fel.omo.smarthome.model.abstractEntities.Appliance;
    import lombok.extern.java.Log;

@Log
public class ApplianceInUseState implements ApplianceState {
    @Override
    public ApplianceState turnOn(Appliance appliance) {
        log.info(appliance.getName() + " is already on and in use.");
        return this;
    }
    @Override
    public ApplianceState turnOff(Appliance appliance) {
        log.info(appliance.getName() + " can't be turned off while being actively used by a household member.");
        return new ApplianceOffState();
    }
    @Override
    public ApplianceState use(Appliance appliance) {
        log.info(appliance.getName() + " is already being used.");
        return this;
    }
    @Override
    public ApplianceState repair(Appliance appliance) {
        log.info(appliance.getName() + " cannot be repaired while it is in use.");
        return this;
    }
    @Override
    public boolean isInUse() {
        return true;
    }
}