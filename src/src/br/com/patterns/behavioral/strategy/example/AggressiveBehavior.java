package src.br.com.patterns.behavioral.strategy.example;

public class AggressiveBehavior implements Behavior {

    @Override
    public void move() {
        System.out.println("Move strategy: aggressive");
    }
}
