package src.br.com.patterns.behavioral.observer.example;

public class CustomerNotifier implements Observer {

    @Override
    public void update(Order order) {
        System.out.println("[Customer] Order updated to: " + order.getStatus());
    }
}
