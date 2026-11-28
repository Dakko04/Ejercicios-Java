import java.util.Scanner;

public class Ej431_01_TarjetaBienvenida {
    public static void dibujarLinea(){
        System.out.println("==============================");
    }

    public static void saludar(String nombre){
        System.out.println("¡Hola, "+ nombre+"! Bienvenido/a a 1º DAM");
    }

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("¿Como te llamas?");
        String nombre = sc.nextLine();

        dibujarLinea();
        saludar("Ana");
        saludar("Luis");
        saludar(nombre);
        dibujarLinea();
    }
}
