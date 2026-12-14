package vista;

import javax.swing.JFrame;
import javax.swing.JTabbedPane;
import logica.Asignacion;

/**
 * Ventana principal de la aplicación (JFrame).
 */
public class VentanaPrincipal extends JFrame {

    private Asignacion asignacion;
    private JTabbedPane pestanas;
    private PanelRegistro panelRegistro;
    private PanelAsignacion panelAsignacion;

    public VentanaPrincipal(Asignacion asignacion) {
        super("Residencias UNAL - Asignación de cupos");
        this.asignacion = asignacion;

        panelRegistro = new PanelRegistro(asignacion, this);
        panelAsignacion = new PanelAsignacion(asignacion, this);

        pestanas = new JTabbedPane();
        pestanas.addTab("Registro", panelRegistro);
        add(pestanas);

        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(800, 550);
        setLocationRelativeTo(null);
    }

    /** Se completa a medida que se agregan los paneles. */
    public void refrescarTodo() {
        panelAsignacion.actualizarEtiquetaCupos();
    }
}