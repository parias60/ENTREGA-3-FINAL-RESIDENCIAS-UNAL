package vista;

import javax.swing.JFrame;
import javax.swing.JTabbedPane;
import logica.Asignacion;

/**
 * Ventana principal de la aplicación (JFrame).
 * Solo se encarga de armar la ventana, crear los paneles y coordinarlos
 * mediante refrescarTodo(); la lógica de cada formulario vive en su propio panel.
 * Responsable: P4
 */
public class VentanaPrincipal extends JFrame {

    private Asignacion asignacion;
    private JTabbedPane pestanas;

    public VentanaPrincipal(Asignacion asignacion) {
        super("Residencias UNAL - Asignación de cupos");
        this.asignacion = asignacion;

        pestanas = new JTabbedPane();
        add(pestanas);

        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(800, 550);
        setLocationRelativeTo(null);
    }

    /** Se completa a medida que se agregan los paneles. */
    public void refrescarTodo() {
    }
}