
package vista;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridBagLayout;
import java.awt.GridBagConstraints;
import java.awt.Insets;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;

import logica.Asignacion;
import modelos.Estudiante;

/**
 * Panel para consultar, modificar puntaje y eliminar estudiantes por ID.
 * Responsable: P5
 */
public class PanelGestion extends JPanel {

    private final Asignacion asignacion;
    private final VentanaPrincipal ventana;

    private final JTextField txtIdGestion;
    private final JTextField txtNuevoPuntaje;

    private final JButton btnBuscar;
    private final JButton btnModificarPuntaje;
    private final JButton btnEliminar;

    private final JLabel lblDatosEstudiante;

    public PanelGestion(Asignacion asignacion, VentanaPrincipal ventana) {
        this.asignacion = asignacion;
        this.ventana = ventana;

        this.txtIdGestion = new JTextField(15);
        this.txtNuevoPuntaje = new JTextField(10);

        this.btnBuscar = new JButton("Buscar");
        this.btnModificarPuntaje = new JButton("Modificar puntaje");
        this.btnEliminar = new JButton("Eliminar");

        this.lblDatosEstudiante = new JLabel("Sin consulta");

        construirInterfaz();
        registrarEventos();
    }

    private void construirInterfaz() {

        setLayout(new BorderLayout(10, 10));

        setBorder(BorderFactory.createTitledBorder(
                "Gestión de estudiantes"
        ));

        JPanel panelFormulario = new JPanel(new GridBagLayout());

        GridBagConstraints gbc = new GridBagConstraints();

        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.anchor = GridBagConstraints.WEST;
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Fila 1: Buscar estudiante
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.weightx = 0;

        panelFormulario.add(
                new JLabel("ID Estudiante:"), gbc
        );

        JPanel filaBusqueda = new JPanel(
                new FlowLayout(FlowLayout.LEFT, 5, 0)
        );

        filaBusqueda.add(txtIdGestion);
        filaBusqueda.add(btnBuscar);

        gbc.gridx = 1;
        gbc.weightx = 1;

        panelFormulario.add(filaBusqueda, gbc);

        // Fila 2: Modificar puntaje
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.weightx = 0;

        panelFormulario.add(
                new JLabel("Nuevo puntaje:"), gbc
        );

        JPanel filaPuntaje = new JPanel(
                new FlowLayout(FlowLayout.LEFT, 5, 0)
        );

        filaPuntaje.add(txtNuevoPuntaje);
        filaPuntaje.add(btnModificarPuntaje);

        gbc.gridx = 1;
        gbc.weightx = 1;

        panelFormulario.add(filaPuntaje, gbc);

        // Fila 3: Eliminar estudiante
        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.weightx = 0;

        panelFormulario.add(
                new JLabel("Acciones:"), gbc
        );

        JPanel filaEliminar = new JPanel(
                new FlowLayout(FlowLayout.LEFT, 5, 0)
        );

        filaEliminar.add(btnEliminar);

        gbc.gridx = 1;
        gbc.weightx = 1;

        panelFormulario.add(filaEliminar, gbc);

        // Agregar paneles a la ventana
        add(panelFormulario, BorderLayout.NORTH);
        add(lblDatosEstudiante, BorderLayout.SOUTH);
    }

    private void registrarEventos() {

        btnBuscar.addActionListener(e -> alBuscar());

        btnModificarPuntaje.addActionListener(
                e -> alModificarPuntaje()
        );

        btnEliminar.addActionListener(e -> alEliminar());
    }

    private void alBuscar() {

        String id = txtIdGestion.getText().trim();

        if (id.isEmpty()) {
            lblDatosEstudiante.setText("Ingrese un ID.");
            return;
        }

        Estudiante est = asignacion.consultar(id);

        if (est == null) {

            lblDatosEstudiante.setText(
                    "No existe un estudiante con ID: " + id
            );

        } else {

            lblDatosEstudiante.setText(
                    "ID: " + est.getId()
                    + " | Nombre: " + est.getNombre()
                    + " | Puntaje: " + est.getPuntaje()
            );

            txtNuevoPuntaje.setText(
                    String.valueOf(est.getPuntaje())
            );
        }
    }

    private void alModificarPuntaje() {

        String id = txtIdGestion.getText().trim();

        if (id.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Ingrese un ID.",
                    "Aviso",
                    JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        int nuevoPuntaje;

        try {

            nuevoPuntaje = Integer.parseInt(
                    txtNuevoPuntaje.getText().trim()
            );

        } catch (NumberFormatException ex) {

            JOptionPane.showMessageDialog(
                    this,
                    "El nuevo puntaje debe ser un número entero válido.",
                    "Error de formato",
                    JOptionPane.ERROR_MESSAGE
            );

            return;
        }

        boolean actualizado = asignacion.modificarPuntaje(
                id, nuevoPuntaje
        );

        if (!actualizado) {

            lblDatosEstudiante.setText(
                    "No existe un estudiante con ID: " + id
            );

            JOptionPane.showMessageDialog(
                    this,
                    "No existe un estudiante con el ID indicado.",
                    "ID no encontrado",
                    JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        alBuscar();

        if (ventana != null) {
            ventana.refrescarTodo();
        }
    }

    private void alEliminar() {

        String id = txtIdGestion.getText().trim();

        if (id.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Ingrese un ID.",
                    "Aviso",
                    JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        boolean eliminado = asignacion.eliminar(id);

        if (!eliminado) {

            lblDatosEstudiante.setText(
                    "No existe un estudiante con ID: " + id
            );

            JOptionPane.showMessageDialog(
                    this,
                    "No existe un estudiante con el ID indicado.",
                    "ID no encontrado",
                    JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        lblDatosEstudiante.setText(
                "Estudiante eliminado (ID: " + id + ")."
        );

        txtNuevoPuntaje.setText("");

        if (ventana != null) {
            ventana.refrescarTodo();
        }
    }
}
