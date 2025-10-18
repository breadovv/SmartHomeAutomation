public class RemoteAccessDecorator extends DeviceDecorator {
    public RemoteAccessDecorator(Device device) {
        super(device);
    }

    @Override
    public void turnOn() {
        System.out.println("RemoteAccess: Sending TURN ON to " + getName() + " over internet.");
        super.turnOn();
    }

    @Override
    public void turnOff() {
        System.out.println("RemoteAccess: Sending TURN OFF to " + getName() + " over internet.");
        super.turnOff();
    }

    @Override
    public void setLevel(int level) {
        System.out.println("RemoteAccess: Sending SET LEVEL=" + level + " to " + getName() + ".");
        super.setLevel(level);
    }

    @Override
    public void setMode(DeviceMode mode) {
        System.out.println("RemoteAccess: Sending SET MODE=" + mode + " to " + getName() + ".");
        super.setMode(mode);
    }

    @Override
    public void operate() {
        System.out.println("RemoteAccess: Executing OPERATE on " + getName() + " remotely.");
        super.operate();
    }
}