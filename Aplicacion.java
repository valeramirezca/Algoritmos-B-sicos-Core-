import clases.Algoritmos;

public class Aplicacion {
    public static void main(String[] args) {
        System.out.println(Algoritmos.esPar(4));

        System.out.println(Algoritmos.esPar(7));

        System.out.println(Algoritmos.esPrimo(3));
        System.out.println(Algoritmos.esPrimo(7));
        System.out.println(Algoritmos.esPrimo(8));
        System.out.println(Algoritmos.esPrimo(29));
        
        System.out.println(Algoritmos.StringInReversa("Valentina"));

        System.out.println(Algoritmos.esPalindromo("Ana"));
        System.out.println(Algoritmos.esPalindromo("Valentina"));

        Algoritmos.secuenciaFizzBuzz(15);
    }
}

    

