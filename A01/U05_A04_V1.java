package A01;

import java.util.Scanner;

public class U05_A04_V1 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String contraseña, palabra;
        
        System.out.println("Introduce la contraseña: ");
        contraseña = sc.nextLine();
        
        do{
            System.out.println("Introduce la palabra: ");
            palabra = sc.nextLine();
            
            int comparar = contraseña.compareTo(palabra);
            
            if(comparar == 0){
               System.out.println("Acertaste"); 
            }else if(comparar < 0){
               System.out.println("la Contraseña es menor"); 
            }else {
               System.out.println("la Contraseña es mayor"); 
            }
        }while (!contraseña.equals(palabra));
    }
}