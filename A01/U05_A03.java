package A01;

import java.util.Scanner;

public class U05_A03 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String frase, alreves;
        
        System.out.println("Escribe una frase: ");
        frase = sc.nextLine();
        alreves = vuelta(frase);
        System.out.println(alreves);
    }   
    static String vuelta(String frase){
        String frase2 = "";
        for (int i = 0; i < frase.length(); i++){
            frase2 = frase.charAt(i) + frase2;
        }
        return frase2;
    }
}