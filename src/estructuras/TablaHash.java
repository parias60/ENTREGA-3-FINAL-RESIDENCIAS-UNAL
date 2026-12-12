package estructuras;

import java.util.Objects;

/**
 *
 * @author danie
 */
public class TablaHash<K, V> {

    private static class Entrada<K, V> {
        public final K clave;
        public V valor;

        private Entrada(K clave, V valor) {
            this.clave = clave;
            this.valor = valor;
        }
    } // FIN CLASE ENTRADA

    private ArregloDinamico<ListaEnlazada<Entrada<K, V>>> buckets;
    private int cantidad;
    private static final int CAPACIDAD_INICIAL = 16;
    private static final double FACTOR_CARGA = 0.75;

    public TablaHash() {
        this.buckets = crearBuckets(CAPACIDAD_INICIAL);
        this.cantidad = 0;
    }

    @SuppressWarnings("unchecked")
    private ArregloDinamico<ListaEnlazada<Entrada<K, V>>> crearBuckets(int capacidad) {
       ArregloDinamico< ListaEnlazada<Entrada<K, V>>> nuevoArreglo = new ArregloDinamico<>();
        for (int i = 0; i < capacidad; i++) {
            nuevoArreglo.agregar(new ListaEnlazada<>());
        }
        return nuevoArreglo;
    }

    public void agregar(K clave, V valor) {
        if ((double) (cantidad + 1) / buckets.tamano() >= FACTOR_CARGA) {
            redimensionar();
        }

        Entrada<K, V> existente = buscarEntrada(clave); //clave repetida, actualizar el valor
        if (existente != null) {
            existente.valor = valor;
            return;
        }

        int indice = indiceDe(clave, buckets.tamano());
        buckets.obtener(indice).agregarAlfinal(new Entrada<>(clave,valor));
        cantidad++;
    }

    public V buscar(K clave) { //retornar valores
        Entrada<K, V> entrada = buscarEntrada(clave);
        return (entrada != null) ? entrada.valor : null;
    }

    public boolean existe(K clave) {
        return buscarEntrada(clave) != null;
    }

    public V eliminar(K clave) {
        int indice = indiceDe(clave, buckets.tamano());
        ListaEnlazada<Entrada<K, V>> lista = buckets.obtener(indice);

        ListaEnlazada.Nodo<Entrada<K, V>> actual = lista.getCabeza();

        while (actual != null) {
            if (Objects.equals(actual.dato.clave, clave)) {
                V valorEliminado = actual.dato.valor;
                lista.eliminar(actual.dato);
                cantidad--;
                return valorEliminado;
            }
           
            actual = actual.siguiente;
        }

        return null;
    }

    public int tamano() {
        return cantidad;
    }

    public ArregloDinamico<K> claves() {
        ArregloDinamico<K> resultado = new ArregloDinamico<>();
        for (int i = 0; i < buckets.tamano(); i++) {
            ListaEnlazada<Entrada<K, V>> lista = buckets.obtener(i);
            ListaEnlazada.Nodo<Entrada<K, V>> actual = lista.getCabeza();
            while (actual != null) {
                resultado.agregar(actual.dato.clave);
                actual = actual.siguiente;
            }
        }
        return resultado;
    }

    public ArregloDinamico<V> valores() {
        ArregloDinamico<V> resultado = new ArregloDinamico<>();
        for (int i = 0; i < buckets.tamano(); i++) {
            ListaEnlazada<Entrada<K, V>> lista = buckets.obtener(i);
            ListaEnlazada.Nodo<Entrada<K, V>> actual = lista.getCabeza();
            while (actual != null) {
                resultado.agregar(actual.dato.valor);
                actual = actual.siguiente;
            }
        }
        return resultado;
    }

    private int indiceDe(K clave, int capacidad) {
        if (clave == null) {
            return 0;
        }
        int hash = clave.hashCode();
        hash ^= (hash >>> 16);
        return (hash & 0x7fffffff) % capacidad;
    }

    private Entrada<K, V> buscarEntrada(K clave) {
        int indice = indiceDe(clave, buckets.tamano());
        ListaEnlazada<Entrada<K, V>> lista = buckets.obtener(indice);
        ListaEnlazada.Nodo<Entrada<K, V>> actual = lista.getCabeza();

        while (actual != null) {
            if (Objects.equals(actual.dato.clave, clave)) {
                return actual.dato;
            }
            actual = actual.siguiente;
        }

        return null;
    }

    private void redimensionar() {
        int nuevaCapacidad = buckets.tamano() * 2;
        ArregloDinamico<ListaEnlazada<Entrada<K, V>>> anteriores = buckets;
        buckets = crearBuckets(nuevaCapacidad);
        cantidad = 0;

        for (int i = 0; i < anteriores.tamano(); i++) {
            ListaEnlazada<Entrada<K, V>> lista = anteriores.obtener(i);
            ListaEnlazada.Nodo<Entrada<K, V>> actual = lista.getCabeza();
            while (actual != null) {
                agregar(actual.dato.clave, actual.dato.valor);
                actual = actual.siguiente;
            }
        }
    }
}