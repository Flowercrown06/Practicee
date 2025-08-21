package mentor_lesson8_smartHomeSystem;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        HomeAutomationController controller = new HomeAutomationController();

        Device light = new Light("Hall Light");
        AirConditioner ac = new AirConditioner("Bedroom AC");

        controller.registerDevice(light);
        controller.registerDevice(ac);

        Command turnOnLight = new TurnOnCommand(light);
        Command turnOnAC = new TurnOnCommand(ac);
        Command setTemp = new SetTemperatureCommand(ac, 21);

        turnOnLight.execute();
        turnOnAC.execute();
        setTemp.execute();

        controller.checkAllStatuses();

        DeviceStatusMonitor monitor = new DeviceStatusMonitor(List.of(light, ac));
        monitor.checkStatuses();
    }
}
