// WeatherStation.java
import java.util.*;

public class WeatherStation implements Subject {
    private ArrayList<Observer> observers;
    private float temperature;
    private float humidity;
    private float pressure;

    public WeatherStation() {
        observers = new ArrayList<>();
    }

    @Override
    public void attach(Observer o) {
        // TODO: add observer to the list
    }

    @Override
    public void detach(Observer o) {
        // TODO: remove observer from the list
    }

    @Override
    public void notifyObservers() {
        // TODO: loop through observers and call update()
    }

    public void setMeasurements(float temperature, float humidity, float pressure) {
        // TODO: set the fields and call notifyObservers()
    }
}
