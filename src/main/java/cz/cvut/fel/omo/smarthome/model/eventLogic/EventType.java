package cz.cvut.fel.omo.smarthome.model.eventLogic;

/**
 * Enumeration defining all possible types of events that can occur in the smart home system.
 */
public enum EventType {
    FIRE_ALARM,
    PIPE_LEAK,
    TIME_TO_COOK,
    REPAIR_NEEDED,
    COFFEE_READY,
    TIME_TO_WAKE_UP,
    SHOWERING,
    TEMPERATURE_LOW,
    TEMPERATURE_HIGH,
    PET_NEEDS_FOOD,
    BURGLAR_ALARM,
    HIGH_WIND_DETECTED,
    LOW_HUMIDITY_DETECTED,
    TIME_TO_WATER,
    EVENING_MODE,
    SPORTS_TIME,
    HUNGER,
    START_KNITTING,
    STUDY,
    EMPTY // Used as a null/placeholder type
}