package A01;

import java.util.Scanner;

public class U05_A02 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String frase;
        
        int espacios = 0;
        
        char c;
        
        System.out.println("Escribe una frase: ");
        frase = sc.nextLine();
        
        for (int i = 0; i < frase.length(); i++){
            c = frase.charAt(i);
            if (Character.isSpaceChar(c)){
                espacios++;
            }
        }
        System.out.println("El numero de espaciós en blanco es: " + espacios);
    }   
}