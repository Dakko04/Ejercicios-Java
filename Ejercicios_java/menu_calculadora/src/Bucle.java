import java.util.Scanner;

public class Bucle {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        int num = 0;
        int s = 0;
        int par = 0;

        do {
            try {
                System.out.println("Introduce un número");
                num = Integer.parseInt(sc.nextLine());
            }catch (NumberFormatException e){
                System.out.println("Error: debes introducir un número entero");
            }

            if (num <= 0){
                System.out.println("El numero debe ser mayor que 0");
                continue;
            }

            for (int i = 1; i <= num; i++){
                System.out.print(i + " ");
                s = s+i;

                if (i % 2 == 0){
                    par = par +1;
                }
            }
            System.out.println(" ");
            System.out.println("Suma: "+ s);
            System.out.println("Pares: "+par);
        }while (num <= 0);
    }
}
