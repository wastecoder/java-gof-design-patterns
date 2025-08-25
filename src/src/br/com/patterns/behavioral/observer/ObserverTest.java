package src.br.com.patterns.behavioral.observer;

import src.br.com.patterns.behavioral.observer.example.CustomerNotifier;
import src.br.com.patterns.behavioral.observer.example.InvoiceService;
import src.br.com.patterns.behavioral.observer.example.LogisticsService;
import src.br.com.patterns.behavioral.observer.example.Order;
import src.br.com.patterns.behavioral.observer.example.OrderStatus;

/**
 * Teste para o padrão Observer.
 * <p>
 * Demonstra como múltiplos objetos (observadores) podem ser notificados automaticamente
 * quando o estado de um objeto principal (sujeito) muda, promovendo um baixo acoplamento
 * entre os componentes do sistema.
 * </p>
 * <p>
 * Exemplo de uso real:
 *     <ul>
 *         <li>Sistemas de notificação (e-mail, SMS, push)</li>
 *         <li>Atualização de interfaces gráficas com base em mudanças de dados</li>
 *         <li>Monitoração de sensores em tempo real (temperatura, pressão, etc.)</li>
 *         <li>Plataformas de e-commerce com atualização automática de status de pedidos</li>
 *     </ul>
 * </p>
 */

public class ObserverTest {

    public static void main(String[] args) {

        Order order = new Order();

        order.addObserver(new CustomerNotifier());
        order.addObserver(new LogisticsService());
        order.addObserver(new InvoiceService());

        order.setStatus(OrderStatus.PROCESSING);
        order.setStatus(OrderStatus.SHIPPED);
        order.setStatus(OrderStatus.DELIVERED);

    }
}
