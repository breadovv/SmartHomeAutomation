public class Light implements Device {
    private final String name;
    private boolean on = false;
    private int brightness = 100; // 0-100
    private DeviceMode mode = DeviceMode.NORMAL;

    public Light(String name) {
        this.name = name;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public void turnOn() {
        on = true;
        System.out.println(name + ": Light turned ON.");
    }

    @Override
    public void turnOff() {
        on = false;
        System.out.println(name + ": Light turned OFF.");
    }

    @Override
    public void setLevel(int level) {
        brightness = Math.max(0, Math.min(100, level));
        System.out.println(name + ": Brightness set to " + brightness + ".");
    }

    @Override
    public void setMode(DeviceMode mode) {
        this.mode = mode;
        System.out.println(name + ": Mode set to " + mode + ".");
    }

    @Override
    public void operate() {
        if (on) {
            System.out.println(name + ": Emitting light - mode " + mode + ", brightness " + brightness + ".");
        } else {
            System.out.println(name + ": Light is OFF, nothing to operate.");
        }
    }
}