package listasligadas.com.uthh.edd.unidad2.listas;

/**
 * Lista doblemente ligada de enteros. Las posiciones inician en 0.
 */
public class ListaDoble {
    private NodoD cabeza; //primer nodo de la lista
    private NodoD cola; //último nodo de la lista
    private int tamanio; //cantidad de nodos almacenados

    public ListaDoble()
    {
        this.cabeza = null;
        this.cola = null;
        this.tamanio = 0;
    }

    public boolean estaVacia()
    {
        return cabeza == null;
    }

    public int getTamanio()
    {
        return tamanio;
    }

    public void insertarInicio(int dato)
    {
        NodoD nuevo = new NodoD(dato);
        if(estaVacia())
        {
            cabeza = nuevo;
            cola = nuevo;
        }
        else
        {
            nuevo.setSiguiente(cabeza);
            cabeza.setAnterior(nuevo);
            cabeza = nuevo;
        }
        tamanio++;
    }

    public void insertarFinal(int dato)
    {
        NodoD nuevo = new NodoD(dato);
        if(estaVacia())
        {
            cabeza = nuevo;
            cola = nuevo;
        }
        else
        {
            nuevo.setAnterior(cola);
            cola.setSiguiente(nuevo);
            cola = nuevo;
        }
        tamanio++;
    }

    //regresa el nodo que está en la posición pos (0 a tamanio-1)
    public NodoD obtenerNodo(int pos)
    {
        if(pos < 0 || pos >= tamanio)
        {
            throw new IllegalStateException("Posicion no valida: " + pos + ". Rango valido del 0 al " + (tamanio - 1));
        }
        NodoD aux = cabeza;
        for(int i = 0; i < pos; i++)
        {
            aux = aux.getSiguiente();
        }
        return aux;
    }

    //inserta en la posición pos (0 a tamanio, si pos == tamanio se inserta al final)
    public void insertarEnPosicion(int pos, int dato)
    {
        if(pos < 0 || pos > tamanio)
        {
            throw new IllegalStateException("Posicion no valida: " + pos + ". Rango valido del 0 al " + tamanio);
        }
        if(pos == 0)
        {
            insertarInicio(dato);
            return;
        }
        if(pos == tamanio)
        {
            insertarFinal(dato);
            return;
        }
        //caso general: queda entre el nodo anterior y el que estaba en pos
        NodoD siguiente = obtenerNodo(pos);
        NodoD anterior = siguiente.getAnterior();
        NodoD nuevo = new NodoD(dato, siguiente, anterior);
        anterior.setSiguiente(nuevo);
        siguiente.setAnterior(nuevo);
        tamanio++;
    }

    //quita un nodo de la lista actualizando cabeza, cola, enlaces y tamaño
    private void desconectar(NodoD objetivo)
    {
        if(objetivo.getAnterior() == null)
        {
            cabeza = objetivo.getSiguiente(); //era la cabeza
        }
        else
        {
            objetivo.getAnterior().setSiguiente(objetivo.getSiguiente());
        }
        if(objetivo.getSiguiente() == null)
        {
            cola = objetivo.getAnterior(); //era la cola
        }
        else
        {
            objetivo.getSiguiente().setAnterior(objetivo.getAnterior());
        }
        tamanio--;
    }

    //elimina la primera aparición del valor. Devuelve true si lo eliminó
    public boolean eliminarPorValor(int x)
    {
        NodoD aux = cabeza;
        while(aux != null)
        {
            if(aux.getDato() == x)
            {
                desconectar(aux);
                return true;
            }
            aux = aux.getSiguiente();
        }
        return false;
    }

    //elimina el nodo de la posición pos y devuelve su dato
    public int eliminarEnPosicion(int pos)
    {
        if(pos < 0 || pos >= tamanio)
        {
            throw new IllegalStateException("Posicion no valida: " + pos + ". Rango valido del 0 al " + (tamanio - 1));
        }
        NodoD objetivo = obtenerNodo(pos);
        int res = objetivo.getDato();
        desconectar(objetivo);
        return res;
    }

    //elimina el último nodo. Devuelve false si la lista está vacía
    public boolean eliminarUltimo()
    {
        if(estaVacia())
        {
            return false;
        }
        desconectar(cola);
        return true;
    }

    //inserta manteniendo la lista ordenada de menor a mayor
    public void insertarOrdenado(int dato)
    {
        if(dato < 0)
        {
            throw new IllegalStateException("No se aceptan valores negativos");
        }
        if(estaVacia() || dato <= cabeza.getDato())
        {
            insertarInicio(dato);
            return;
        }
        if(dato >= cola.getDato())
        {
            insertarFinal(dato);
            return;
        }
        //queda en medio: buscamos el primer nodo mayor al dato
        NodoD siguiente = cabeza;
        while(siguiente.getDato() < dato)
        {
            siguiente = siguiente.getSiguiente();
        }
        NodoD anterior = siguiente.getAnterior();
        NodoD nuevo = new NodoD(dato, siguiente, anterior);
        anterior.setSiguiente(nuevo);
        siguiente.setAnterior(nuevo);
        tamanio++;
    }

    @Override
    public String toString()
    {
        String respuesta = "NULL";
        NodoD aux = cabeza;
        while(aux != null)
        {
            respuesta = respuesta + "<->[" + aux.getDato() + "]";
            aux = aux.getSiguiente();
        }
        respuesta = respuesta + "<->NULL";
        return respuesta;
    }
}
