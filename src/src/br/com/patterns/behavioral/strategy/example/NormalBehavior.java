package src.br.com.patterns.behavioral.strategy.example;

public class NormalBehavior implements Behavior {

    @Override
    public void move() {
        System.out.println("Move strategy: normal");
    }
}
