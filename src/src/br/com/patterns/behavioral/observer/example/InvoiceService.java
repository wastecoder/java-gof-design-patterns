package src.br.com.patterns.behavioral.observer.example;

public class InvoiceService implements Observer {

    @Override
    public void update(Order order) {
        if (order.getStatus() == OrderStatus.DELIVERED) {
            System.out.println("[Invoice] Generating invoice for delivered order.");
        }
    }
}
