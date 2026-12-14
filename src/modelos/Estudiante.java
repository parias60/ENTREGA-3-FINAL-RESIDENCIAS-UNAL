package modelos;

import java.util.Objects;

/**
 * Representa a un estudiante registrado en el sistema de asignación de cupos.
 * Se ordena de menor a mayor puntaje socioeconómico (menor puntaje = mayor prioridad).
 * Si dos estudiantes tienen el mismo puntaje, desempata el orden de llegada
 * (quien se registró primero va primero).
 * Responsable: P5
 */
public class Estudiante implements Comparable<Estudiante> {

    private final String id;
    private final String nombre;       // nombre completo
    private int puntaje;               // puntaje socioeconómico, modificable
    private final long ordenLlegada;   // desempate; no cambia al modificar el puntaje

    public Estudiante(String id, String nombre, int puntaje, long ordenLlegada) {
        this.id = Objects.requireNonNull(id, "El id no puede ser nulo");
        this.nombre = Objects.requireNonNull(nombre, "El nombre no puede ser nulo");
        this.puntaje = puntaje;
        this.ordenLlegada = ordenLlegada;
    }

    public String getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public int getPuntaje() {
        return puntaje;
    }

    public void setPuntaje(int puntaje) {
        this.puntaje = puntaje;
    }

    public long getOrdenLlegada() {
        return ordenLlegada;
    }

    /**
     * Compara primero por puntaje (menor primero) y, en caso de empate,
     * por orden de llegada (menor primero).
     */
    @Override
    public int compareTo(Estudiante otro) {
        Objects.requireNonNull(otro, "El estudiante a comparar no puede ser nulo");
        int porPuntaje = Integer.compare(this.puntaje, otro.puntaje);
        if (porPuntaje != 0) {
            return porPuntaje;
        }
        return Long.compare(this.ordenLlegada, otro.ordenLlegada);
    }

    /**
     * Dos estudiantes son iguales si tienen el mismo ID (el ID es único en el sistema).
     */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Estudiante otro)) {
            return false;
        }
        return Objects.equals(id, otro.id);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }

    @Override
    public String toString() {
        return "ID: " + id
                + " | Nombre: " + nombre
                + " | Puntaje: " + puntaje
                + " | Orden: " + ordenLlegada;
    }
}