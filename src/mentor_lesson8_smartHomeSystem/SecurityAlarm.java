package mentor_lesson8_smartHomeSystem;
public class SecurityAlarm implements Device {
    private boolean isOn = false;
    private String name;

    public SecurityAlarm(String name) {
        this.name = name;
    }

    @Override
    public void turnOn() {
        isOn = true;
        Logger.info(name + " turned on. Alarm is ARMED.");
    }

    @Override
    public void turnOff() {
        isOn = false;
        Logger.info(name + " turned off. Alarm is DISARMED.");
    }

    @Override
    public boolean isOn() {
        return isOn;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public String getStatus() {
        return name + ": " + (isOn ? "ARMED" : "DISARMED");
    }
}
