public class Ej33_2_CorrigeErrores {
    public static void main(String[] args) {
//        final int MAX_INTENTOS = 3;
//        int intentosUsados; // A esta variable no se le asigna ningún valor
//        var nombre; // la variable nombre no se le asigna ningún valor por lo que var no sabe lo que es
//        int 2 jugadores = 2; //El dos al incio
//        double v = 9.5;  // velocidad en metros por segundo. Aqui hay un mala practica al usar una sola letra para la variable
//
//        System.out.println(intentosUsados);
//        MAX_INTENTOS = 5; // Esta intentando cambiar el valor de una constantes
//        nombre = "Lucía";
//
//        var puntuacion = 100;
//        puntuacion = "ciento cincuenta"; // la varible puntuación es tipo var y es igual a 100 que es un numero y luego lo quiere reasignar como cadena de texto

        final int MAX_INTENTOS = 3;
        int intentosUsados = 0;
        var nombre = "";
        int jugadores = 2;
        double mseg = 9.5; // velocidad en metros por segundo

        System.out.println(intentosUsados);
        nombre = "Lucía";

        var puntuacion = 100;
        puntuacion = 150;

        System.out.println("Nombre: "+ nombre);
        System.out.println("Numero de jugadores: "+ jugadores);
        System.out.println("Intentos maxsimos: "+ intentosUsados);
        System.out.println("Velocidad: "+ mseg);
        System.out.println("Puntuacion: "+ puntuacion);
    }
}
