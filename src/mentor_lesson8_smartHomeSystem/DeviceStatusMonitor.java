package mentor_lesson8_smartHomeSystem;

import java.util.List;


public class DeviceStatusMonitor {
    private List<Device> devices;

    public DeviceStatusMonitor(List<Device> devices) {
        this.devices = devices;
    }

    public void checkStatuses() {
        for (Device device : devices) {
            Logger.info("Monitoring: " + device.getStatus());
        }
    }
}

