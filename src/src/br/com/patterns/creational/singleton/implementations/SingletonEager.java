package src.br.com.patterns.creational.singleton.implementations;

public class SingletonEager {

    private static final SingletonEager instance = new SingletonEager();


    private SingletonEager() {}

    public static SingletonEager getInstance() {
        return instance;
    }
}
