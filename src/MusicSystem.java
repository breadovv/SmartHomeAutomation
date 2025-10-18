public class MusicSystem implements Device {
    private final String name;
    private boolean on = false;
    private int volume = 50;
    private DeviceMode mode = DeviceMode.NORMAL;

    public MusicSystem(String name) {
        this.name = name;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public void turnOn() {
        on = true;
        System.out.println(name + ": Music system turned ON.");
    }

    @Override
    public void turnOff() {
        on = false;
        System.out.println(name + ": Music system turned OFF.");
    }

    @Override
    public void setLevel(int level) {
        volume = Math.max(0, Math.min(100, level));
        System.out.println(name + ": Volume set to " + volume + ".");
    }

    @Override
    public void setMode(DeviceMode mode) {
        this.mode = mode;
        System.out.println(name + ": Mode set to " + mode + ".");
    }

    @Override
    public void operate() {
        if (on) {
            System.out.println(name + ": Playing music - mode " + mode + ", volume " + volume + ".");
        } else {
            System.out.println(name + ": Music system is OFF, nothing to operate.");
        }
    }
}