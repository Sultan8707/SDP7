// File: StatisticsDisplay.java
/**
 * Concrete Observer that calculates simple statistics (min, max, average) for temperature.
 * Demonstrates more stateful observer behavior.
 */
public class StatisticsDisplay implements Observer, DisplayElement {
    private float maxTemp = Float.MIN_VALUE;
    private float minTemp = Float.MAX_VALUE;
    private float tempSum = 0f;
    private int numReadings = 0;
    private final Subject weatherData;

    public StatisticsDisplay(Subject weatherData) {
        this.weatherData = weatherData;
        weatherData.registerObserver(this);
    }

    @Override
    public void update(float temperature, float humidity, float pressure) {
        numReadings++;
        tempSum += temperature;
        if (temperature > maxTemp) maxTemp = temperature;
        if (temperature < minTemp) minTemp = temperature;
        display();
    }

    @Override
    public void display() {
        float avg = (numReadings == 0) ? 0 : (tempSum / numReadings);
        System.out.printf("Stats -> Avg: %.1f°C, Min: %.1f°C, Max: %.1f°C (based on %d readings)%n",
                avg, minTemp, maxTemp, numReadings);
    }

    public void unregister() {
        weatherData.removeObserver(this);
    }
}
