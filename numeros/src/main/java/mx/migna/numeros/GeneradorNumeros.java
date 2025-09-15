
package mx.migna.numeros;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * Clase responsable de generar una lista de números aleatorios.
 */
public class GeneradorNumeros {

    /**
     * Crea una lista de un tamaño específico con números aleatorios dentro de un rango.
     *
     * @param cantidad El número de elementos en la lista.
     * @param min      El valor mínimo posible (inclusivo).
     * @param max      El valor máximo posible (inclusivo).
     * @return Una lista de enteros aleatorios.
     */
    public List<Integer> generar(int cantidad, int min, int max) {
        List<Integer> numeros = new ArrayList<>();
        Random random = new Random();
        for (int i = 0; i < cantidad; i++) {
            // nextInt(bound) genera un número entre 0 (inclusivo) y bound (exclusivo).
            // Por eso sumamos 1 al rango y luego sumamos el mínimo.
            numeros.add(random.nextInt(max - min + 1) + min);
        }
        return numeros;
    }
}
