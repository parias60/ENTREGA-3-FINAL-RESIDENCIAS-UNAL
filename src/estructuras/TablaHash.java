/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package estructuras;

/**
 *
 * @author danie
 */
public class TablaHash<K,V> {
        private static class Entrada<K,V>{
            public final K clave;
            public V valor;
            
            private Entrada(K clave, V valor){
                this.clave = clave;
                this.valor = valor;
            }
        }//FIN CLASE ENTRADA
    
}
