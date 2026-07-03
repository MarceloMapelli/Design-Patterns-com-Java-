package one.digitalinovation.got.singleton;

/**
*
*singleton "apressado"
*
*/
public class SingletonEager {

    private static final SingletonEager instancia = new SingletonEager();

    private SingletonEager() {
        super();
    }

    public static SingletonEager GetInstancia(){
        return instancia;
    }
}
