// TVDisplay.java
public class TVDisplay implements Observer {
    private float temperature;
    private float humidity;

    @Override
    public void update(float temperature, float humidity, float pressure) {
        this.temperature = temperature;
        this.humidity = humidity;
        System.out.println("TV Display updated: Temp = " + temperature + ", Humidity = " + humidity);
    }
}
