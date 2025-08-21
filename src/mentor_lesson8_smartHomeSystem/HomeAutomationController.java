package mentor_lesson8_smartHomeSystem;
import java.util.ArrayList;
import java.util.List;

public class HomeAutomationController {
    private List<Device> devices = new ArrayList<>();

    public void registerDevice(Device device) {
        devices.add(device);
        Logger.info(device.getName() + " registered.");
    }

    public void checkAllStatuses() {
        for (Device device : devices) {
            Logger.info(device.getStatus());
        }
    }

    public List<Device> getDevices() {
        return devices;
    }
}

