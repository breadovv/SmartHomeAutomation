public class EnergySavingDecorator extends DeviceDecorator {
    public EnergySavingDecorator(Device device) {
        super(device);
    }

    @Override
    public void turnOn() {
        System.out.println("EnergySaving: Optimizing power usage for " + getName() + ".");
        super.turnOn();
    }

    @Override
    public void setLevel(int level) {
        int optimized = Math.min(level, 70); // cap at 70 for energy saving
        if (optimized != level) {
            System.out.println("EnergySaving: Adjusting level from " + level + " to " + optimized + " for " + getName() + ".");
        } else {
            System.out.println("EnergySaving: Level " + level + " is efficient for " + getName() + ".");
        }
        super.setLevel(optimized);
    }

    @Override
    public void setMode(DeviceMode mode) {
        if (mode == DeviceMode.NORMAL) {
            System.out.println("EnergySaving: Switching to ECO mode for " + getName() + " (from NORMAL).");
            super.setMode(DeviceMode.ECO);
        } else {
            System.out.println("EnergySaving: Mode " + mode + " requested for " + getName() + ".");
            super.setMode(mode);
        }
    }

    @Override
    public void operate() {
        System.out.println("EnergySaving: Applying runtime optimizations for " + getName() + ".");
        super.operate();
    }
}