import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("Introduce dos numeros");

        int num1 = Integer.parseInt(sc.nextLine());
        int num2 = Integer.parseInt(sc.nextLine());

        System.out.println("Ahora elije la opcion que quieras realizar");

        System.out.println("1. Sumar");
        System.out.println("2. Restar");
        System.out.println("3. Multiplicar");
        System.out.println("4. Dividir");

        int opcion = Integer.parseInt(sc.nextLine());

        switch (opcion){
            case 1:
                int resultadoSuma = num1+num2;
                System.out.println(resultadoSuma);
                break;
            case 2:
                int resultadoResta = num1-num2;
                System.out.println(resultadoResta);
                break;
            case 3:
                int resultadoMultiplicar = num1*num2;
                System.out.println(resultadoMultiplicar);
                break;
            case 4:
                try {
                    int resultadoDividir = num1/num2;
                    System.out.println(resultadoDividir);
                    break;
                }catch (ArithmeticException e){
                    System.out.println("Error: ");
                }
            default:
                System.out.println("Numero invalido");
                break;
        }
    }
}
