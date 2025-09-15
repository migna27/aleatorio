package mx.migna.numeros;

import java.util.List;
import java.util.Scanner;

/**
 * Clase principal que ejecuta la aplicación.
 */
public class Aplicacion {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean continuar = true;

        while (continuar) {
            mostrarMenu();
            int opcion = scanner.nextInt();
            scanner.nextLine(); // Consumir nueva línea

            switch (opcion) {
                case 1:
                    ejecutarAnalisis();
                    break;
                case 2:
                    continuar = false;
                    System.out.println("¡Hasta luego!");
                    break;
                default:
                    System.out.println("Opcion no valida. Intente de nuevo.");
            }
            System.out.println(); // Línea en blanco para separar iteraciones
        }
        scanner.close();
    }

    private static void mostrarMenu() {
        System.out.println("---- MENU ----");
        System.out.println("1. Generar y analizar numeros");
        System.out.println("2. Salir");
        System.out.print("Seleccione una opcion: ");
    }

    private static void ejecutarAnalisis() {
        // 1. Definir constantes para la generación de números.
        final int CANTIDAD_NUMEROS = 10;
        final int VALOR_MINIMO = 1;
        final int VALOR_MAXIMO = 100;

        // 2. Generar la lista de números.
        GeneradorNumeros generador = new GeneradorNumeros();
        List<Integer> listaNumeros = generador.generar(CANTIDAD_NUMEROS, VALOR_MINIMO, VALOR_MAXIMO);

        // 3. Mostrar la lista generada.
        System.out.println("\nLista de numeros generados: " + listaNumeros);
        System.out.println("-------------------------------------");

        // 4. Analizar la lista y mostrar los resultados.
        AnalizadorNumeros analizador = new AnalizadorNumeros(listaNumeros);

        System.out.printf("Promedio: %.2f%n", analizador.getPromedio());
        System.out.println("Cantidad de numeros pares: " + analizador.getCantidadPares());
        System.out.println("Cantidad de numeros primos: " + analizador.getCantidadPrimos());
        System.out.println("Numero mayor: " + analizador.getNumeroMayor());
        System.out.println("Numero menor: " + analizador.getNumeroMenor());
    }
}