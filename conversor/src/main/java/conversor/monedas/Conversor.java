package conversor.monedas;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Conversor {
    API_Exchange api;
    Map<String, Moneda> monedero;

    public Conversor() {
        api = new API_Exchange();
        monedero = new HashMap<>();
    }
    
    public double obtenerTasa(String codigoOrigen, String codigoDestino) {
        if (monedero.get(codigoOrigen) == null) {
            monedero.put(codigoOrigen, api.conversiones(codigoOrigen));
            return monedero.get(codigoOrigen).valores.get(codigoDestino);
        } else {
            return monedero.get(codigoOrigen).valores.get(codigoDestino);
        }
    }

    public void obtenerConversion (String codigoOrigen, String codigoDestino, double cantidad){
        double tasa = obtenerTasa(codigoOrigen, codigoDestino);
        double valorFinal = tasa * cantidad;
        System.out.println("La cantidad de " + cantidad +" "+ codigoOrigen+ " "+ "equivale a: " + valorFinal + " "+ codigoDestino);
    }
    public static void menu() {
        System.out.println("""
                ¿Qué conversión quieres realizar?
                1) Dólar (USD) => Peso chileno (CLP)
                2) Peso chileno (CLP) => Dólar (USD)
                3) Dólar (USD) => Peso argentino (ARG)
                4) Peso argentino (ARG) => Dólar (USD)
                5) Dólar (USD) => Real brasileño (BRL)
                6) Real brasileño (BRL) => Dólar (USD)
                0) Salir
                """);
    }
    public static void main(String[] args) {
        System.out.println("=== CONVERSOR DE MONEDAS ===");
        Conversor conversor = new Conversor();
        Scanner teclado = new Scanner(System.in);
        int opcion = Integer.MAX_VALUE;
        double cantidad = 0;
        while (opcion != 0) {
            menu();
            opcion = teclado.nextInt();
            System.out.println("¿Cuánto desea convertir?");
            cantidad = teclado.nextDouble();
            if (opcion == 1) {
                conversor.obtenerConversion("USD", "CLP", cantidad);
            }
            if (opcion == 2) {
                conversor.obtenerConversion("CLP", "USD", cantidad);

            }
            if (opcion == 3) {
                conversor.obtenerConversion("USD", "ARG", cantidad);

            }
            if (opcion == 4) {
                conversor.obtenerConversion("ARG", "USD", cantidad);

            }
            if (opcion == 5) {
                conversor.obtenerConversion("USD", "BRL", cantidad);

            }
            if (opcion == 6) {
                conversor.obtenerConversion("BRL", "USD", cantidad);

            }
            
        }
    }
}