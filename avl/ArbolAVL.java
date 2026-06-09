package avl;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class ArbolAVL<T extends Comparable<T>> {

    private NodoAVL<T> raiz;
    private int totalRotaciones;

    public ArbolAVL() {
        this.raiz = null;
        this.totalRotaciones = 0;
    }


    private int altura(NodoAVL<T> n) {
        return n == null ? 0 : n.getAltura();
    }

    private void recalcularAltura(NodoAVL<T> n) {
        n.setAltura(1 + Math.max(altura(n.getHijoIzquierdo()),
                altura(n.getHijoDerecho())));
    }

    /** Factor de balance: altura(izq) - altura(der). AVL válido: [-1, 0, 1] */
    public int factorBalance(NodoAVL<T> n) {
        return n == null ? 0 : altura(n.getHijoIzquierdo()) - altura(n.getHijoDerecho());
    }

    /**
     * Rotación Simple Derecha (RSD) — caso LL.
     *
     *      y                x
     *     / \              / \
     *    x   T3   →      T1   y
     *   / \                  / \
     *  T1  T2               T2  T3
     */
    public NodoAVL<T> rotacionDerecha(NodoAVL<T> y) {
        NodoAVL<T> x  = y.getHijoIzquierdo();
        NodoAVL<T> T2 = x.getHijoDerecho();

        x.setHijoDerecho(y);
        y.setHijoIzquierdo(T2);

        recalcularAltura(y);
        recalcularAltura(x);

        totalRotaciones++;
        System.out.printf("  [RSD - LL] nodo desbalanceado: %s  →  nueva raíz: %s%n",
                y.getDato(), x.getDato());
        return x;
    }

    /**
     * Rotación Simple Izquierda (RSI) — caso RR.
     *
     *    x                  y
     *   / \                / \
     *  T1   y     →       x  T3
     *      / \           / \
     *     T2  T3        T1  T2
     */
    public NodoAVL<T> rotacionIzquierda(NodoAVL<T> x) {
        NodoAVL<T> y  = x.getHijoDerecho();
        NodoAVL<T> T2 = y.getHijoIzquierdo();

        y.setHijoIzquierdo(x);
        x.setHijoDerecho(T2);

        recalcularAltura(x);
        recalcularAltura(y);

        totalRotaciones++;
        System.out.printf("  [RSI - RR] nodo desbalanceado: %s  →  nueva raíz: %s%n",
                x.getDato(), y.getDato());
        return y;
    }

    /**
     * Rotación Doble Izquierda-Derecha (RDI) — caso LR.
     * Paso 1: RSI sobre hijo izquierdo.
     * Paso 2: RSD sobre la raíz.
     *
     *      z                z               y
     *     / \              / \            /   \
     *    x   T4   →       y  T4   →     x     z
     *   / \              / \           / \   / \
     *  T1  y            x  T3        T1 T2 T3  T4
     *     / \          / \
     *    T2  T3       T1  T2
     */
    public NodoAVL<T> rotacionIzquierdaDerecha(NodoAVL<T> z) {
        System.out.printf("  [RDI - LR] nodo desbalanceado: %s%n", z.getDato());
        z.setHijoIzquierdo(rotacionIzquierda(z.getHijoIzquierdo()));
        return rotacionDerecha(z);
    }

    /**
     * Rotación Doble Derecha-Izquierda (RDD) — caso RL.
     * Paso 1: RSD sobre hijo derecho.
     * Paso 2: RSI sobre la raíz.
     *
     *    z                z                  y
     *   / \              / \               /   \
     *  T1   x    →      T1   y     →      z     x
     *      / \              / \          / \   / \
     *     y  T4            T2   x       T1 T2 T3 T4
     *    / \                   / \
     *   T2  T3                T3  T4
     */
    public NodoAVL<T> rotacionDerechaIzquierda(NodoAVL<T> z) {
        System.out.printf("  [RDD - RL] nodo desbalanceado: %s%n", z.getDato());
        z.setHijoDerecho(rotacionDerecha(z.getHijoDerecho()));
        return rotacionIzquierda(z);
    }

    /**
     * Recalcula altura y aplica la rotación correcta si el nodo está desbalanceado.
     * Un único método sirve tanto para inserción como para eliminación.
     */
    private NodoAVL<T> balancear(NodoAVL<T> nodo) {
        if (nodo == null) return null;
        recalcularAltura(nodo);
        int fb = factorBalance(nodo);

        // ── Caso LL ────────────────────────────────
        if (fb > 1 && factorBalance(nodo.getHijoIzquierdo()) >= 0)
            return rotacionDerecha(nodo);

        // ── Caso LR ────────────────────────────────
        if (fb > 1 && factorBalance(nodo.getHijoIzquierdo()) < 0)
            return rotacionIzquierdaDerecha(nodo);

        // ── Caso RR ────────────────────────────────
        if (fb < -1 && factorBalance(nodo.getHijoDerecho()) <= 0)
            return rotacionIzquierda(nodo);

        // ── Caso RL ────────────────────────────────
        if (fb < -1 && factorBalance(nodo.getHijoDerecho()) > 0)
            return rotacionDerechaIzquierda(nodo);

        return nodo; // Ya balanceado
    }

    /** Inserta un dato y rebalancea el árbol. */
    public boolean insertar(T dato) {
        if (dato == null) throw new IllegalArgumentException("El dato no puede ser null.");
        int antes = contar(raiz);
        raiz = insertarRec(raiz, dato);
        return contar(raiz) > antes; // true si realmente se insertó
    }

    private NodoAVL<T> insertarRec(NodoAVL<T> nodo, T dato) {
        if (nodo == null) return new NodoAVL<>(dato);

        int cmp = dato.compareTo(nodo.getDato());
        if (cmp < 0)
            nodo.setHijoIzquierdo(insertarRec(nodo.getHijoIzquierdo(), dato));
        else if (cmp > 0)
            nodo.setHijoDerecho(insertarRec(nodo.getHijoDerecho(), dato));
        else
            return nodo; // Duplicado: no se inserta

        return balancear(nodo);
    }

    /** Elimina un dato y rebalancea el árbol. Devuelve true si existía. */
    public boolean eliminar(T dato) {
        if (dato == null) throw new IllegalArgumentException("El dato no puede ser null.");
        if (!buscar(dato)) return false;
        raiz = eliminarRec(raiz, dato);
        return true;
    }

    private NodoAVL<T> eliminarRec(NodoAVL<T> nodo, T dato) {
        if (nodo == null) return null;

        int cmp = dato.compareTo(nodo.getDato());
        if (cmp < 0) {
            nodo.setHijoIzquierdo(eliminarRec(nodo.getHijoIzquierdo(), dato));
        } else if (cmp > 0) {
            nodo.setHijoDerecho(eliminarRec(nodo.getHijoDerecho(), dato));
        } else {
            // Nodo encontrado
            if (nodo.getHijoIzquierdo() == null || nodo.getHijoDerecho() == null) {
                // 0 o 1 hijo
                nodo = (nodo.getHijoIzquierdo() != null)
                        ? nodo.getHijoIzquierdo()
                        : nodo.getHijoDerecho();
            } else {
                // 2 hijos → reemplazar con sucesor in-order (mínimo del subárbol derecho)
                NodoAVL<T> sucesor = minimoNodo(nodo.getHijoDerecho());
                nodo.setDato(sucesor.getDato());
                nodo.setHijoDerecho(eliminarRec(nodo.getHijoDerecho(), sucesor.getDato()));
            }
        }

        return balancear(nodo);
    }

    private NodoAVL<T> minimoNodo(NodoAVL<T> nodo) {
        while (nodo.getHijoIzquierdo() != null)
            nodo = nodo.getHijoIzquierdo();
        return nodo;
    }

    private NodoAVL<T> maximoNodo(NodoAVL<T> nodo) {
        while (nodo.getHijoDerecho() != null)
            nodo = nodo.getHijoDerecho();
        return nodo;
    }

    /** Retorna true si el dato existe en el árbol. O(log n) garantizado. */
    public boolean buscar(T dato) {
        if (dato == null) return false;
        NodoAVL<T> actual = raiz;
        while (actual != null) {
            int cmp = dato.compareTo(actual.getDato());
            if (cmp == 0) return true;
            actual = (cmp < 0) ? actual.getHijoIzquierdo() : actual.getHijoDerecho();
        }
        return false;
    }

    /** Retorna el nodo que contiene el dato, o null si no existe. */
    public NodoAVL<T> buscarNodo(T dato) {
        NodoAVL<T> actual = raiz;
        while (actual != null) {
            int cmp = dato.compareTo(actual.getDato());
            if (cmp == 0) return actual;
            actual = (cmp < 0) ? actual.getHijoIzquierdo() : actual.getHijoDerecho();
        }
        return null;
    }

    /** In-Orden (Izq → Raíz → Der): produce la secuencia ordenada. */
    public List<T> inOrden() {
        List<T> resultado = new ArrayList<>();
        inOrdenRec(raiz, resultado);
        return resultado;
    }
    private void inOrdenRec(NodoAVL<T> n, List<T> lista) {
        if (n == null) return;
        inOrdenRec(n.getHijoIzquierdo(), lista);
        lista.add(n.getDato());
        inOrdenRec(n.getHijoDerecho(), lista);
    }

    /** Pre-Orden (Raíz → Izq → Der). */
    public List<T> preOrden() {
        List<T> resultado = new ArrayList<>();
        preOrdenRec(raiz, resultado);
        return resultado;
    }
    private void preOrdenRec(NodoAVL<T> n, List<T> lista) {
        if (n == null) return;
        lista.add(n.getDato());
        preOrdenRec(n.getHijoIzquierdo(), lista);
        preOrdenRec(n.getHijoDerecho(), lista);
    }

    /** Post-Orden (Izq → Der → Raíz). */
    public List<T> postOrden() {
        List<T> resultado = new ArrayList<>();
        postOrdenRec(raiz, resultado);
        return resultado;
    }
    private void postOrdenRec(NodoAVL<T> n, List<T> lista) {
        if (n == null) return;
        postOrdenRec(n.getHijoIzquierdo(), lista);
        postOrdenRec(n.getHijoDerecho(), lista);
        lista.add(n.getDato());
    }

    /** Por Niveles (BFS — Level-Order). */
    public List<T> porNiveles() {
        List<T> resultado = new ArrayList<>();
        if (raiz == null) return resultado;
        Queue<NodoAVL<T>> cola = new LinkedList<>();
        cola.add(raiz);
        while (!cola.isEmpty()) {
            NodoAVL<T> n = cola.poll();
            resultado.add(n.getDato());
            if (n.getHijoIzquierdo()  != null) cola.add(n.getHijoIzquierdo());
            if (n.getHijoDerecho() != null) cola.add(n.getHijoDerecho());
        }
        return resultado;
    }

    public boolean estaVacio()         { return raiz == null; }
    public int    altura()             { return altura(raiz); }
    public int    totalRotaciones()    { return totalRotaciones; }
    public NodoAVL<T> getRaiz()        { return raiz; }

    public T minimo() {
        if (raiz == null) throw new RuntimeException("Árbol vacío.");
        return minimoNodo(raiz).getDato();
    }

    public T maximo() {
        if (raiz == null) throw new RuntimeException("Árbol vacío.");
        return maximoNodo(raiz).getDato();
    }

    private int contar(NodoAVL<T> n) {
        return n == null ? 0 : 1 + contar(n.getHijoIzquierdo()) + contar(n.getHijoDerecho());
    }
    public int size() { return contar(raiz); }

    /** Verifica internamente que el árbol cumple la propiedad AVL (útil para pruebas). */
    public boolean esValido() { return esAVLValido(raiz); }
    private boolean esAVLValido(NodoAVL<T> n) {
        if (n == null) return true;
        int fb = factorBalance(n);
        if (fb < -1 || fb > 1) return false;
        return esAVLValido(n.getHijoIzquierdo()) && esAVLValido(n.getHijoDerecho());
    }

    /**
     * Imprime el árbol con estructura visual tipo árbol de directorios.
     * Muestra dato, altura y factor de balance de cada nodo.
     */
    public void imprimir() {
        if (raiz == null) { System.out.println("[Árbol vacío]"); return; }
        System.out.println("Árbol AVL (altura=" + altura() + ", nodos=" + size() + "):");
        imprimirRec(raiz, "", true);
    }
    private void imprimirRec(NodoAVL<T> n, String prefijo, boolean esUltimo) {
        if (n == null) return;
        String conector = esUltimo ? "└── " : "├── ";
        System.out.printf("%s%s%s  (h=%d, fb=%+d)%n",
                prefijo, conector, n.getDato(), n.getAltura(), factorBalance(n));
        String nuevoPrefijo = prefijo + (esUltimo ? "    " : "│   ");
        imprimirRec(n.getHijoDerecho(),    nuevoPrefijo, false);
        imprimirRec(n.getHijoIzquierdo(), nuevoPrefijo, true);
    }
}