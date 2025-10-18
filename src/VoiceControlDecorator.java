public class VoiceControlDecorator extends DeviceDecorator {
    public VoiceControlDecorator(Device device) {
        super(device);
    }

    @Override
    public void turnOn() {
        System.out.println("VoiceControl: \"Turn on " + getName() + "\" command recognized.");
        super.turnOn();
    }

    @Override
    public void turnOff() {
        System.out.println("VoiceControl: \"Turn off " + getName() + "\" command recognized.");
        super.turnOff();
    }

    @Override
    public void setLevel(int level) {
        System.out.println("VoiceControl: \"Set level to " + level + "\" for " + getName() + ".");
        super.setLevel(level);
    }

    @Override
    public void setMode(DeviceMode mode) {
        System.out.println("VoiceControl: \"Set mode to " + mode + "\" for " + getName() + ".");
        super.setMode(mode);
    }

    @Override
    public void operate() {
        System.out.println("VoiceControl: Executing voice command for " + getName() + ".");
        super.operate();
    }
}