import java.lang.classfile.constantpool.StringEntry;
import java.util.Scanner;

public class reto2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int operacion;
        do {
            System.out.println("Escribe un numero");
            double numerousuario = Double.parseDouble(sc.nextLine());
            System.out.println("Escribe otro numero");
            double numerousuario2 = Double.parseDouble(sc.nextLine());
            System.out.println("1-Suma");
            System.out.println("2-Restar");
            System.out.println("3-Multiplicar");
            System.out.println("4-Salir");
            System.out.println("Elige una operacion");
            operacion = Integer.parseInt(sc.nextLine());

            switch (operacion) {
                case 1:
                    System.out.println(sumar(numerousuario, numerousuario2));
                    break;
                case 2:
                    System.out.println(restar(numerousuario, numerousuario2));
                    break;
                case 3:
                    System.out.println(multiplicar(numerousuario, numerousuario2));
                    break;
                case 4:
                    System.out.println("¡Hasta pronto!");
                    break;
                default:
                    System.out.println("Opcion no valida");
                    break;
            }

        } while (operacion != 4);

        sc.close();
    }

    public static double sumar(double a, double b) {
        return a + b;
    }

    public static double restar(double a, double b) {
        return a - b;
    }

    public static double multiplicar(double a, double b) {
        return a * b;
    }
}