// File: WeatherStationSimulator.java
/**
 * Demo / main class. Shows usage of the Observer pattern implementation.
 * Creates WeatherData (Subject), registers observers, simulates measurements.
 */
public class WeatherStationSimulator {
    public static void main(String[] args) throws InterruptedException {
        WeatherData weatherData = new WeatherData();

        // Create displays and register them (constructor registers automatically)
        CurrentConditionsDisplay currentDisplay = new CurrentConditionsDisplay(weatherData);
        StatisticsDisplay statisticsDisplay = new StatisticsDisplay(weatherData);
        ForecastDisplay forecastDisplay = new ForecastDisplay(weatherData);

        // Simulate new weather measurements arriving
        weatherData.setMeasurements(25.0f, 65.0f, 1012.0f);
        Thread.sleep(300); // small pause to separate outputs
        weatherData.setMeasurements(26.5f, 70.0f, 1009.5f);
        Thread.sleep(300);
        weatherData.setMeasurements(23.2f, 90.0f, 1015.0f);

        // Demonstrate dynamic removal at runtime
        System.out.println("\n-- Unregistering ForecastDisplay --\n");
        forecastDisplay.unregister();

        weatherData.setMeasurements(22.5f, 85.0f, 1008.0f);
    }
}
