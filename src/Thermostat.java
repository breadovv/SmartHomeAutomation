public class Thermostat implements Device {
    private final String name;
    private boolean on = false;
    private int targetTemperature = 22; // Celsius
    private DeviceMode mode = DeviceMode.NORMAL;

    public Thermostat(String name) {
        this.name = name;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public void turnOn() {
        on = true;
        System.out.println(name + ": Thermostat turned ON.");
    }

    @Override
    public void turnOff() {
        on = false;
        System.out.println(name + ": Thermostat turned OFF.");
    }

    @Override
    public void setLevel(int level) {
        int min = 16;
        int max = 28;
        int mapped = min + (int)Math.round((max - min) * (Math.max(0, Math.min(100, level)) / 100.0));
        targetTemperature = mapped;
        System.out.println(name + ": Target temperature set to " + targetTemperature + "°C.");
    }

    @Override
    public void setMode(DeviceMode mode) {
        this.mode = mode;
        System.out.println(name + ": Mode set to " + mode + ".");
    }

    @Override
    public void operate() {
        if (on) {
            String extra = mode == DeviceMode.ECO ? " (eco)" : "";
            System.out.println(name + ": Regulating temperature to " + targetTemperature + "°C" + extra + ".");
        } else {
            System.out.println(name + ": Thermostat is OFF, nothing to operate.");
        }
    }
}