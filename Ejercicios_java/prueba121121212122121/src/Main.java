import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        //tema 4

        Scanner sc = new Scanner(System.in);

        System.out.println("Intorduce del 1 al 7 en que dia estas");
        int dia = Integer.parseInt(sc.nextLine()) ;

        String nombreDia;

        if (dia == 1){
            nombreDia = "Lunes";
        } else if (dia == 2) {
            nombreDia = "Martes";
        } else if (dia == 3) {
            nombreDia = "Miercoles";
        } else if (dia == 4) {
            nombreDia = "Jueves";
        } else if (dia == 5) {
            nombreDia = "Viernes";
        } else if (dia == 6) {
            nombreDia = "Sabado";
        } else if (dia == 7) {
            nombreDia = "Domingo";
        } else {
            nombreDia = "Dia no valido";
        }

        System.out.println("Hoy es: " + nombreDia);
    }
}