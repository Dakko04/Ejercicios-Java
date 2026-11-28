import java.util.InputMismatchException;
import java.util.Scanner;

public class Ej442_02_EntradaCine {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        try {
            System.out.println("Dime tu edad");
            int edad = sc.nextInt();
            double precio = 0;

            if (edad < 12){
                precio = 4.5;
                System.out.println("Eres menor de 12 años, por lo que el precio de la entrada sera de: "+precio+" €");
            } else if (edad >= 65) {
                precio = 5.0;
                System.out.println("Tienes 65 o más años, por lo que el precio de la entrada sera de: "+precio+" €");
            }else {
                precio = 8.0;
                System.out.println("El precio de la entrada sera de: "+precio+" €");
            }
        }catch(InputMismatchException e){
            System.out.println("La edad tiene que ser un número entero, sin decimales ni letras.");
            System.out.println("Error: "+e.getMessage());
        }
        System.out.println("¡Disfruta de la película!");
    }
}
