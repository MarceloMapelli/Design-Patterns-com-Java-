package one.digitalinovation.got.singleton;

/**
*
*singleton "Lazy Holder"
*
*/
public class SingletonLazyHolder {

    private static class InstanceHolder {
        public static final SingletonLazyHolder instancia = new SingletonLazyHolder();
    }
    private static SingletonLazyHolder instancia = new SingletonLazyHolder();

    private SingletonLazyHolder() {

        super();
    }

    public static SingletonLazyHolder GetInstancia(){

        return InstanceHolder.instancia;
    }
}
