package mentor_lesson8_smartHomeSystem;



public class TurnOnCommand implements Command {
    private Device device;
    public TurnOnCommand(Device device) {
        this.device = device;
    }
    @Override
    public void execute() {
        device.turnOn();
    }
}



