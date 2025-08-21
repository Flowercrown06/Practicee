package mentor_lesson8_smartHomeSystem;

public class AirConditioner implements Device {
    private boolean isOn = false;
    private int temperature = 24;
    private String name;

    public AirConditioner(String name) {
        this.name = name;
    }

    @Override
    public void turnOn() {
        isOn = true;
        Logger.info(name + " turned on. Temperature: " + temperature);
    }

    @Override
    public void turnOff() {
        isOn = false;
    }

    public void setTemperature(int temperature) {
        this.temperature = temperature;
        Logger.info(name + " temperature set to " + temperature);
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
        return name + ": " + (isOn ? "ON, " + temperature + "°C" : "OFF");
    }
}

