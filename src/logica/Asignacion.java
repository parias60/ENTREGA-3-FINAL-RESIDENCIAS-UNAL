package logica;

import estructuras.ArregloDinamico;
import estructuras.MinHeap;
import estructuras.TablaHash;
import modelos.Estudiante;

/**
 * Lógica principal del sistema de asignación de cupos por puntaje socioeconómico.
 * Responsable: P3
 */
public class Asignacion {

    private TablaHash<String, Estudiante> estudiantes;
    private TablaHash<String, Boolean> conCupo; // valor siempre true
    private TablaHash<String, Boolean> sinCupo; // valor siempre true
    private int cuposDisponibles;
    private long contadorLlegada;

    public Asignacion() {
        this.estudiantes = new TablaHash<>();
        this.conCupo = new TablaHash<>();
        this.sinCupo = new TablaHash<>();
        this.cuposDisponibles = 0;
        this.contadorLlegada = 0;
    }

    /**
     * Registra un estudiante nuevo en el grupo sinCupo.
     * Complejidad: O(1) promedio.
     */
    public boolean registrar(String id, String nombre, int puntaje) {
        if (id == null || estudiantes.existe(id)) {
            return false;
        }
        Estudiante nuevo = new Estudiante(id, nombre, puntaje, contadorLlegada++);
        estudiantes.agregar(id, nuevo);
        sinCupo.agregar(id, true);
        return true;
    }

    /**
     * Consulta un estudiante directamente por su ID.
     * Complejidad: O(1) promedio.
     */
    public Estudiante consultar(String id) {
        if (id == null) {
            return null;
        }
        return estudiantes.buscar(id);
    }

    /**
     * Modifica el puntaje de un estudiante existente.
     * No toca los grupos ni el heap; la nueva posición se refleja en el siguiente listado o ronda.
     * Complejidad: O(1) promedio.
     */
    public boolean modificarPuntaje(String id, int nuevoPuntaje) {
        Estudiante e = consultar(id);
        if (e == null) {
            return false;
        }
        e.setPuntaje(nuevoPuntaje);
        return true;
    }

    /**
     * Elimina un estudiante del sistema. Si tenía cupo, libera el cupo.
     * Complejidad: O(1) promedio.
     */
    public boolean eliminar(String id) {
        if (id == null || !estudiantes.existe(id)) {
            return false;
        }
        if (conCupo.existe(id)) {
            conCupo.eliminar(id);
            cuposDisponibles++;
        } else {
            sinCupo.eliminar(id);
        }
        estudiantes.eliminar(id);
        return true;
    }

    /**
     * Configura la cantidad de cupos disponibles (debe ser >= 0).
     */
    public void configurarCupos(int cupos) {
        if (cupos < 0) {
            throw new IllegalArgumentException("La cantidad de cupos no puede ser negativa.");
        }
        this.cuposDisponibles = cupos;
    }

    public int getCuposDisponibles() {
        return cuposDisponibles;
    }

    /**
     * Ejecuta una ronda construyendo un MinHeap con los estudiantes sin cupo
     * y asignando hasta agotar cuposDisponibles o candidatos.
     * Complejidad: O(m + k log m), donde m = sinCupo y k = cupos asignados.
     */
    public ArregloDinamico<Estudiante> ejecutarRonda() {
        ArregloDinamico<Estudiante> asignados = new ArregloDinamico<>();
        ArregloDinamico<Estudiante> candidatos = obtenerEstudiantesDeGrupo(sinCupo);

        MinHeap<Estudiante> heap = new MinHeap<>();
        heap.construirDesde(candidatos); // heapify O(m)

        while (cuposDisponibles > 0 && !heap.estaVacio()) {
            Estudiante e = heap.extraerMin();
            sinCupo.eliminar(e.getId());
            conCupo.agregar(e.getId(), true);
            cuposDisponibles--;
            asignados.agregar(e);
        }

        return asignados;
    }

    /**
     * Retorna todos los estudiantes registrados ordenados por puntaje creciente.
     * Complejidad: O(n log n).
     */
    public ArregloDinamico<Estudiante> listarTodosPorPuntaje() {
        return ordenarPorPuntaje(estudiantes.valores());
    }

    /**
     * Retorna todos los estudiantes con cupo ordenados por puntaje creciente.
     */
    public ArregloDinamico<Estudiante> listarConCupo() {
        return ordenarPorPuntaje(obtenerEstudiantesDeGrupo(conCupo));
    }

    /**
     * Retorna todos los estudiantes sin cupo ordenados por puntaje creciente.
     */
    public ArregloDinamico<Estudiante> listarSinCupo() {
        return ordenarPorPuntaje(obtenerEstudiantesDeGrupo(sinCupo));
    }

    public int totalEstudiantes() {
        return estudiantes.tamano();
    }

    /**
     * Ordena una lista de estudiantes de menor a mayor puntaje usando un MinHeap temporal.
     * No modifica la lista original.
     */
    private ArregloDinamico<Estudiante> ordenarPorPuntaje(ArregloDinamico<Estudiante> lista) {
        ArregloDinamico<Estudiante> ordenados = new ArregloDinamico<>();
        if (lista == null || lista.estaVacio()) {
            return ordenados;
        }
        MinHeap<Estudiante> heapTemporal = new MinHeap<>();
        heapTemporal.construirDesde(lista);
        while (!heapTemporal.estaVacio()) {
            ordenados.agregar(heapTemporal.extraerMin());
        }
        return ordenados;
    }

    private ArregloDinamico<Estudiante> obtenerEstudiantesDeGrupo(TablaHash<String, Boolean> grupo) {
        ArregloDinamico<String> ids = grupo.claves();
        ArregloDinamico<Estudiante> resultado = new ArregloDinamico<>();
        for (int i = 0; i < ids.tamano(); i++) {
            Estudiante e = estudiantes.buscar(ids.obtener(i));
            if (e != null) {
                resultado.agregar(e);
            }
        }
        return resultado;
    }
}