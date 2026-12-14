package vista;

import javax.swing.JFrame;
import javax.swing.JTabbedPane;
import logica.Asignacion;

/**
 * Ventana principal de la aplicación (JFrame).
 * Solo se encarga de armar la ventana, crear los cuatro paneles y coordinarlos
 * mediante refrescarTodo(); la lógica de cada formulario vive en su propio panel.
 */
public class VentanaPrincipal extends JFrame {

    private Asignacion asignacion;
    private PanelRegistro panelRegistro;     // P4
    private PanelAsignacion panelAsignacion; // P4
    private PanelGestion panelGestion;       // P5
    private PanelListas panelListas;         // P5
    private JTabbedPane pestanas;

    public VentanaPrincipal(Asignacion asignacion) {
        super("Residencias UNAL - Asignación de cupos");
        this.asignacion = asignacion;

        panelRegistro = new PanelRegistro(asignacion, this);
        panelAsignacion = new PanelAsignacion(asignacion, this);
        panelGestion = new PanelGestion(asignacion, this);
        panelListas = new PanelListas(asignacion);

        pestanas = new JTabbedPane();
        pestanas.addTab("Registro", panelRegistro);
        pestanas.addTab("Asignación", panelAsignacion);
        pestanas.addTab("Gestión", panelGestion);
        pestanas.addTab("Listas", panelListas);
        add(pestanas);

        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(800, 550);
        setLocationRelativeTo(null);

        refrescarTodo();
    }

    /**
     * Actualiza lo que muestran los paneles. Cada panel que cambie datos
     * (registrar, configurar cupos, ejecutar ronda, modificar, eliminar) debe llamarlo al terminar.
     */
    public void refrescarTodo() {
        panelListas.refrescar();
        panelAsignacion.actualizarEtiquetaCupos();
    }
}