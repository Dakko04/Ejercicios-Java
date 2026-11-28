import java.util.Scanner;

public class Pic {
    public static void main (String[] args){

        Scanner sc = new Scanner(System.in);

        System.out.println("Escribe un número entero");
        int num = Integer.parseInt(sc.nextLine());

        if (num == 0){
            System.out.println(num + " es cero");
        } else if(num % 2 == 0){
            System.out.println(num + " es un número par");
        } else if (num % 2 == 1) {
            System.out.println(num + " es un número impar");
        }

        if (num > 0) {
            System.out.println("Ademas "+ num +" es positivo");
        } else if (num < 0) {
            System.out.println("Ademas "+ num + " es negativo");
        }
    }
}
