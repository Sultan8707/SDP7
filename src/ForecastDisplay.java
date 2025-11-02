// File: ForecastDisplay.java
/**
 * Concrete Observer that produces a basic forecast using pressure trend.
 * Keeps last pressure to estimate rising/falling/stable.
 */
public class ForecastDisplay implements Observer, DisplayElement {
    private float lastPressure = 1013.25f; // standard sea-level pressure
    private float currentPressure;
    private final Subject weatherData;

    public ForecastDisplay(Subject weatherData) {
        this.weatherData = weatherData;
        weatherData.registerObserver(this);
    }

    @Override
    public void update(float temperature, float humidity, float pressure) {
        this.currentPressure = pressure;
        display();
        lastPressure = currentPressure;
    }

    @Override
    public void display() {
        String forecast;
        if (currentPressure > lastPressure) {
            forecast = "Improving weather on the way!";
        } else if (currentPressure == lastPressure) {
            forecast = "More of the same.";
        } else {
            forecast = "Watch out for cooler, rainy weather.";
        }
        System.out.printf("Forecast: %s (pressure: %.1f hPa)%n", forecast, currentPressure);
    }

    public void unregister() {
        weatherData.removeObserver(this);
    }
}
