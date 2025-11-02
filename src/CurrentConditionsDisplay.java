// File: CurrentConditionsDisplay.java
/**
 * Concrete Observer + DisplayElement.
 * Shows current temperature and humidity. Receives updates via update(...)
 */
public class CurrentConditionsDisplay implements Observer, DisplayElement {
    private float temperature;
    private float humidity;
    private final Subject weatherData; // keep reference to allow unsubscribing if needed

    // Constructor: register with subject (dependency injection via parameter)
    public CurrentConditionsDisplay(Subject weatherData) {
        this.weatherData = weatherData;
        weatherData.registerObserver(this);
    }

    @Override
    public void update(float temperature, float humidity, float pressure) {
        this.temperature = temperature;
        this.humidity = humidity;
        display();
    }

    @Override
    public void display() {
        System.out.printf("Current conditions: %.1f°C and %.1f%% humidity%n", temperature, humidity);
    }

    // convenience method to unsubscribe
    public void unregister() {
        weatherData.removeObserver(this);
    }
}
