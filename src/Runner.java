import java.util.Scanner;

public class Runner {
    private final Device light;
    private final Device music;
    private final Device thermostat;
    private final Device camera;
    private final HomeAutomationFacade facade;
    private final CommandParser parser = new CommandParser();

    public Runner() {
        Device baseLight = new Light("Living Room Light");
        Device baseMusic = new MusicSystem("Main Music System");
        Device baseThermostat = new Thermostat("Nest Thermostat");
        Device baseCamera = new SecurityCamera("Front Door Camera");

        this.light = new EnergySavingDecorator(new VoiceControlDecorator(baseLight));
        this.music = baseMusic;
        this.thermostat = new EnergySavingDecorator(new RemoteAccessDecorator(baseThermostat));
        this.camera = new RemoteAccessDecorator(baseCamera);

        this.facade = new HomeAutomationFacade(light, music, thermostat, camera);
    }

    public void run() {
        ConsoleUI.printWelcome();
        Scanner scanner = new Scanner(System.in);
        boolean running = true;
        while (running) {
            if (!scanner.hasNextLine()) break;
            String line = scanner.nextLine();
            DeviceCommand cmd = parser.parse(line);
            if (cmd == null) continue;
            if (cmd.getType() == DeviceCommand.Type.EXIT) break;
            if (cmd.getType() == DeviceCommand.Type.HELP) {
                ConsoleUI.printHelp();
                continue;
            }
            execute(cmd);
        }
    }

    private void execute(DeviceCommand cmd) {
        if (cmd.getType() == DeviceCommand.Type.SET_VOLUME) {
            music.setLevel(cmd.getPercent());
        } else if (cmd.getType() == DeviceCommand.Type.LIGHT_ON) {
            light.turnOn();
            light.operate();
        } else if (cmd.getType() == DeviceCommand.Type.LIGHT_OFF) {
            light.turnOff();
        } else if (cmd.getType() == DeviceCommand.Type.SET_TEMPERATURE) {
            int min = 16;
            int max = 28;
            int t = Math.max(min, Math.min(max, cmd.getTemperature()));
            int pct = (int)Math.round(100.0 * (t - min) / (max - min));
            thermostat.setLevel(pct);
            thermostat.turnOn();
            thermostat.operate();
        } else if (cmd.getType() == DeviceCommand.Type.VIEW_CAMERA) {
            camera.turnOn();
            camera.setMode(DeviceMode.SECURITY);
            camera.operate();
        } else if (cmd.getType() == DeviceCommand.Type.START_PARTY_MODE) {
            facade.startPartyMode();
        } else if (cmd.getType() == DeviceCommand.Type.ACTIVATE_NIGHT_MODE) {
            facade.activateNightMode();
        } else if (cmd.getType() == DeviceCommand.Type.LEAVE_HOME) {
            facade.leaveHome();
        }
    }

    public static void main(String[] args) {
        new Runner().run();
    }
}