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

    private ListaEnlazada<Entrada<K, V>>[] buckets;
    private int cantidad;
    private static final int CAPACIDAD_INICIAL = 16;
    private static final double FACTOR_CARGA = 0.75;

    public TablaHash() {
        this.buckets = crearArregloBuckets(CAPACIDAD_INICIAL);
        this.cantidad = 0;
    }

    @SuppressWarnings("unchecked")
    private ListaEnlazada<Entrada<K, V>>[] crearArregloBuckets(int capacidad) {
        ListaEnlazada<Entrada<K, V>>[] nuevoArreglo =
                (ListaEnlazada<Entrada<K, V>>[]) new ListaEnlazada[capacidad];
        for (int i = 0; i < capacidad; i++) {
            nuevoArreglo[i] = new ListaEnlazada<>();
        }
        return nuevoArreglo;
    }

    public void agregar(K clave, V valor) {
        if ((double) (cantidad + 1) / buckets.length >= FACTOR_CARGA) {
            redimensionar();
        }

        Entrada<K, V> existente = buscarEntrada(clave);
        if (existente != null) {
            existente.valor = valor;
            return;
        }

        int indice = indiceDe(clave, buckets.length);
        buckets[indice].agregarAlfinal(new Entrada<>(clave, valor));
        cantidad++;
    }

    public V buscar(K clave) {
        Entrada<K, V> entrada = buscarEntrada(clave);
        return (entrada != null) ? entrada.valor : null;
    }

    public boolean existe(K clave) {
        return buscarEntrada(clave) != null;
    }

    public V eliminar(K clave) {
        int indice = indiceDe(clave, buckets.length);
        ListaEnlazada<Entrada<K, V>> lista = buckets[indice];
        ListaEnlazada.Nodo<Entrada<K, V>> anterior = null;
        ListaEnlazada.Nodo<Entrada<K, V>> actual = lista.getCabeza();

        while (actual != null) {
            if (Objects.equals(actual.dato.clave, clave)) {
                V valorEliminado = actual.dato.valor;
                if (anterior == null) {
                    lista.eliminar(actual.dato);
                } else {
                    anterior.siguiente = actual.siguiente;
                    lista.eliminar(actual.dato);
                }
                cantidad--;
                return valorEliminado;
            }
            anterior = actual;
            actual = actual.siguiente;
        }

        return null;
    }

    public int tamano() {
        return cantidad;
    }

    public ArregloDinamico<K> claves() {
        ArregloDinamico<K> resultado = new ArregloDinamico<>();
        for (ListaEnlazada<Entrada<K, V>> lista : buckets) {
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
        for (ListaEnlazada<Entrada<K, V>> lista : buckets) {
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
        int indice = indiceDe(clave, buckets.length);
        ListaEnlazada<Entrada<K, V>> lista = buckets[indice];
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
        int nuevaCapacidad = buckets.length * 2;
        ListaEnlazada<Entrada<K, V>>[] anteriores = buckets;
        buckets = crearArregloBuckets(nuevaCapacidad);
        cantidad = 0;

        for (ListaEnlazada<Entrada<K, V>> lista : anteriores) {
            ListaEnlazada.Nodo<Entrada<K, V>> actual = lista.getCabeza();
            while (actual != null) {
                agregar(actual.dato.clave, actual.dato.valor);
                actual = actual.siguiente;
            }
        }
    }
}