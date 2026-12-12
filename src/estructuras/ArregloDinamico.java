package estructuras;

/**
 *
 * @author danie
 */
public class ArregloDinamico<T> {

    private Object[] datos;
    private int tamano;
    private static final int CAPACIDAD_INICIAL = 10;

    public ArregloDinamico() {
        this.datos = new Object[CAPACIDAD_INICIAL];
        this.tamano = 0;
    }

    public void agregar(T elemento) {
        if (tamano == datos.length) {
            duplicarCapacidad();
        }
        datos[tamano++] = elemento;
    }

    public void agregar(int indice, T elemento) {
        validarIndice(indice, tamano);
        if (tamano == datos.length) {
            duplicarCapacidad();
        }
        for (int i = tamano; i > indice; i--) {
            datos[i] = datos[i - 1];
        }
        datos[indice] = elemento;
        tamano++;
    }

    @SuppressWarnings("unchecked")
    public T obtener(int indice) {
        validarIndice(indice, tamano - 1);
        return (T) datos[indice];
    }

    public void establecer(int indice, T elemento) {
        validarIndice(indice, tamano - 1);
        datos[indice] = elemento;
    }

    @SuppressWarnings("unchecked")
    public T eliminar(int indice) {
        validarIndice(indice, tamano - 1);
        T eliminado = (T) datos[indice];
        for (int i = indice; i < tamano - 1; i++) {
            datos[i] = datos[i + 1];
        }
        datos[--tamano] = null; // Libera la última referencia para el recolector de basura
        return eliminado;
    }

    public int tamano() {
        return tamano;
    }

    public boolean estaVacio() {
        return tamano == 0;
    }

    private void duplicarCapacidad() {
        Object[] nuevoArreglo = new Object[datos.length * 2];
        for (int i = 0; i < tamano; i++) {
            nuevoArreglo[i] = datos[i];
        }
        datos = nuevoArreglo;
    }

    private void validarIndice(int indice, int limite) {
        if (indice < 0 || indice > limite) {
            throw new IndexOutOfBoundsException(
                    "Índice fuera de rango: " + indice + " (rango válido: 0.." + limite + ")"
            );
        }
    }
}