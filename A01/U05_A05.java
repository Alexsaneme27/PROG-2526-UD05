package A01;

import java.util.Scanner;

public class U05_A05 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String nombre, sinVocales = "";
        char c;
        System.out.print("Escriba un nombre: ");
        nombre = sc.nextLine();
        for (int i = 0; i < nombre.length(); i++) {
            c = nombre.charAt(i);
            if (!vocales(c)) {
                sinVocales = sinVocales + c;
            }
        }
        System.out.println(sinVocales);
    }

    static boolean vocales(char c) {
        boolean result;
        String vocales = "aeiouáéíóúü";
        c = Character.toLowerCase(c);
        if (vocales.indexOf(c) == -1) {
            result = false;
        } else {
            result = true;
        }
        return result;
    }
}