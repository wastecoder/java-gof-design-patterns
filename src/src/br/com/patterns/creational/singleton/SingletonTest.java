package src.br.com.patterns.creational.singleton;

import src.br.com.patterns.creational.singleton.example.LogManager;
import src.br.com.patterns.creational.singleton.implementations.SingletonEager;
import src.br.com.patterns.creational.singleton.implementations.SingletonHolder;
import src.br.com.patterns.creational.singleton.implementations.SingletonLazy;

/**
 * Teste para o padrão Singleton.
 * <p>
 * Verifica se as instâncias retornadas são sempre as mesmas,
 * comparando o endereço de memória.
 * </p>
 * <p>
 * Exemplo de uso real:
 *     <ul>
 *         <li>Logger</li>
 *         <li>Gerenciador de conexão com banco de dados</li>
 *         <li>Gerenciador de configuração</li>
 *     </ul>
 * </p>
 */

public class SingletonTest {

    public static void main(String[] args) {

        SingletonLazy lazy1 = SingletonLazy.getInstance();
        System.out.println("Memory address (lazy1): " + lazy1);
        SingletonLazy lazy2 = SingletonLazy.getInstance();
        System.out.println("Memory address (lazy2): " + lazy2);
        System.out.println("Same memory address? " + (lazy1 == lazy2));

        SingletonEager eager1 = SingletonEager.getInstance();
        System.out.println("\nMemory address (eager1): " + eager1);
        SingletonEager eager2 = SingletonEager.getInstance();
        System.out.println("Memory address (eager2): " + eager2);
        System.out.println("Same memory address? " + (eager1 == eager2));

        SingletonHolder holder1 = SingletonHolder.getInstance();
        System.out.println("\nMemory address (holder1): " + holder1);
        SingletonHolder holder2 = SingletonHolder.getInstance();
        System.out.println("Memory address (holder2): " + holder2);
        System.out.println("Same memory address? " + (holder1 == holder2));

        LogManager logger = LogManager.getInstance();
        logger.info("App started");
        logger.warn("Low memory warning");
        logger.error("Connection failed");
        logger.debug("User ID: 123");

    }
}
