package A01;

import java.util.Scanner;

public class U05_A04_V2 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String contraseña, palabra;
        
        System.out.println("Introduce la contraseña: ");
        contraseña = sc.nextLine();
        
        System.out.println("la contraseña tiene: " + contraseña.length() + " caracteres");
        
        System.out.println("Introduce la palabra: ");
        palabra = sc.nextLine();  
        
        while (!contraseña.equals(palabra)){
            String pista = "";
            for (int i = 0; i < contraseña.length(); i++){
              
                if(contraseña.charAt(i) == palabra.charAt(i)){
                    pista += contraseña.charAt(i);
                }else {
                    pista += "*";
                }
            }
            System.out.println("pista: " + pista);
            System.out.println("Introduce la palabra: ");
            palabra = sc.nextLine();
        }
        System.out.println("Acertaste");
    }
}