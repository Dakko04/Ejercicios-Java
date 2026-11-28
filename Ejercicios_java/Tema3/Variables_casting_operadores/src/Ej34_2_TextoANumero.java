public class Ej34_2_TextoANumero {
    public static void main(String[] args) {
        String edadTexto = "17";
        String precioTexto = "4.50";
        String socioTexto = "true";

        System.out.println("Sin convertir: " + edadTexto + 1); //Esto sucede porque al ser texto no es una suma de numero sino de cadenas de texto por lo que lo concatema y pone el 1 pegado del 17

        int edad = Integer.parseInt(edadTexto);
        double precio = Double.parseDouble(precioTexto);
        boolean socio = Boolean.parseBoolean(socioTexto);

        System.out.println(edad);
        System.out.println(precio);
        System.out.println(socio);

        int edadProximo = edad + 1;
        double precioDos = precio + precio;

        System.out.println("La edad del año que viene es de: "+ edadProximo);
        System.out.println("El precio de dos entradas es de : "+ precioDos);
        System.out.println("¿Es socio? "+ socio);
    }
}
