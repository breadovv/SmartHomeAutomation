public class SecurityCamera implements Device {
    private final String name;
    private boolean active = false;
    private int sensitivity = 50; // 0-100
    private DeviceMode mode = DeviceMode.SECURITY;

    public SecurityCamera(String name) {
        this.name = name;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public void turnOn() {
        active = true;
        System.out.println(name + ": Security camera ENABLED.");
    }

    @Override
    public void turnOff() {
        active = false;
        System.out.println(name + ": Security camera DISABLED.");
    }

    @Override
    public void setLevel(int level) {
        sensitivity = Math.max(0, Math.min(100, level));
        System.out.println(name + ": Motion sensitivity set to " + sensitivity + ".");
    }

    @Override
    public void setMode(DeviceMode mode) {
        this.mode = mode;
        System.out.println(name + ": Mode set to " + mode + ".");
    }

    @Override
    public void operate() {
        if (active) {
            System.out.println(name + ": Monitoring - mode " + mode + ", sensitivity " + sensitivity + ".");
        } else {
            System.out.println(name + ": Camera is DISABLED, nothing to operate.");
        }
    }
}