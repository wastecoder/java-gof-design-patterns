package src.br.com.patterns.creational.singleton.implementations;

public class SingletonLazy {

    private static SingletonLazy instance;


    private SingletonLazy() {}

    public static SingletonLazy getInstance() {
        if (instance == null) {
            instance = new SingletonLazy();
        }
        return instance;
    }
}
