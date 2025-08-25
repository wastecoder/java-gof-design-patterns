package src.br.com.patterns.structural.facade.example;

public class SaveSystem {

    public void loadLastCheckpoint() {
        System.out.println("Loading last saved checkpoint...");
    }

    public void saveGame() {
        System.out.println("Saving game progress...");
    }
}
