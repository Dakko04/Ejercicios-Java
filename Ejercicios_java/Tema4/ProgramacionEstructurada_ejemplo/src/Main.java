public class Main {
    public static void main(String[] args){
        int numA1 = 4;
        int numA2 = 6;
        int numB1 = 7;
        int numB2 = 3;
        int numC1 = 9;
        int numC2 = 14;
//Con metodo:
        int respuesta = sumar(numA1, numA2);
        int respuesta2 = sumar(numB1, numB2);
        int respuesta3 = sumar(numC1, numC2);

        System.out.println(respuesta);
        System.out.println(respuesta2);
        System.out.println(respuesta3);

// De forma normal:
//        int sumaA = numA1 + numA2;
//        int sumaB = numB1 + numB2;
//        int sumaC = numC1 + numC2;
//
//        System.out.println(sumaA);
//        System.out.println(sumaB);
//        System.out.println(sumaC);

//Ejecucion del procedimeinto
        String cadena1 = "Hola";
        String cadena2 = "Mundo";

        saludo(cadena1, cadena2);


        int num1 = 5;
        int num2 = 10;
        int num3 = 15;

        int resultado = multiplicar(num1, num2, num3);
        System.out.println(resultado);

        multiproce(num1, num2, num3);

    }
    //metodo
    public static int sumar (int num1, int num2){
        int resultado = num1 + num2;
        return resultado;
    }
    //Procedimiento
    public static void saludo (String a, String b){
        System.out.println(a+" "+b);
    }

    public static int multiplicar (int n1, int n2, int n3){
        int mresultado = n1 * n2 * n3;
        return mresultado;
    }

    public static void multiproce (int n1, int n2, int n3){
        int resul = n1 * n2 * n3;
        System.out.println(resul);
    }
}


