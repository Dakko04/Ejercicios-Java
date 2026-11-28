import java.util.InputMismatchException;
import java.util.Scanner;

public class Ej442_03_NotaValida {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        boolean flag = true;

        while (flag){
            try {
                System.out.println("Dame una nota de examen de manera correcta");
                Double nota = Double.parseDouble(sc.nextLine());

                if (nota >= 0 && nota<= 10){
                    if (nota<5){
                        System.out.println("Insuficiente");
                        flag = false;
                    } else if (nota>=5 && nota < 6) {
                        System.out.println("Suficiente");
                        flag = false;
                    } else if (nota>=6 && nota < 7) {
                        System.out.println("Bien");
                        flag = false;
                    } else if (nota>=7 && nota < 9) {
                        System.out.println("Notable");
                        flag = false;
                    } else if (nota>=9) {
                        System.out.println("Sobresaliente");
                        flag = false;
                    }
                }else {
                    System.out.println("La nota tiene que estar entre 0 y 10.");
                }

            }catch (NumberFormatException e){
                System.out.println("Eso no es un número. Recuerda usar el punto: 7.5");
            }
        }
    }
}
