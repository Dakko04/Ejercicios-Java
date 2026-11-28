import java.util.Scanner;

public class Ej422_01_EstadoAgua {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Dime la temperatura del agua");

        Double temperatura = Double.parseDouble(sc.nextLine());

        if (temperatura <= 0){
            System.out.println("El agua está congelada (hielo)");
        }

        if (temperatura == 0){
            System.out.println("El agua está liquida");
        }

        if (temperatura >= 0){
            System.out.println("El agua está hirviendo (vapor)");
        }
    }
}
