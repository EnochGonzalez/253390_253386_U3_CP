import java.util.ArrayList;
import java.util.List;

/** Clase del proceso: determina el avance del estudiante en la seriacion usando el arbol binario. */
public class AvanceSeriacion {
    private final ArbolMaterias arbol = new ArbolMaterias();
    private int cuatrimestreActual = 0; // 0 = aun no definido

    public AvanceSeriacion(List<Materia> plan) {
        arbol.construirBalanceado(plan);
    }

    public boolean establecerCuatrimestre(int c) {
        if (c < 1 || c > CatalogoPlan.TOTAL_CUATRIMESTRES) return false;
        cuatrimestreActual = c;
        return true;
    }

    public boolean tieneCuatrimestre() { return cuatrimestreActual > 0; }
    public int getCuatrimestreActual() { return cuatrimestreActual; }

    public List<Materia> consultarCursadas() {
        return arbol.materiasEnRango(1, cuatrimestreActual - 1);
    }

    public List<Materia> consultarEnCurso() {
        return arbol.materiasEnRango(cuatrimestreActual, cuatrimestreActual);
    }

    public List<Materia> consultarPendientes() {
        return arbol.materiasEnRango(cuatrimestreActual + 1, CatalogoPlan.TOTAL_CUATRIMESTRES);
    }

    public Materia buscarMateria(String clave) {
        return arbol.buscarPorClave(clave);
    }

    /** Prerrequisitos de la materia que aun no se han cursado (cuatrimestre >= actual). */
    public List<Materia> prerrequisitosFaltantes(Materia materia) {
        List<Materia> faltantes = new ArrayList<>();
        for (String clave : materia.getPrerrequisitos()) {
            Materia p = arbol.buscarPorClave(clave);
            if (p != null && p.getCuatrimestre() >= cuatrimestreActual) faltantes.add(p);
        }
        return faltantes;
    }

    public String estadoDe(Materia m) {
        if (m.getCuatrimestre() < cuatrimestreActual) return "CURSADA";
        if (m.getCuatrimestre() == cuatrimestreActual) return "EN CURSO";
        return "PENDIENTE";
    }

    public List<Materia> planCompleto() { return arbol.enOrden(); }
    public int totalMaterias() { return arbol.getTamano(); }
    public int alturaArbol() { return arbol.altura(); }
}
