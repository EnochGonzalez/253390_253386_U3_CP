/** Nodo del arbol binario: guarda una Materia y referencias a sus hijos. */
public class NodoArbol {
    Materia dato;
    NodoArbol izquierdo;
    NodoArbol derecho;

    public NodoArbol(Materia dato) {
        this.dato = dato;
    }
}
