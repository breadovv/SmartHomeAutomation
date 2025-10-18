public class ConsoleUI {
    public static void printWelcome() {
        System.out.println();
        System.out.println("==============================");
        System.out.println("Welcome to Smart Home");
        System.out.println("==============================");
        System.out.println();
        System.out.println("Available Functionalities:");
        System.out.println("- Control devices: Light, Music System, Thermostat, Security Camera");
        System.out.println("- Dynamic features via decorators: Voice Control, Energy Saving, Remote Access");
        System.out.println("- High-level modes via facade: Night Mode, Party Mode, Leave Home");
        System.out.println();
        printHelp();
    }

    public static void printHelp() {
        System.out.println("Supported Commands:");
        System.out.println("- turn lights on                   Switch lights on");
        System.out.println("- turn lights off                  Switch lights off");
        System.out.println("- set temperature to <degrees>     Adjust thermostat (16-28°C)");
        System.out.println("- view camera feed                 Show security camera status");
        System.out.println("- put volume on <percent>%         Set music volume (0-100)");
        System.out.println("- start party mode                 Lights dim, music at high volume");
        System.out.println("- activate night mode              Lights off, thermostat eco, cameras on");
        System.out.println("- leave home                       Turn off all devices, enable security");
        System.out.println("- help                             Show this list of commands");
        System.out.println("- exit                             Exit the program");
        System.out.println();
    }
}