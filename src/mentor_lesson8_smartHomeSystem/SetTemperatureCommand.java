package mentor_lesson8_smartHomeSystem;

public class SetTemperatureCommand implements Command {
    private AirConditioner ac;
    private int temperature;
    public SetTemperatureCommand(AirConditioner ac, int temperature) {
        this.ac = ac;
        this.temperature = temperature;
    }
    @Override
    public void execute() {
        ac.setTemperature(temperature);
    }
}