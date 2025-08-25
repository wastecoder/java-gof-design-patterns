package src.br.com.patterns.behavioral.strategy.example;

/**
 * Representa um robô que pode alterar seu comportamento de movimentação em tempo de execução.
 * <p>
 * Ao tentar se mover sem definir um comportamento/estratégia, será lançada uma {@code NullPointerException}.
 * Para evitar esse problema, há duas abordagens comuns:
 * </p>
 * <ol>
 *     <li>
 *         Definir um comportamento padrão (como {@code NoBehavior}) e inicializá-lo diretamente no atributo.
 *         Exemplo: {@code private Behavior behavior = new NoBehavior();}.
 *     </li>
 *     <li>
 *         Verificar se o comportamento é {@code null} antes de usá-lo, lançando uma {@code IllegalStateException}
 *         caso não tenha sido definido.
 *     </li>
 * </ol>
 * <p>
 * Nesta implementação, é utilizada a primeira abordagem, garantindo que o robô sempre tenha um comportamento definido.
 * </p>
 */

public class Robot {

    private Behavior behavior = new NoBehavior();


    public void setBehavior(Behavior behavior) {
        System.out.println("\nBehavior changed to: " + behavior.getClass().getSimpleName());
        this.behavior = behavior;
    }

    public void move() {
        behavior.move();
    }
}
