public class Ej33_1_FichaVideojuego {
    public static void main(String[] args){
        String titulo = "Aventura en Aranjuez";
        int anio = 2025;
        double precio = 59.99;
        var plataforma = "PC";
        var Jmax = 4;
        boolean disponible = true;

        System.out.println("<--Ficha de videojuego-->");
        System.out.println("Titulo: "+ titulo);
        System.out.println("Año: "+ anio);
        System.out.println("Precio: "+ precio);
        System.out.println("Plataforma: "+ plataforma);
        System.out.println("Jugadores maximos: "+ Jmax);
        System.out.println("¿Esta disponible?: "+ disponible);

        precio = 39.99;
        disponible = false;

        System.out.println("<--Tras la oferta-->");
        System.out.println("Precio: "+ precio);
        System.out.println("¿Esta disponible?: "+ disponible);
    }
}
