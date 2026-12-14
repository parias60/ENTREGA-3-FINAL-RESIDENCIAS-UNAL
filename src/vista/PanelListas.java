package vista;

import java.awt.BorderLayout;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTabbedPane;
import javax.swing.JTable;
import logica.Asignacion;

/**
 * Panel con pestañas para visualizar estudiantes ordenados por puntaje:
 * "Todos", "Con cupo" y "Sin cupo".
 * Responsable: P5
 */
public class PanelListas extends JPanel {

    private final Asignacion asignacion;
    private final JTabbedPane pestanas;

    private final JTable tablaTodos;
    private final JTable tablaConCupo;
    private final JTable tablaSinCupo;

    private final ModeloTablaEstudiantes modeloTodos;
    private final ModeloTablaEstudiantes modeloConCupo;
    private final ModeloTablaEstudiantes modeloSinCupo;

    public PanelListas(Asignacion asignacion) {
        this.asignacion = asignacion;

        this.modeloTodos = new ModeloTablaEstudiantes();
        this.modeloConCupo = new ModeloTablaEstudiantes();
        this.modeloSinCupo = new ModeloTablaEstudiantes();

        this.tablaTodos = new JTable(modeloTodos);
        this.tablaConCupo = new JTable(modeloConCupo);
        this.tablaSinCupo = new JTable(modeloSinCupo);

        this.pestanas = new JTabbedPane();
        this.pestanas.addTab("Todos", new JScrollPane(tablaTodos));
        this.pestanas.addTab("Con cupo", new JScrollPane(tablaConCupo));
        this.pestanas.addTab("Sin cupo", new JScrollPane(tablaSinCupo));

        setLayout(new BorderLayout());
        add(pestanas, BorderLayout.CENTER);

        refrescar();
    }

    public void refrescar() {
        if (asignacion == null) {
            return;
        }
        modeloTodos.setDatos(asignacion.listarTodosPorPuntaje());
        modeloConCupo.setDatos(asignacion.listarConCupo());
        modeloSinCupo.setDatos(asignacion.listarSinCupo());
    }
}