public class Ej34_1_PrediceConversiones {
    public static void main(String[] args) {
        int unidades = 7;
        double precioUnidad = 2.75;
        double temperatura = 21.8;

        double unidadesDecimal = unidades;
        double importe = unidades * precioUnidad;
        int temperaturaEntera = (int) temperatura;
        long temperaturaRedondeada = Math.round(temperatura);
        int importeEntero = (int) importe;
        String texto = "Unidades: " + unidades;

        System.out.println("A) " + unidadesDecimal);
        System.out.println("B) " + importe);
        System.out.println("C) " + temperaturaEntera);
        System.out.println("D) " + temperaturaRedondeada);
        System.out.println("E) " + importeEntero);
        System.out.println("F) " + texto);

//        TABLA -->
//        A	7.0	Implicita
//        B	19.95	Implícita
//        C	21	Explicita
//        D	22	Implicita
//        E	19	Explicita
//        F	Unidades: 7	Implicita
    }
}
