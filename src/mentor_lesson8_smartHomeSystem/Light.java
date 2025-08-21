package mentor_lesson8_smartHomeSystem;
public class Light implements Device {
    private boolean isOn = false;
    private String name;

    public Light(String name) {
        this.name = name;
    }

    @Override
    public void turnOn() {
        isOn = true;
        Logger.info(name + " turned on.");
    }

    @Override
    public void turnOff() {
        isOn = false;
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
        return name + ": " + (isOn ? "ON" : "OFF");
    }
}


