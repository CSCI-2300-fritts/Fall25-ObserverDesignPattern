// Main.java
public class Driver {
    public static void main(String[] args) {
        WeatherStation station = new WeatherStation();

        Observer phone = new PhoneDisplay();
        Observer tv = new TVDisplay();

        station.attach(phone);
        station.attach(tv);

        // TODO create and attach a WebDisplay

        System.out.println("---- First update ----");
        station.setMeasurements(72.4f, 65f, 30.2f);

        System.out.println("---- Second update ----");
        station.setMeasurements(75.0f, 70f, 29.8f);
    }
}
