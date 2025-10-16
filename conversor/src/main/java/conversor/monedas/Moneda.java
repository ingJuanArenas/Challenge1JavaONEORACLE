package conversor.monedas;

import java.util.Map;

public class Moneda {
    String codigo;
    Map<String, Double> valores;

    public Moneda(String codigo, Map<String, Double> valores) {
        this.codigo = codigo;
        this.valores = valores;
    }
}
