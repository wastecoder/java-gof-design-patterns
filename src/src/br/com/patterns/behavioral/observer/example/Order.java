package src.br.com.patterns.behavioral.observer.example;

import java.util.ArrayList;
import java.util.List;

public class Order {

    private OrderStatus status;
    private final List<Observer> observers = new ArrayList<>();


    public Order() {
        this.status = OrderStatus.RECEIVED;
    }

    public void setStatus(OrderStatus newStatus) {
        this.status = newStatus;
        notifyObservers();
    }

    public OrderStatus getStatus() {
        return status;
    }

    public void addObserver(Observer observer) {
        observers.add(observer);
    }

    public void removeObserver(Observer observer) {
        observers.remove(observer);
    }

    private void notifyObservers() {
        for (Observer o : observers) {
            o.update(this);
        }
    }
}
