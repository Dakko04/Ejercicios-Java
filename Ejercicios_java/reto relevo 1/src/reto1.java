public class reto1 {

    // ===== main DADO: no se puede modificar =====
    public static void main(String[] args) {
        int totalHoras = 0;
        for (int dia = 1; dia <= 8; dia++) {
            if (horaApertura(dia) == -1) {
                System.out.println(dia + ": " + nombreDia(dia));
            } else {
                int horas = horaCierre(dia) - horaApertura(dia);
                totalHoras += horas;
                System.out.println(nombreDia(dia) + ": de " + horaApertura(dia) + " a "
                        + horaCierre(dia) + " h (" + horas + " horas)");
            }
        }
        System.out.println("Horas abierto en toda la semana: " + totalHoras);
    }
    // ============================================

    public static String nombreDia(int dia) {
        String nombredia;
        switch (dia){
            case 1:
                nombredia = "Lunes";
            break;
            case 2:
                nombredia = "Martes";
                break;
            case 3:
                nombredia = "Miercoles";
                break;
            case 4:
                nombredia = "Jueves";
                break;
            case 5:
                nombredia = "Viernes";
                break;
            case 6:
                nombredia = "Sabado";
                break;
            case 7:
                nombredia = "Domingo";
                break;
            default:
                nombredia = "Dia no valido";
                break;




        }
        return nombredia;
    }

    public static int horaApertura(int hora) {
        int aperturahora = switch (hora) {
            case 1, 2, 3, 4, 5 -> 7;
            case 6 -> 9;
            case 7 -> 10;
            default -> "Día inválido";
        };
        return aperturahora;
    }

    public static int horaCierre(int hora) {
        int cierrehora = switch (hora) {
            case 1, 2, 3, 4, 5 -> 22;
            case 6 -> 14;
            case 7 -> 14;
            default -> "Día inválido";
        };
        return cierrehora;
    }
}