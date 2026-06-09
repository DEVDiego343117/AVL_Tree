package src;

import avl.ArbolAVL;
import java.util.List;

public class Main {

    static void titulo(String s) {
        System.out.println("\n" + "═".repeat(55));
        System.out.println("  " + s);
        System.out.println("═".repeat(55));
    }

    public static void main(String[] args) {

        // ── DEMO 1: Rotación Simple Derecha — caso LL ─────────────
        titulo("DEMO 1 · Rotación Simple Derecha (RSD) — caso LL");
        System.out.println("Insertando: 30 → 20 → 10");
        ArbolAVL<Integer> a1 = new ArbolAVL<>();
        a1.insertar(30); a1.insertar(20); a1.insertar(10);
        a1.imprimir();

        // ── DEMO 2: Rotación Simple Izquierda — caso RR ───────────
        titulo("DEMO 2 · Rotación Simple Izquierda (RSI) — caso RR");
        System.out.println("Insertando: 10 → 20 → 30");
        ArbolAVL<Integer> a2 = new ArbolAVL<>();
        a2.insertar(10); a2.insertar(20); a2.insertar(30);
        a2.imprimir();

        // ── DEMO 3: Rotación Doble Izq-Der — caso LR ─────────────
        titulo("DEMO 3 · Rotación Doble Izquierda-Derecha (RDI) — LR");
        System.out.println("Insertando: 30 → 10 → 20");
        ArbolAVL<Integer> a3 = new ArbolAVL<>();
        a3.insertar(30); a3.insertar(10); a3.insertar(20);
        a3.imprimir();

        // ── DEMO 4: Rotación Doble Der-Izq — caso RL ─────────────
        titulo("DEMO 4 · Rotación Doble Derecha-Izquierda (RDD) — RL");
        System.out.println("Insertando: 10 → 30 → 20");
        ArbolAVL<Integer> a4 = new ArbolAVL<>();
        a4.insertar(10); a4.insertar(30); a4.insertar(20);
        a4.imprimir();

        // ── DEMO 5: Árbol completo ────────────────────────────────
        titulo("DEMO 5 · Inserción múltiple con rebalanceos");
        ArbolAVL<Integer> avl = new ArbolAVL<>();
        int[] datos = {50, 30, 70, 20, 40, 60, 80, 10, 25, 35, 45};
        for (int d : datos) avl.insertar(d);
        System.out.println();
        avl.imprimir();
        System.out.println("\nIn-Orden    : " + avl.inOrden());
        System.out.println("Pre-Orden   : " + avl.preOrden());
        System.out.println("Post-Orden  : " + avl.postOrden());
        System.out.println("Por Niveles : " + avl.porNiveles());
        System.out.println("Mínimo: " + avl.minimo() + "  |  Máximo: " + avl.maximo());
        System.out.println("Nodos: " + avl.size() + "  |  Altura: " + avl.altura());
        System.out.println("¿Árbol AVL válido? " + avl.esValido());
        System.out.println("Rotaciones aplicadas: " + avl.totalRotaciones());

        // ── DEMO 6: Búsqueda ──────────────────────────────────────
        titulo("DEMO 6 · Búsqueda");
        int[] buscar = {40, 55, 10, 99};
        for (int b : buscar) {
            System.out.printf("  buscar(%2d) → %s%n", b, avl.buscar(b) ? "ENCONTRADO ✓" : "NO existe ✗");
        }

        // ── DEMO 7: Eliminación ───────────────────────────────────
        titulo("DEMO 7 · Eliminación con rebalanceo");
        int[] eliminar = {20, 30, 50};
        for (int e : eliminar) {
            boolean ok = avl.eliminar(e);
            System.out.println("  eliminar(" + e + ") → " + (ok ? "OK" : "no encontrado"));
        }
        System.out.println();
        avl.imprimir();
        System.out.println("\nIn-Orden tras eliminaciones: " + avl.inOrden());
        System.out.println("¿Árbol AVL válido? " + avl.esValido());

        // ── DEMO 8: Árbol de Strings ──────────────────────────────
        titulo("DEMO 8 · Árbol AVL con String");
        ArbolAVL<String> avlStr = new ArbolAVL<>();
        for (String p : new String[]{"mango","banana","uva","cereza","apple","kiwi","pera"})
            avlStr.insertar(p);
        System.out.println();
        avlStr.imprimir();
        System.out.println("\nIn-Orden: " + avlStr.inOrden());

        // ── DEMO 9: Duplicados y null ─────────────────────────────
        titulo("DEMO 9 · Manejo de duplicados");
        ArbolAVL<Integer> a9 = new ArbolAVL<>();
        System.out.println("insertar(15): " + a9.insertar(15));
        System.out.println("insertar(15): " + a9.insertar(15) + "  ← duplicado ignorado");
        System.out.println("insertar(10): " + a9.insertar(10));
        a9.imprimir();

        System.out.println("\n" + "═".repeat(55));
        System.out.println("  FIN DE LA DEMOSTRACIÓN");
        System.out.println("═".repeat(55));
    }
}