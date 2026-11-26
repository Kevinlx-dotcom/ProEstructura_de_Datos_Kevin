package listasligadas.com.uthh.edd.unidad2.listas;

/**
 * Nodo de una lista doblemente ligada
 */
public class NodoD {
    int dato; //valor almacenado en el nodo
    NodoD siguiente; //referencia al siguiente nodo (null si es el último)
    NodoD anterior; //referencia al nodo anterior (null si es el primero)

    public NodoD(int dato)
    {
        this.dato = dato;
        this.siguiente = null;
        this.anterior = null;
    }

    public NodoD(int dato, NodoD siguiente, NodoD anterior)
    {
        this.dato = dato;
        this.siguiente = siguiente;
        this.anterior = anterior;
    }

    public void setDato(int dato)
    {
        this.dato = dato;
    }

    public int getDato()
    {
        return dato;
    }

    public void setSiguiente(NodoD sig)
    {
        siguiente = sig;
    }

    public NodoD getSiguiente()
    {
        return siguiente;
    }

    public void setAnterior(NodoD ant)
    {
        anterior = ant;
    }

    public NodoD getAnterior()
    {
        return anterior;
    }
}
