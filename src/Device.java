public interface Device {
    String getName();

    void turnOn();

    void turnOff();

    void setLevel(int level);

    void setMode(DeviceMode mode);

    void operate();
}