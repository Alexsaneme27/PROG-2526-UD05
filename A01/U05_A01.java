package A01;

import java.util.Scanner;

public class U05_A01 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Introduce una frase: ");
        String frase1 = sc.nextLine();
        System.out.println("Introduce una frase: ");
        String frase2 = sc.nextLine();
        
        int tamfrase1 = frase1.length();
        int tamfrase2 = frase2.length();
        
        if (tamfrase1 == tamfrase2){
            System.out.println("tienen el mismo tamaño ");
        } else if (tamfrase1 < tamfrase2){
            System.out.println("la frase2 es más larga");
        } else {
            System.out.println("la frase1 es más larga");
        }        
    }   
}