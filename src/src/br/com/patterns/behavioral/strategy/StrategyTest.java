package src.br.com.patterns.behavioral.strategy;

import src.br.com.patterns.behavioral.strategy.example.AggressiveBehavior;
import src.br.com.patterns.behavioral.strategy.example.Behavior;
import src.br.com.patterns.behavioral.strategy.example.DefensiveBehavior;
import src.br.com.patterns.behavioral.strategy.example.NormalBehavior;
import src.br.com.patterns.behavioral.strategy.example.Robot;

/**
 * Teste para o padrão Strategy.
 * <p>
 * Demonstra a troca dinâmica de comportamentos (estratégias) em tempo de execução,
 * permitindo que um objeto altere seu comportamento sem modificar sua estrutura.
 * </p>
 * <p>
 * Exemplo de uso real:
 *     <ul>
 *         <li>Algoritmos de ordenação (bubble sort, quick sort, etc.)</li>
 *         <li>Regras de cálculo de frete ou desconto</li>
 *         <li>Processamento de pagamento com múltiplas formas (cartão, boleto, pix)</li>
 *         <li>Cálculo de imposto (ICMS, IPI, ISS, IRPF, etc.)</li>
 *     </ul>
 * </p>
 */

public class StrategyTest {

    public static void main(String[] args) {

        Behavior normalBehavior = new NormalBehavior();
        Behavior defensiveBehavior = new DefensiveBehavior();
        Behavior aggressiveBehavior = new AggressiveBehavior();

        Robot robot = new Robot();

        robot.move();

        robot.setBehavior(normalBehavior);
        robot.move();

        robot.setBehavior(defensiveBehavior);
        robot.move();
        robot.move();

        robot.setBehavior(aggressiveBehavior);
        robot.move();

    }
}
