package src.br.com.patterns.creational.singleton.implementations;

public class SingletonHolder {

    private static class InstanceHolder {
        public static final SingletonHolder instance = new SingletonHolder();
    }


    private SingletonHolder() {}

    public static SingletonHolder getInstance() {
        return InstanceHolder.instance;
    }
}
