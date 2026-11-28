import java.util.Scanner;

public class Ej432_01_ConversorTemperaturas {
    public static double celsiusAFahrenheit(double celsius){
        double respeustas = celsius*9/5+32;
        return respeustas;
    }

    public static double fahrenheitACelsius(double fahrenheit){
        double respu = (fahrenheit - 32)*5/9;
        return respu;
    }

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("100 ºC = "+ celsiusAFahrenheit(100)+" ºF");

        System.out.println("Dame un valor para la temepratura");
        double temperaturaUsuario = Double.parseDouble(sc.nextLine());
        System.out.println("Temperatura en ºC: "+ temperaturaUsuario);

        System.out.println(temperaturaUsuario+" ºC = "+celsiusAFahrenheit(temperaturaUsuario)+" ºF");

        System.out.println("Si la temperatura sube 10 grados: "+celsiusAFahrenheit(temperaturaUsuario +10)+ " ºF");

        System.out.println("Ida y vuelta de 25 ºC: "+fahrenheitACelsius(celsiusAFahrenheit(25))+" ºC");

        System.out.println(" ºC | ºF ");
        System.out.println("----+----");
        for (int i=0; i<=40; i+=10){
            System.out.println(" "+ i +" | "+ celsiusAFahrenheit(i));
        }
    }
}
