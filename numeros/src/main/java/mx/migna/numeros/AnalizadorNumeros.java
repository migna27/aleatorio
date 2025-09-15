
package mx.migna.numeros;

import java.util.Collections;
import java.util.List;

/**
 * Clase que analiza una lista de números para extraer estadísticas.
 */
public class AnalizadorNumeros {

    private final List<Integer> numeros;

    public AnalizadorNumeros(List<Integer> numeros) {
        this.numeros = numeros;
    }

    /**
     * Calcula el promedio de la lista de números.
     */
    public double getPromedio() {
        // Usamos streams para una solución más moderna y concisa.
        return numeros.stream()
                .mapToInt(Integer::intValue)
                .average()
                .orElse(0.0);
    }

    /**
     * Cuenta la cantidad de números pares en la lista.
     */
    public long getCantidadPares() {
        return numeros.stream()
                .filter(n -> n % 2 == 0)
                .count();
    }

    /**
     * Cuenta la cantidad de números primos en la lista.
     */
    public long getCantidadPrimos() {
        return numeros.stream()
                .filter(this::esPrimo)
                .count();
    }

    /**
     * Encuentra el número más grande en la lista.
     */
    public int getNumeroMayor() {
        return Collections.max(numeros);
    }

    /**
     * Encuentra el número más pequeño en la lista.
     */
    public int getNumeroMenor() {
        return Collections.min(numeros);
    }

    /**
     * Método auxiliar para verificar si un número es primo.
     * @param numero El número a verificar.
     * @return true si es primo, false en caso contrario.
     */
    private boolean esPrimo(int numero) {
        if (numero <= 1) {
            return false;
        }
        for (int i = 2; i <= Math.sqrt(numero); i++) {
            if (numero % i == 0) {
                return false;
            }
        }
        return true;
    }
}
