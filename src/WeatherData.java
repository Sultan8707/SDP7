// File: WeatherData.java
import java.util.ArrayList;
import java.util.List;

/**
 * Concrete Subject.
 * Holds weather measurements and notifies registered observers when measurements change.
 * Implements loose coupling: only depends on Observer interface.
 */
public class WeatherData implements Subject {
    private final List<Observer> observers; // subscription list
    private float temperature;
    private float humidity;
    private float pressure;

    public WeatherData() {
        observers = new ArrayList<>();
    }

    // Subject methods
    @Override
    public void registerObserver(Observer o) {
        if (o == null) return;
        if (!observers.contains(o)) observers.add(o);
    }

    @Override
    public void removeObserver(Observer o) {
        observers.remove(o);
    }

    @Override
    public void notifyObservers() {
        // iterate over a copy to avoid concurrent modification if observers change while notifying
        List<Observer> observersCopy = new ArrayList<>(observers);
        for (Observer o : observersCopy) {
            o.update(temperature, humidity, pressure);
        }
    }

    // Called by external code (e.g., sensor) to set new measurements
    public void setMeasurements(float temperature, float humidity, float pressure) {
        this.temperature = temperature;
        this.humidity = humidity;
        this.pressure = pressure;
        measurementsChanged(); // notify observers
    }

    // When measurements change, notify observers
    private void measurementsChanged() {
        notifyObservers();
    }

    // Additional getters in case observers want pull-based access (not used in this push-based example)
    public float getTemperature() { return temperature; }
    public float getHumidity() { return humidity; }
    public float getPressure() { return pressure; }
}
