// File: Subject.java
/**
 * Subject interface (publisher).
 * Declares methods to register, remove and notify observers.
 */
public interface Subject {
    void registerObserver(Observer o);
    void removeObserver(Observer o);
    void notifyObservers();
}
