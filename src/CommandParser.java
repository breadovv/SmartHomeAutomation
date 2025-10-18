import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class CommandParser {
    private static final Pattern SET_VOLUME = Pattern.compile("^\\s*put\\s+volume\\s+on\\s+(\\d{1,3})%\\s*$", Pattern.CASE_INSENSITIVE);
    private static final Pattern LIGHT_ON = Pattern.compile("^\\s*(?:turn\\s+lights?\\s+on|lights?\\s+on)\\s*$", Pattern.CASE_INSENSITIVE);
    private static final Pattern LIGHT_OFF = Pattern.compile("^\\s*(?:turn\\s+lights?\\s+off|lights?\\s+off)\\s*$", Pattern.CASE_INSENSITIVE);
    private static final Pattern SET_TEMP = Pattern.compile("^\\s*set\\s+(?:temperature|thermostat)\\s+(?:to\\s+)?(\\d{1,2})\\s*(?:c|°c)?\\s*$", Pattern.CASE_INSENSITIVE);
    private static final Pattern VIEW_CAMERA = Pattern.compile("^\\s*(?:view\\s+camera(?:\\s+feed)?)\\s*$", Pattern.CASE_INSENSITIVE);

    public DeviceCommand parse(String input) {
        if (input == null) return null;
        String normalized = input.trim().toLowerCase();
        Matcher m = SET_VOLUME.matcher(input);
        if (m.matches()) {
            int p = Integer.parseInt(m.group(1));
            int pct = Math.max(0, Math.min(100, p));
            return new DeviceCommand(DeviceCommand.Type.SET_VOLUME, pct);
        }
        if (normalized.equals("help")) return new DeviceCommand(DeviceCommand.Type.HELP);
        if (normalized.equals("exit")) return new DeviceCommand(DeviceCommand.Type.EXIT);
        if (normalized.equals("start party mode")) return new DeviceCommand(DeviceCommand.Type.START_PARTY_MODE);
        if (normalized.equals("activate night mode")) return new DeviceCommand(DeviceCommand.Type.ACTIVATE_NIGHT_MODE);
        if (normalized.equals("leave home")) return new DeviceCommand(DeviceCommand.Type.LEAVE_HOME);
        if (LIGHT_ON.matcher(input).matches()) return new DeviceCommand(DeviceCommand.Type.LIGHT_ON);
        if (LIGHT_OFF.matcher(input).matches()) return new DeviceCommand(DeviceCommand.Type.LIGHT_OFF);
        m = SET_TEMP.matcher(input);
        if (m.matches()) {
            int t = Integer.parseInt(m.group(1));
            return new DeviceCommand(DeviceCommand.Type.SET_TEMPERATURE, t, true);
        }
        if (VIEW_CAMERA.matcher(input).matches()) return new DeviceCommand(DeviceCommand.Type.VIEW_CAMERA);
        return null;
    }
}