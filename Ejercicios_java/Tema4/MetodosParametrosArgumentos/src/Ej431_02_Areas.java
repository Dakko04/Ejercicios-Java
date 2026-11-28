import java.util.Scanner;

public class Ej431_02_Areas {
    public static double areaRectangulo(double base, double altura){
        double resultado = base * altura;
        return resultado;
    }

    public static double areaCirculo(double radio){
        double resultado = Math.PI * (radio*radio);
        return resultado;
    }

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("¿Cual es el ancho del cesped?");
        double ancho = Double.parseDouble(sc.nextLine());
        System.out.println("¿Cual es el alto del cesped?");
        double alto = Double.parseDouble(sc.nextLine());
        System.out.println("¿Y el radio de la fuente?");
        double radio = Double.parseDouble(sc.nextLine());

        System.out.println("El ancho del cesped es: "+ancho+" (m)");
        System.out.println("El alto del cesped es: "+alto+" (m)");
        System.out.println("El radio de la fuente es: "+radio+" (m)");

        System.out.println("El area del cesped sera: "+areaRectangulo(ancho, alto)+" m2");
        System.out.println("El area de la fuente sera de: "+areaCirculo(radio)+" m2");

        if (areaRectangulo(ancho, alto) > areaCirculo(radio)){
            System.out.println("Mientras que el area que hay que cortar sera de: "+(areaRectangulo(ancho, alto)-areaCirculo(radio))+" m2");
        } else {
            System.out.println("Mientras que el area que hay que cortar sera de: "+(areaCirculo(radio)-areaRectangulo(ancho, alto))+" m2");
        }
    }
}
