package A01;

import java.util.Scanner;
import java.util.Arrays;

public class U05_A10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Introduce la primera palabra: ");
        String palabra1 = sc.nextLine();
        palabra1 = palabra1.toLowerCase();
        
        System.out.print("Introduce la segunda palabra: ");
        String palabra2 = sc.nextLine();
        palabra2 = palabra2.toLowerCase();
        
        if (sonAnagramas(palabra1, palabra2)) {
            System.out.println(palabra1 + " y " + palabra2 + " son anagramas.");
        } else {
            System.out.println("No son anagramas.");
        }
    }

    static boolean sonAnagramas(String p1, String p2) {
        if (p1.length() != p2.length()) {
            System.out.println("No tienen los mismos caracteres");
            return false;
        }
        char[] tabla1 = p1.toCharArray();
        char[] tabla2 = p2.toCharArray();
        Arrays.sort(tabla1);
        Arrays.sort(tabla2);
        
        return Arrays.equals(tabla1, tabla2);
    }
}