package enumm;

public class Main {
    public static void main(String[] args) {
        for(TrafficLight light : TrafficLight.values()){
            System.out.println(light + " lasts " + light.getDuration() + " seconds.");
        }
    }
}
