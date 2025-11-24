package clases;

public class Algoritmos {
    //esPar
    public static boolean esPar(int numero) {
        return numero % 2 == 0;
    }

    //esPrimo
    public static boolean esPrimo(int numero) {
        if (numero <= 1) return false;
        for (int i = 2; i <= Math.sqrt(numero); i++) {
            if (numero % i == 0) { return false;
            }
        }
        return true;
    }

    //stringEnReversa
    public static String stringEnReversa(String texto) {
        StringBuilder reversa = new StringBuilder(texto);
        return reversa.reverse().toString();
    }

    //esPalindromo
    public static boolean esPalindromo(String texto) {
        String limpio = texto.replaceAll("\\s+", "").toLowerCase();
        return limpio.equals(stringEnReversa(limpio));
    }

    //secuenciaFizzBuzz
    public static void secuenciaFizzBuzz(int limite) {
        for (int i = 1; i <= limite; i++) {
            if (i % 3 == 0 && i % 5 == 0) {
                System.out.print("FizzBuzz ");
            } else if (i % 3 == 0) {
                System.out.print("Fizz ");
            } else if (i % 5 == 0) {
                System.out.print("Buzz ");
            } else {
                System.out.print(i + " ");
            }
        }
        System.out.println();
    }
}


/*public static void main(String[] args) {
        System.out.println("Prueba rápida de Algoritmos:");
        System.out.println("4 es par? " + esPar(4));
        System.out.println("7 es primo? " + esPrimo(7));
        System.out.println("Reversa de 'Hola' => " + stringEnReversa("Hola"));
        System.out.println("'oso' es palíndromo? " + esPalindromo("oso"));
        secuenciaFizzBuzz(15);
    }*/