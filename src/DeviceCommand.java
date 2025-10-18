public class DeviceCommand {
    public enum Type {
        SET_VOLUME,
        HELP,
        EXIT,
        START_PARTY_MODE,
        ACTIVATE_NIGHT_MODE,
        LEAVE_HOME,
        LIGHT_ON,
        LIGHT_OFF,
        SET_TEMPERATURE,
        VIEW_CAMERA
    }

    private final Type type;
    private final int percent;
    private final int temperature;

    public DeviceCommand(Type type, int percent) {
        this.type = type;
        this.percent = percent;
        this.temperature = 0;
    }

    public DeviceCommand(Type type) {
        this(type, 0);
    }

    public DeviceCommand(Type type, int temperature, boolean isTemperature) {
        this.type = type;
        this.temperature = temperature;
        this.percent = 0;
    }

    public Type getType() {
        return type;
    }

    public int getPercent() {
        return percent;
    }

    public int getTemperature() {
        return temperature;
    }
}