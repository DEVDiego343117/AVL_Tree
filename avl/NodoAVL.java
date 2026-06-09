package avl;

public class NodoAVL<T extends Comparable<T>> {

    private T dato;
    private NodoAVL<T> hijoIzquierdo;
    private NodoAVL<T> hijoDerecho;
    private int altura;

    public NodoAVL(T dato) {
        this.dato = dato;
        this.hijoIzquierdo = null;
        this.hijoDerecho = null;
        this.altura = 1;
    }

    public T getDato()                          { return dato; }
    public void setDato(T dato)                 { this.dato = dato; }
    public NodoAVL<T> getHijoIzquierdo()        { return hijoIzquierdo; }
    public void setHijoIzquierdo(NodoAVL<T> n)  { this.hijoIzquierdo = n; }
    public NodoAVL<T> getHijoDerecho()          { return hijoDerecho; }
    public void setHijoDerecho(NodoAVL<T> n)    { this.hijoDerecho = n; }
    public int getAltura()                      { return altura; }
    public void setAltura(int altura)           { this.altura = altura; }

    @Override
    public String toString() {
        return "Nodo(" + dato + ", h=" + altura + ")";
    }
}