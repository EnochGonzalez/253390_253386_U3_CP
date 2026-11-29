import java.util.List;
import java.util.Scanner;

/** Clase principal: menu de consola. */
public class Principal {
    private static final Scanner in = new Scanner(System.in);

    public static void main(String[] args) {
        AvanceSeriacion avance = new AvanceSeriacion(CatalogoPlan.cargar());
        System.out.println("Plan cargado: " + avance.totalMaterias() + " materias (altura del árbol: " + avance.alturaArbol() + ")");
        int op;
        do {
            op = menu(avance);
            switch (op) {
                case 1: capturarCuatrimestre(avance); break;
                case 2: if (listo(avance)) mostrar("MATERIAS CURSADAS", avance.consultarCursadas()); break;
                case 3: if (listo(avance)) mostrar("MATERIAS EN CURSO", avance.consultarEnCurso()); break;
                case 4: if (listo(avance)) mostrar("MATERIAS PENDIENTES", avance.consultarPendientes()); break;
                case 5: if (listo(avance)) buscar(avance); break;
                case 6: mostrar("PLAN COMPLETO (recorrido inorden)", avance.planCompleto()); break;
                case 0: System.out.println("Hasta luego."); break;
                default: System.out.println("Opción inválida.");
            }
        } while (op != 0);
    }

    private static int menu(AvanceSeriacion a) {
        System.out.println("\n===== AVANCE EN LA SERIACIÓN =====");
        System.out.println("Cuatrimestre actual: " + (a.tieneCuatrimestre() ? a.getCuatrimestreActual() : "sin definir"));
        System.out.println("1. Capturar cuatrimestre actual");
        System.out.println("2. Ver materias cursadas");
        System.out.println("3. Ver materias en curso");
        System.out.println("4. Ver materias pendientes");
        System.out.println("5. Buscar materia por clave");
        System.out.println("6. Ver plan completo");
        System.out.println("0. Salir");
        System.out.print("Opción: ");
        return leerEntero();
    }

    private static int leerEntero() {
        String s = in.nextLine().trim();
        try { return Integer.parseInt(s); } catch (NumberFormatException e) { return -1; }
    }

    private static boolean listo(AvanceSeriacion a) {
        if (!a.tieneCuatrimestre()) System.out.println("Primero captura el cuatrimestre actual (opción 1).");
        return a.tieneCuatrimestre();
    }

    private static void capturarCuatrimestre(AvanceSeriacion a) {
        System.out.print("Cuatrimestre actual (1-" + CatalogoPlan.TOTAL_CUATRIMESTRES + "): ");
        int c = leerEntero();
        if (a.establecerCuatrimestre(c)) System.out.println("Cuatrimestre actual establecido en " + c + ".");
        else System.out.println("Valor inválido: debe ser un número entre 1 y " + CatalogoPlan.TOTAL_CUATRIMESTRES + ".");
    }

    private static void buscar(AvanceSeriacion a) {
        System.out.print("Clave de la materia: ");
        String clave = in.nextLine().trim();
        Materia m = a.buscarMateria(clave);
        if (m == null) { System.out.println("No existe una materia con la clave \"" + clave + "\"."); return; }
        System.out.println(m);
        System.out.println("Estado: " + a.estadoDe(m));
        List<Materia> falta = a.prerrequisitosFaltantes(m);
        if (m.getCuatrimestre() >= a.getCuatrimestreActual() && !falta.isEmpty()) {
            System.out.println("Prerrequisitos aún sin cursar:");
            for (Materia p : falta) System.out.println("  - " + p.getClave() + " " + p.getNombre());
        }
    }

    private static void mostrar(String titulo, List<Materia> l) {
        System.out.println("\n--- " + titulo + " (" + l.size() + ") ---");
        if (l.isEmpty()) System.out.println("(ninguna)");
        for (Materia m : l) System.out.println(m);
    }
}
