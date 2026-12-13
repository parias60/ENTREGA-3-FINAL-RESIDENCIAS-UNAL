package residenciasunal_entrega3;

import estructuras.ArregloDinamico;
import java.util.Random;
import logica.Asignacion;
import modelos.Estudiante;

/**
 * 10 pruebas funcionales y análisis empírico de rendimiento (10^4, 10^5, 10^6).
 * Responsable: P3
 */
public class PruebasConsola {

    public static void main(String[] args) {
        System.out.println("=== PRUEBAS FUNCIONALES (10 CASOS) ===");
        pruebaRondaSimple();
        pruebaEmpatePuntaje();
        pruebaEliminarConCupo();
        pruebaMasCuposQueEstudiantes();
        pruebaIdDuplicado();
        pruebaEliminarSinCupo();
        pruebaVariasRondas();
        pruebaConsultarPorId();
        pruebaModificarPuntaje();
        pruebaListadoOrdenado();

        System.out.println("\n=== ANÁLISIS EMPÍRICO DE RENDIMIENTO ===");
        pruebaRendimientoMasivo();
    }

    private static void pruebaRondaSimple() {
        Asignacion a = new Asignacion();
        a.configurarCupos(2);
        a.registrar("E1", "Ana", 30);
        a.registrar("E2", "Luis", 10);
        a.registrar("E3", "Sofía", 20);

        ArregloDinamico<Estudiante> asignados = a.ejecutarRonda();
        boolean ok = asignados.tamano() == 2
                && asignados.obtener(0).getId().equals("E2")
                && asignados.obtener(1).getId().equals("E3")
                && a.listarSinCupo().tamano() == 1
                && a.getCuposDisponibles() == 0;

        imprimirResultado("pruebaRondaSimple", ok);
    }

    private static void pruebaEmpatePuntaje() {
        Asignacion a = new Asignacion();
        a.configurarCupos(1);
        a.registrar("E1", "Primero", 15);
        a.registrar("E2", "Segundo", 15);
        a.registrar("E3", "Tercero", 15);

        ArregloDinamico<Estudiante> asignados = a.ejecutarRonda();
        boolean ok = asignados.tamano() == 1
                && asignados.obtener(0).getId().equals("E1");

        imprimirResultado("pruebaEmpatePuntaje", ok);
    }

    private static void pruebaEliminarConCupo() {
        Asignacion a = new Asignacion();
        a.configurarCupos(1);
        a.registrar("E1", "BajoPuntaje", 10);
        a.registrar("E2", "MedioPuntaje", 20);

        a.ejecutarRonda(); // E1 obtiene cupo
        boolean eliminado = a.eliminar("E1"); // libera 1 cupo
        int cuposTrasEliminar = a.getCuposDisponibles();

        ArregloDinamico<Estudiante> ronda2 = a.ejecutarRonda(); // E2 toma el cupo liberado
        boolean ok = eliminado
                && cuposTrasEliminar == 1
                && ronda2.tamano() == 1
                && ronda2.obtener(0).getId().equals("E2")
                && a.totalEstudiantes() == 1;

        imprimirResultado("pruebaEliminarConCupo", ok);
    }

    private static void pruebaMasCuposQueEstudiantes() {
        Asignacion a = new Asignacion();
        a.configurarCupos(5);
        a.registrar("E1", "Uno", 20);
        a.registrar("E2", "Dos", 10);

        ArregloDinamico<Estudiante> asignados = a.ejecutarRonda();
        boolean ok = asignados.tamano() == 2
                && a.listarSinCupo().tamano() == 0
                && a.getCuposDisponibles() == 3;

        imprimirResultado("pruebaMasCuposQueEstudiantes", ok);
    }

    private static void pruebaIdDuplicado() {
        Asignacion a = new Asignacion();
        boolean r1 = a.registrar("E1", "Original", 10);
        boolean r2 = a.registrar("E1", "Duplicado", 20);

        boolean ok = r1 && !r2 && a.totalEstudiantes() == 1;
        imprimirResultado("pruebaIdDuplicado", ok);
    }

    private static void pruebaEliminarSinCupo() {
        Asignacion a = new Asignacion();
        a.configurarCupos(1);
        a.registrar("E1", "ConCupo", 10);
        a.registrar("E2", "SinCupo", 50);
        a.ejecutarRonda();

        boolean eliminado = a.eliminar("E2");
        boolean eliminarInexistente = a.eliminar("NO_EXISTE");
        boolean ok = eliminado
                && !eliminarInexistente
                && a.getCuposDisponibles() == 0
                && a.listarSinCupo().tamano() == 0
                && a.totalEstudiantes() == 1;

        imprimirResultado("pruebaEliminarSinCupo", ok);
    }

