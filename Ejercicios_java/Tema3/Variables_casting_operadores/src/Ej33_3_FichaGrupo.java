public class Ej33_3_FichaGrupo {
    enum Turno {MANIANA, TARDE}

    public static void main(String[] args) {
        final int MAX_ALUMNOS = 30;
        final String NOMBRE_GRUPO = "1º DAM";

        int matriculados = 24;
        Turno turno = Turno.MANIANA;
        String delegado = null;

        int plazasLibres = MAX_ALUMNOS - matriculados;
        if (delegado != null) {
            System.out.println("Delegado: " + delegado);
        } else {
            System.out.println("Delegado sin elegir");
        }

        System.out.println("Grupo: " + NOMBRE_GRUPO);
        System.out.println("Turno: " + turno);
        System.out.println("Matriculados: " + matriculados + " de " + MAX_ALUMNOS);
        System.out.println("Plazas libres: " + plazasLibres);
        System.out.println("Delegado: " + delegado);

        delegado = "Marta";

        if (delegado != null) {
            System.out.println("Delegado: " + delegado);
        } else {
            System.out.println("Delegado sin elegir");
        }
    }
}