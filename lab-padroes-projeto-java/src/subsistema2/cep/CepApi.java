package subsistema2.cep;

import one.digitalinovation.got.singleton.SingletonEager;

public class CepApi {
    private static final CepApi instancia = new CepApi();

    private CepApi() {
        super();
    }

    public static CepApi GetInstancia(){

        return instancia;
    }

    public static CepApi getInstancia() {

        return instancia;
    }

    public String recuperarCidade(String cep) {
        // Simulação de recuperação de cidade
        return "Araxá";
    }

    public String recuperarEstado(String cep) {
        // Simulação de recuperação de estado
        return "MG";
    }
}
