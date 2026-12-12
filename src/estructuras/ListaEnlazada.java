/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package estructuras;

/**
 *
 * @author danie
 */
public class ListaEnlazada<T> {
    public static class Nodo<T>{
        private T dato;
        private Nodo<T> siguiente;
        private int tamano;
        private Nodo<T> cabeza;
        private Nodo<T> cola;
        
        
        public Nodo(T dato){
            this.dato = dato;
            siguiente = null;
        }
        
        
    }
    
}
