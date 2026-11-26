/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package listasligadas.com.uthh.edd.unidad2.listas;

/**
 * @author gerardo
 */
public class ListaEnlazada {
    private Nodo cabeza; //primer nodo de la lista
    private int tamanio; //cantidad de nodos almacenados
    
    //creamos el constructor de la lista
    public ListaEnlazada()
    {
        this.cabeza = null;
        this.tamanio = 0;
    }
    
    //Método para verificar que la lista está vacia es un booleano 
    //que simplemente verifica que la lista está vacia si es que cabeza apunta a nulo
    public boolean estaVacia()
    {
        
        return cabeza == null;
    }
    //conocer la cantidad de cuantos nodo tiene nuestra lista
    public int getTamanio()
    {
        return tamanio;
    }
    
    //Insertar al inicio.
    public void insertarInicio(int valor)
    {
        //uso del primer constructor
        //Nodo nuevo = new Nodo(valor);
        //uso del segundo 
        Nodo nuevo = new Nodo(valor,cabeza);
        //nuevo.setSiguiente(cabeza);
        cabeza = nuevo; //el nuevo apunta al antiguou primero 
        tamanio++; //el nuevo pasa a ser la cabeza
    }
    
    //Metodo para insertar elementos al final de la lista aprovechando el
    //utilizamos el constructor inicial cuyo enlace siguiente apunta a nulo
    public void insertarFinal(int valor)
    {
        //creamos el objeto de tipo Nodo
        Nodo nuevo = new Nodo(valor);
        //verificar que la lista no este vacia
        if(estaVacia())
        {
            cabeza = nuevo;
        }
        else
        {
            //nodo auxiliar que se genera una referencia
            Nodo aux = cabeza;
            while(aux.getSiguiente() != null)
            {
                aux = aux.getSiguiente();//avanzar hasta el último nodo
            }
            aux.setSiguiente(nuevo); 
        }
        tamanio++;
    }
    
    
    //eliminar el elemento inicial de la lista 
    public int eliminarInicio()
    {
        //preguntamos si la lista esta vacia
        if(estaVacia())
        {
            throw new IllegalStateException("La lista esta vacia...");
        }
        int res = cabeza.getDato();
        cabeza = cabeza.getSiguiente();
        tamanio--;
        return res; 
    }
    
    //Elimina la primera aparicion del valor. Devuelve true si lo eliminó
    public boolean eliminar(int valor)
    {
        if(estaVacia())
        {
            return false;
        }
        if(cabeza.getDato() == valor)
        {
            cabeza = cabeza.getSiguiente();
            tamanio--;
            return true;
        }
        Nodo aux = cabeza;
        while(aux.getSiguiente() != null)
        {
            if(aux.getSiguiente().getDato() == valor)
            {
                aux.setSiguiente(aux.getSiguiente().getSiguiente());
                tamanio--;
                return true;
            }
            aux = aux.getSiguiente();
        }
        return false;
    }
    
    public boolean buscar(int valor)
    {
        Nodo aux = cabeza;
        while(aux != null)
        {
            if(aux.getDato() == valor)
            {
                return true;
            }
            aux = aux.getSiguiente();
        }
        return false;
    }
    
    //metodo de toString para convertir nuestra lista a una cadena de texto
    @Override
    public String toString()
    {
        String respuesta = "";
        Nodo aux = cabeza;
        while(aux!= null)
        {
           respuesta = respuesta + "["+aux.getDato()+"]->";
           aux = aux.getSiguiente();
        }
       respuesta = respuesta + "NULL";
       return respuesta;
    }
    
    
    public Nodo obtenerNodo(int pos)
    {
        if(pos<=0 || pos>tamanio)
        {
            throw new IllegalStateException("posicion no valida: " + pos + "Rango validp del 1 al " + tamanio);
        }
        
        Nodo aux = cabeza;
        for(int i = 1; i < pos;i++)
        {
            aux = aux.getSiguiente();
        }
        return aux;
    }
    
    public void actualizar(int pos, int dato)
    {
        Nodo referencia = obtenerNodo(pos);
        referencia.setDato(dato);
    }
    
    public void insertarEnPosicion(int pos, int valor)
    {
        if(pos <= 0 || pos > tamanio + 1)
        {
            throw new IllegalStateException("Posicion no valida: " + pos + ". Rango valido del 1 al " + (tamanio + 1));
        }
        if(pos == 1)
        {
            insertarInicio(valor);
            return;
        }
        Nodo anterior = obtenerNodo(pos - 1);
        Nodo nuevo = new Nodo(valor, anterior.getSiguiente());
        anterior.setSiguiente(nuevo);
        tamanio++;
    }
    
    //metodo para eliminar en posicion retuena el dato eliminado
    public int eliminarEnPosicion(int pos)
    {
        //caso 1 que no se pueda
        if(pos<=0 || pos>tamanio)
        {
            throw new IllegalStateException("posicion no valida: " + pos + "Rango validp del 1 al " + tamanio);
        }
        //caso 2 eliminamos al inicio
        if(pos==1)
        {
           return eliminarInicio();
            
        }
        //caso 3 eliminar del resto de la lista
        Nodo aux = obtenerNodo(pos-1);
        Nodo objetivo = aux.getSiguiente();
        
        int res = objetivo.getDato();
        aux.setSiguiente(objetivo.getSiguiente());
        tamanio--;
        return res;
    }

    /*
    public void mostrar()
    {
        if(estaVacia())
        {
            System.out.println("Lista vacía");
            return;
        }
        Nodo actual = cabeza;
        while(actual != null)
        {
            System.out.print(actual.dato);
            if(actual.siguiente!= null)
            {
                System.out.print(" -> ");
            }
        }
        System.out.println();
    }
   */
    
    public void insertarOrdenado(int valor)
    {
        if(valor < 0)
        {
            throw new IllegalStateException("No se aceptan valores negativos");
        }
        if(estaVacia() || valor <= cabeza.getDato())
        {
            insertarInicio(valor);
            return;
        }
        Nodo aux = cabeza;
        while(aux.getSiguiente() != null && aux.getSiguiente().getDato() < valor)
        {
            aux = aux.getSiguiente();
        }
        aux.setSiguiente(new Nodo(valor, aux.getSiguiente()));
        tamanio++;
    }
}
