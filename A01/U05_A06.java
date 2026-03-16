package A01;

import java.util.Scanner;

public class U05_A06 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String frase, palabra;
        
        int contar = 0;
        int posición;
        
        System.out.print("Introduzca una frase: ");
        frase = sc.nextLine();
        
        System.out.print("Introduzca una palabra: ");
        palabra = sc.next();
        posición = frase.indexOf(palabra);
        
        while (posición != -1) {
            contar++;
            posición = frase.indexOf(palabra, posición + 1);
        }
        if (contar == 0){
            System.out.println("la palabra: " + palabra + " no se encuentra en la frase");
        } else {
            System.out.println("La palabra: " + palabra + " está " + contar + " veces");
        }
    }
}
