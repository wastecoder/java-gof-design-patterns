package src.br.com.patterns.behavioral.observer.example;

public class LogisticsService implements Observer {

    @Override
    public void update(Order order) {
        System.out.println("[Logistics] Updating delivery status: " + order.getStatus());
    }
}
