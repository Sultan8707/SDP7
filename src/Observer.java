// File: Observer.java
/**
 * Observer interface (subscriber).
 * Concrete observers implement this and react to updates from Subject.
 */
public interface Observer {
    /**
     * Update called by Subject whenever state changes.
     * Parameters: temperature (Celsius), humidity (%), pressure (hPa)
     */
    void update(float temperature, float humidity, float pressure);
}
