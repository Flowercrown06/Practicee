package mentor_lesson8_smartHomeSystem;

public interface Device {
    void turnOn();
    void turnOff();
    boolean isOn();
    String getName();
    String getStatus();
}
