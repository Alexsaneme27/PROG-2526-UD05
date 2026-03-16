package A01;

import java.util.Scanner;

public class U05_A11 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Frase: ");
        String frase = sc.nextLine();
        frase = frase.toLowerCase();
        
        int[] contador = new int[26];
        
        for (int i = 0; i < frase.length(); i++) {
            char c = frase.charAt(i);
            
            if (c >= 'a' && c <= 'z') {
                contador[c - 'a']++;
            }
        }
        
        System.out.println("Resultado:");
        for (int i = 0; i < contador.length; i++) {
            if (contador[i] > 0) {
                char letra = (char) (i + 'a');
                System.out.println(letra + ": " + contador[i] + (contador[i] == 1 ? " vez" : " veces"));
            }
        }
    }
}