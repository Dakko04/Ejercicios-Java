import java.util.Scanner;

public class Main {
    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);

        try {
            System.out.println("Dime cuantos caramelos hay: ");
            int caramelos = Integer.parseInt(sc.nextLine());
            System.out.println("Dime entre cuantos niños se repartiran los caramelos: ");
            int ninios = Integer.parseInt(sc.nextLine());

            int division = caramelos/ninios;
            int sobran = caramelos%ninios;

            System.out.println("La cantidad de caramelos que se reparten a cada niño es: "+division);
            System.out.println("La cantidad de caramelos que sobran son: "+sobran);
        }catch (NumberFormatException e){
            System.out.println("Error, eso no es un número entero.");
            System.out.println("Error: " + e.getMessage());
        }catch (ArithmeticException  e){
            System.out.println("Error, no se puede dividir entre cero");
            System.out.println("Error: " + e.getMessage());
        }
        System.out.println("Fin del reparto");
    }
}
