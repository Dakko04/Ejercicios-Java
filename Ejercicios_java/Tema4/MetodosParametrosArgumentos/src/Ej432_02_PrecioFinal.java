public class Ej432_02_PrecioFinal {
    public static double calcularPrecioFinal(double precio, int unidades, int descuento){
        double precioUnidad = precio*unidades;
        double conDescuento = precioUnidad *(descuento/100);
        return conDescuento;
    }

    public static void mostrarTicket(String producto, int unidades, double total){
        double resultado = total*unidades;
        System.out.println("--- TICKET ---");
        System.out.println("Producto: "+ producto + " x"+unidades);
        System.out.println("Total: "+resultado+"€");
    }

    public static void main(String[] args){
        double precioCamiseta = 15.0;
        int cantidad = 3;
        int rebaja = 20;

        double nose = precioCamiseta * cantidad;
        double superRebaja = rebaja / 100;

        System.out.println(superRebaja);

        mostrarTicket("Camiseta", cantidad, precioCamiseta);

        mostrarTicket("Zapatillas", 1, calcularPrecioFinal(60, 1, 10));
    }
}
