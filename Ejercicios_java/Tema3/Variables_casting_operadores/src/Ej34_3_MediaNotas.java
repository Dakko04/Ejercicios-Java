public class Ej34_3_MediaNotas {
    public static void main(String[] args) {

        int alum1 = 7;
        int alum2 = 8;
        int alum3 = 8;

        int suma = alum1 + alum2 + alum3;

        int mediaEntera = suma/3; //Dara 7
        double mediaMal = suma/3; //Dara 7.0
        double mediaBien = (double) suma/3; //Dara 7.6
        int mediaTruncada = (int) mediaBien; //Dara 7
        long mediaRedondeada = Math.round(mediaBien); //Dara 7.7

        System.out.println(mediaEntera);
        System.out.println(mediaMal); //En este da 7.0 debido a que suma es int, por lo que la operacion sale como int o sea 7 pero luego lo transforma a dooble por lo que lo añade un .0
        System.out.println(mediaBien);//Yo diria que esta es la forma mas justa pues da la nota completa junto a sus decimas
        System.out.println(mediaTruncada);//Saldria prejudicado pues pierde la 6 decimas
        System.out.println(mediaTruncada);
    }
}
