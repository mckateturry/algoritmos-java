import clases.Algoritmos;

public class Aplicacion {
    public static void main(String[] args) {
        // Probar esPar
        System.out.println("esPar");
        System.out.println("4 es par? " + Algoritmos.esPar(4));
        System.out.println("7 es par? " + Algoritmos.esPar(7));

        // Probar esPrimo
        System.out.println("esPrimo");
        System.out.println("2 es primo? " + Algoritmos.esPrimo(2));
        System.out.println("15 es primo? " + Algoritmos.esPrimo(15));
        System.out.println("17 es primo? " + Algoritmos.esPrimo(17));

        // Probar stringEnReversa
        System.out.println("stringEnReversa");
        System.out.println("Reversa de 'Hola' => " + Algoritmos.stringEnReversa("Hola"));

        // Probar esPalindromo
        System.out.println("esPalindromo");
        System.out.println("'oso' es palíndromo? " + Algoritmos.esPalindromo("oso"));
        System.out.println("'Hola' es palíndromo? " + Algoritmos.esPalindromo("Hola"));
        System.out.println("'Anita lava la tina' es palíndromo? " + Algoritmos.esPalindromo("Anita lava la tina"));

        // Probar secuenciaFizzBuzz
        System.out.println("secuenciaFizzBuzz");
        Algoritmos.secuenciaFizzBuzz(15);
    }
}
