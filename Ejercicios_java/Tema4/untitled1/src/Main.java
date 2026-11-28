import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        try {
            int num2 = 5;
            int num1 = 0;

            int resultado = num2/num1;
            System.out.println("Fin: "+resultado);

        }catch (ArithmeticException e){
            System.out.println("Error encontrado: "+ e.getMessage());
        }

    }
}
