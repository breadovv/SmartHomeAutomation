public class HomeAutomationFacade {
    private final Device light;
    private final Device music;
    private final Device thermostat;
    private final Device camera;

    public HomeAutomationFacade(Device light, Device music, Device thermostat, Device camera) {
        this.light = light;
        this.music = music;
        this.thermostat = thermostat;
        this.camera = camera;
    }

    public void activateNightMode() {
        System.out.println("\n=== Activating Night Mode ===");
        light.turnOff();

        thermostat.setMode(DeviceMode.ECO);
        thermostat.turnOn();
        thermostat.operate();

        camera.turnOn();
        camera.setMode(DeviceMode.SECURITY);
        camera.setLevel(80);
        camera.operate();
        System.out.println("=== Night Mode Activated ===\n");
    }

    public void startPartyMode() {
        System.out.println("\n=== Starting Party Mode ===");
        light.turnOn();
        light.setMode(DeviceMode.DIM);
        light.setLevel(40);
        light.operate();

        music.turnOn();
        music.setMode(DeviceMode.PARTY);
        music.setLevel(80);
        music.operate();
        System.out.println("=== Party Mode Started ===\n");
    }

    public void leaveHome() {
        System.out.println("\n=== Leaving Home ===");
        light.turnOff();
        music.turnOff();

        thermostat.setMode(DeviceMode.ECO);
        thermostat.turnOn();
        thermostat.operate();

        camera.turnOn();
        camera.setMode(DeviceMode.SECURITY);
        camera.setLevel(80);
        camera.operate();
        System.out.println("=== Home Secured. Goodbye! ===\n");
    }
}