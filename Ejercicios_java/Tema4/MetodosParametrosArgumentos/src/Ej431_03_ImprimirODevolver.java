public class Ej431_03_ImprimirODevolver {
    public static void mostrarDoble(int n){
        int doble = n * 2;
        System.out.println("El doble de "+n+" es "+doble);
    }

    public static int doble(int n){
        int doble = n * 2;
        return doble;
    }

    public static void main(String[] args){
        mostrarDoble(5);
        int sumaDoble = doble(5) + doble(3);
        System.out.println("doble(5) + doble(3) = " +sumaDoble);
        int dosDoble = doble(doble(4));
        System.out.println("doble(doble(4)) = " +dosDoble);
        if (doble(7)>10){
            System.out.println("El doble de 7 es mayor que 10");
        }

        //int x = mostrarDoble(5); --> Error --> java: incompatible types: void cannot be converted to int
    }
}
