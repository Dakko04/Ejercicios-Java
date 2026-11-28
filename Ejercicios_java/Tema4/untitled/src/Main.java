public class Main {

    public static short convertirVelocidad(double velocidadHorizontal) {
        return (short) velocidadHorizontal;
    }

    public static void main(String[] args) {
        double velocidad = 40000.0;

        short valorEnviado = convertirVelocidad(velocidad);

        System.out.println("Valor enviado al sistema de guiado: " + valorEnviado);
    }
}
