import java.util.List;

/** Entidad que proporciona la informacion: una materia del plan de estudios. */
public class Materia {
    private final String clave;
    private final String nombre;
    private final int cuatrimestre;
    private final List<String> prerrequisitos;

    public Materia(String clave, String nombre, int cuatrimestre, List<String> prerrequisitos) {
        this.clave = clave;
        this.nombre = nombre;
        this.cuatrimestre = cuatrimestre;
        this.prerrequisitos = prerrequisitos;
    }

    public String getClave() { return clave; }
    public String getNombre() { return nombre; }
    public int getCuatrimestre() { return cuatrimestre; }
    public List<String> getPrerrequisitos() { return prerrequisitos; }

    @Override
    public String toString() {
        String pre = prerrequisitos.isEmpty() ? "Ninguno" : String.join(", ", prerrequisitos);
        return String.format("[%2dº] %-9s %-55s Prerreq: %s", cuatrimestre, clave, nombre, pre);
    }
}
