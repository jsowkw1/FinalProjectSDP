package observer;

public interface Subject {
    void registerObserver(observer.Observer o);
    void removeObserver(observer.Observer o);
    void notifyObservers();
}
