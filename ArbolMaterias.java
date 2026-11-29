import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/**
 * Arbol binario de busqueda artesanal. Orden: cuatrimestre y, en caso de empate, clave.
 */
public class ArbolMaterias {
    private NodoArbol raiz;
    private int tamano;

    private int comparar(Materia a, Materia b) {
        int c = Integer.compare(a.getCuatrimestre(), b.getCuatrimestre());
        return c != 0 ? c : a.getClave().compareTo(b.getClave());
    }

    /** Inserta una materia. Devuelve false si ya existe (mismo cuatrimestre y clave). */
    public boolean insertar(Materia m) {
        if (m == null) return false;
        int antes = tamano;
        raiz = insertar(raiz, m);
        return tamano > antes;
    }

    private NodoArbol insertar(NodoArbol n, Materia m) {
        if (n == null) { tamano++; return new NodoArbol(m); }
        int c = comparar(m, n.dato);
        if (c < 0) n.izquierdo = insertar(n.izquierdo, m);
        else if (c > 0) n.derecho = insertar(n.derecho, m);
        return n;
    }

    /** Construye el árbol balanceado: ordena la lista y toma siempre el elemento central como raíz. */
    public void construirBalanceado(List<Materia> materias) {
        List<Materia> ordenadas = new ArrayList<>(materias);
        ordenadas.sort(new Comparator<Materia>() {
            public int compare(Materia a, Materia b) { return comparar(a, b); }
        });
        raiz = null;
        tamano = 0;
        balancear(ordenadas, 0, ordenadas.size() - 1);
    }

    private void balancear(List<Materia> lista, int ini, int fin) {
        if (ini > fin) return;
        int medio = (ini + fin) / 2;
        insertar(lista.get(medio));
        balancear(lista, ini, medio - 1);
        balancear(lista, medio + 1, fin);
    }

    /** Recorrido inorden: materias ordenadas por cuatrimestre y clave. */
    public List<Materia> enOrden() {
        List<Materia> r = new ArrayList<>();
        enOrden(raiz, r);
        return r;
    }

    private void enOrden(NodoArbol n, List<Materia> r) {
        if (n == null) return;
        enOrden(n.izquierdo, r);
        r.add(n.dato);
        enOrden(n.derecho, r);
    }

    /** Búsqueda eficiente O(h) cuando se conoce el cuatrimestre. */
    public Materia buscar(int cuatrimestre, String clave) {
        NodoArbol n = raiz;
        Materia objetivo = new Materia(clave, "", cuatrimestre, new ArrayList<>());
        while (n != null) {
            int c = comparar(objetivo, n.dato);
            if (c == 0) return n.dato;
            n = c < 0 ? n.izquierdo : n.derecho;
        }
        return null;
    }

    /** Busqueda solo por clave (recorre el arbol). */
    public Materia buscarPorClave(String clave) {
        return buscarPorClave(raiz, clave);
    }

    private Materia buscarPorClave(NodoArbol n, String clave) {
        if (n == null) return null;
        if (n.dato.getClave().equalsIgnoreCase(clave)) return n.dato;
        Materia izq = buscarPorClave(n.izquierdo, clave);
        return izq != null ? izq : buscarPorClave(n.derecho, clave);
    }

    /** Materias con cuatrimestre entre min y max, aprovechando la propiedad del BST para podar ramas. */
    public List<Materia> materiasEnRango(int min, int max) {
        List<Materia> r = new ArrayList<>();
        rango(raiz, min, max, r);
        return r;
    }

    private void rango(NodoArbol n, int min, int max, List<Materia> r) {
        if (n == null) return;
        int c = n.dato.getCuatrimestre();
        if (c >= min) rango(n.izquierdo, min, max, r);
        if (c >= min && c <= max) r.add(n.dato);
        if (c <= max) rango(n.derecho, min, max, r);
    }

    public int getTamano() { return tamano; }

    public int altura() { return altura(raiz); }

    private int altura(NodoArbol n) {
        return n == null ? 0 : 1 + Math.max(altura(n.izquierdo), altura(n.derecho));
    }
}