    private static void pruebaVariasRondas() {
        Asignacion a = new Asignacion();
        a.configurarCupos(1);
        a.registrar("E1", "A", 20);
        a.registrar("E2", "B", 30);

        ArregloDinamico<Estudiante> r1 = a.ejecutarRonda(); // gana E1

        a.registrar("E3", "C", 10); // entra alguien con menor puntaje
        a.configurarCupos(1);
        ArregloDinamico<Estudiante> r2 = a.ejecutarRonda(); // gana E3

        a.configurarCupos(2);
        ArregloDinamico<Estudiante> r3 = a.ejecutarRonda(); // gana E2

        boolean ok = r1.tamano() == 1 && r1.obtener(0).getId().equals("E1")
                && r2.tamano() == 1 && r2.obtener(0).getId().equals("E3")
                && r3.tamano() == 1 && r3.obtener(0).getId().equals("E2")
                && a.listarConCupo().tamano() == 3
                && a.listarSinCupo().tamano() == 0
                && a.getCuposDisponibles() == 1;

        imprimirResultado("pruebaVariasRondas", ok);
    }

    private static void pruebaConsultarPorId() {
        Asignacion a = new Asignacion();
        a.registrar("101", "Carlos", 25);

        Estudiante encontrado = a.consultar("101");
        Estudiante noExiste = a.consultar("999");

        boolean ok = encontrado != null
                && encontrado.getNombre().equals("Carlos")
                && encontrado.getPuntaje() == 25
                && noExiste == null;

        imprimirResultado("pruebaConsultarPorId", ok);
    }

    private static void pruebaModificarPuntaje() {
        Asignacion a = new Asignacion();
        a.configurarCupos(1);
        a.registrar("E1", "Primero", 10);
        a.registrar("E2", "Segundo", 40);

        // E2 mejora (baja) su puntaje a 5, debe quedar de primero en el listado y ganar la ronda
        boolean modOk = a.modificarPuntaje("E2", 5);
        boolean modInexistente = a.modificarPuntaje("NO_EXISTE", 1);

        ArregloDinamico<Estudiante> todos = a.listarTodosPorPuntaje();
        ArregloDinamico<Estudiante> asignados = a.ejecutarRonda();

        boolean ok = modOk
                && !modInexistente
                && todos.obtener(0).getId().equals("E2")
                && asignados.tamano() == 1
                && asignados.obtener(0).getId().equals("E2");

        imprimirResultado("pruebaModificarPuntaje", ok);
    }

    private static void pruebaListadoOrdenado() {
        Asignacion a = new Asignacion();
        a.registrar("E1", "A", 50);
        a.registrar("E2", "B", 10);
        a.registrar("E3", "C", 30);
        a.registrar("E4", "D", 20);

        ArregloDinamico<Estudiante> ordenados = a.listarTodosPorPuntaje();
        boolean ok = ordenados.tamano() == 4
                && ordenados.obtener(0).getPuntaje() == 10
                && ordenados.obtener(1).getPuntaje() == 20
                && ordenados.obtener(2).getPuntaje() == 30
                && ordenados.obtener(3).getPuntaje() == 50;

        imprimirResultado("pruebaListadoOrdenado", ok);
    }

    /**
     * Genera datos aleatorios (mockup data) y mide tiempos reales con System.nanoTime()
     * para n = 10^4, 10^5 y 10^6, según la sección 3.3 de las especificaciones.
     */
    private static void pruebaRendimientoMasivo() {
        int[] tamanos = {10_000, 100_000, 1_000_000};
        Random random = new Random(42);

        System.out.printf("%-12s | %-18s | %-22s | %-22s%n",
                "n (datos)", "registrar n (ms)", "ejecutarRonda 20% (ms)", "listarOrdenado (ms)");
        System.out.println("----------------------------------------------------------------------------------");

        for (int n : tamanos) {
            Asignacion a = new Asignacion();
            int cupos = n / 5;
            a.configurarCupos(cupos);

            long tInicioReg = System.nanoTime();
            for (int i = 0; i < n; i++) {
                int puntaje = random.nextInt(100) + 1;
                a.registrar("ID-" + i, "Est-" + i, puntaje);
            }
            long tFinReg = System.nanoTime();
            double msRegistrar = (tFinReg - tInicioReg) / 1_000_000.0;

            long tInicioRonda = System.nanoTime();
            a.ejecutarRonda();
            long tFinRonda = System.nanoTime();
            double msRonda = (tFinRonda - tInicioRonda) / 1_000_000.0;

            long tInicioList = System.nanoTime();
            a.listarTodosPorPuntaje();
            long tFinList = System.nanoTime();
            double msListar = (tFinList - tInicioList) / 1_000_000.0;

            System.out.printf("%-12d | %-18.2f | %-22.2f | %-22.2f%n",
                    n, msRegistrar, msRonda, msListar);
        }
    }

    private static void imprimirResultado(String nombrePrueba, boolean ok) {
        System.out.println((ok ? "[OK]    " : "[FALLO] ") + nombrePrueba);
    }
}