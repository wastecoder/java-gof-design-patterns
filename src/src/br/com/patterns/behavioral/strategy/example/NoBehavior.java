package src.br.com.patterns.behavioral.strategy.example;

public class NoBehavior implements Behavior {

    @Override
    public void move() {
        System.out.println("Standing still (no behavior defined)");
    }
}
