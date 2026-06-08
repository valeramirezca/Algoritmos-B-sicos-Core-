package clases;
//boolean: true o false
public class Algoritmos {
    //Metodo numero par
    public static boolean esPar(int numero){
        return numero % 2 == 0;
        //si el numero es divisible por 2, entonces es par (true), si no es divisible por 2, entonces es impar (false)
    }
    //Metodo primo
    public static boolean esPrimo(int numero){
        //los numeros menores a 2 (1 o negativos) no son primos
        if (numero < 2) {
            return false;
        }
        //ciclo para revisar si alguna division es exacta.
        for (int i = 2; i < numero; i++) {
            if (numero % i == 0) {
                //numeros que no se puedan dividir entre 1 y el mismo numero, no son primos 
                return false;
            }
        }
        //si el numero no es divisible por ningun numero entre 2 y el mismo numero entonces es primo
        return true;
    }
    //En reversa
    public static String StringInReversa (String texto){
        String textoReversa = "";
        for (int i = texto.length() - 1; i >= 0; i--) {
            textoReversa += texto.charAt(i);
        }
        return textoReversa;
    }
    public static boolean esPalindromo(String texto){
        String textoReversa = StringInReversa(texto);
        return texto.equalsIgnoreCase(textoReversa);  //ignorecase ignora mayusculas y minusculas, si el texto es igual al texto en reversa, entonces es un palindromo (true), si no es igual, entonces no es un palindromo (false)
    }
    public static void secuenciaFizzBuzz(int numero){ //void: no retorna nada, solo imprime en consola
        for (int i = 1; i <= numero; i++) {
            if (i % 3 == 0 && i % 5 == 0) {
                System.out.println("FizzBuzz"); //prinIn se puede ver cada uno de ellos
            } else if (i % 3 == 0) {
                System.out.println("Fizz");
            } else if (i % 5 == 0) {
                System.out.println("Buzz");
            } else {
                System.out.println(i);
            }
        }
    }

}