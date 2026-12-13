/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package estructuras;

public class MinHeap<T extends Comparable<T>> {

    private ArregloDinamico<T> heap;

    public MinHeap() {
        this.heap = new ArregloDinamico<>();
    }

    public void insertar(T elemento) {
        if (elemento == null) {
            throw new IllegalArgumentException("El elemento no puede ser nulo");
        }
        heap.agregar(elemento);
        subir(heap.tamano() - 1);
    }

    public T extraerMin() {
        if (estaVacio()) {
            return null;
        }
        T minimo = heap.obtener(0);
        int ultimoIndice = heap.tamano() - 1;

        heap.establecer(0, heap.obtener(ultimoIndice));
        heap.eliminar(ultimoIndice);

        if (!estaVacio()) {
            bajar(0);
        }
        return minimo;
    }

    public T verMin() {
        if (estaVacio()) {
            return null;
        }
        return heap.obtener(0);
    }

    public boolean estaVacio() {
        return heap.estaVacio();
    }

    public int tamano() {
        return heap.tamano();
    }

    public void construirDesde(ArregloDinamico<T> elementos) {
        this.heap = new ArregloDinamico<>();
        if (elementos == null || elementos.estaVacio()) {
            return;
        }
        for (int i = 0; i < elementos.tamano(); i++) {
            this.heap.agregar(elementos.obtener(i));
        }
        for (int i = (heap.tamano() / 2) - 1; i >= 0; i--) {
            bajar(i);
        }
    }

    public ArregloDinamico<T> aLista() {
        ArregloDinamico<T> copia = new ArregloDinamico<>();
        for (int i = 0; i < heap.tamano(); i++) {
            copia.agregar(heap.obtener(i));
        }
        return copia;
    }

    private void subir(int indice) {
        while (indice > 0) {
            int padre = (indice - 1) / 2;
            if (heap.obtener(indice).compareTo(heap.obtener(padre)) < 0) {
                intercambiar(indice, padre);
                indice = padre;
            } else {
                break;
            }
        }
    }

    private void bajar(int indice) {
        int n = heap.tamano();
        while (true) {
            int menor = indice;
            int hijoIzq = 2 * indice + 1;
            int hijoDer = 2 * indice + 2;

            if (hijoIzq < n && heap.obtener(hijoIzq).compareTo(heap.obtener(menor)) < 0) {
                menor = hijoIzq;
            }
            if (hijoDer < n && heap.obtener(hijoDer).compareTo(heap.obtener(menor)) < 0) {
                menor = hijoDer;
            }

            if (menor != indice) {
                intercambiar(indice, menor);
                indice = menor;
            } else {
                break;
            }
        }
    }

    private void intercambiar(int i, int j) {
        T temp = heap.obtener(i);
        heap.establecer(i, heap.obtener(j));
        heap.establecer(j, temp);
    }
}
