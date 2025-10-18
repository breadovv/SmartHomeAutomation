public abstract class DeviceDecorator implements Device {
    protected final Device device;

    protected DeviceDecorator(Device device) {
        this.device = device;
    }

    @Override
    public String getName() {
        return device.getName();
    }

    @Override
    public void turnOn() {
        device.turnOn();
    }

    @Override
    public void turnOff() {
        device.turnOff();
    }

    @Override
    public void setLevel(int level) {
        device.setLevel(level);
    }

    @Override
    public void setMode(DeviceMode mode) {
        device.setMode(mode);
    }

    @Override
    public void operate() {
        device.operate();
    }
}