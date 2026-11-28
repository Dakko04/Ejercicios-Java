public class main {
    public static void main(String[] args) {
        int suma = 0;
        int contador = 1;
        int producto = 1;

        while (contador < 6){
            suma = suma + contador;
            contador = contador + 1;
        }
        System.out.println("La suma de todos los números naturales es: " + suma);

        for (int i = 5; i < 11; i++){
            producto = producto * i;
        }
        System.out.println("La multiplicación de los números naturales es: " + producto);
    }
}
