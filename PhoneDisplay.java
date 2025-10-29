// PhoneDisplay.java
public class PhoneDisplay implements Observer {
    private float temperature;

    @Override
    public void update(float temperature, float humidity, float pressure) {
        this.temperature = temperature;
        System.out.println("Phone Display updated: Temperature = " + temperature);
    }
}
