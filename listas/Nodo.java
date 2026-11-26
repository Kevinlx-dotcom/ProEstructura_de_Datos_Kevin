/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package listasligadas.com.uthh.edd.unidad2.listas;

/**
 *
 * @author gerardo
 */
public class Nodo {
    int dato; //valor almacenado en el nodo
    Nodo siguiente; //referencia al siguiente nodo(null si es el último)
    
    //constructores
    //constructor para insertar al final de la lista
    public Nodo(int dato)
    {
        this.dato = dato; 
        this.siguiente = null; //referencia al siguiente nodo(null si es el último)
    }
    
    //constructor para insertar un nodo al inicio de la lista
    public Nodo(int dato, Nodo siguiente)
    {
        this.dato = dato;
        this.siguiente = siguiente;
    }
    
    //metodos de acceso getters y setters para las propiedades dato y siguiente
    public void setDato(int dato)
    {
        this.dato = dato;
    }
    
    public int getDato()
    {
        return dato;
    }
    
    public void setSiguiente (Nodo sig)
    {
        siguiente = sig;
    }
    
    public Nodo getSiguiente()
    {
        return siguiente;
    }
}
