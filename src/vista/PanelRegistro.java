package vista;

import java.awt.Color;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import logica.Asignacion;

/**
 * Formulario para registrar estudiantes (ID, nombre completo, puntaje) con validaciones
 */ 
public class PanelRegistro extends JPanel {

    private Asignacion asignacion;
    private VentanaPrincipal ventana;
    private JTextField txtId, txtNombre, txtPuntaje;
    private JButton btnRegistrar;
    private JLabel lblMensaje;

    public PanelRegistro(Asignacion asignacion, VentanaPrincipal ventana) {
        this.asignacion = asignacion;
        this.ventana = ventana;

        txtId = new JTextField(20);
        txtNombre = new JTextField(20);
        txtPuntaje = new JTextField(20);
        btnRegistrar = new JButton("Registrar");
        lblMensaje = new JLabel(" ");

        setLayout(new GridBagLayout());
        setBorder(BorderFactory.createEmptyBorder(24, 24, 24, 24));
        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(6, 6, 6, 6);
        c.anchor = GridBagConstraints.WEST;

        JLabel titulo = new JLabel("Registrar estudiante");
        titulo.setFont(titulo.getFont().deriveFont(java.awt.Font.BOLD, 18f));
        c.gridx = 0; c.gridy = 0; c.gridwidth = 2;
        add(titulo, c);

        c.gridwidth = 1;
        agregarFila(c, 1, "ID:", txtId);
        agregarFila(c, 2, "Nombre completo:", txtNombre);
        agregarFila(c, 3, "Puntaje:", txtPuntaje);

        c.gridx = 1; c.gridy = 4; c.fill = GridBagConstraints.NONE;
        add(btnRegistrar, c);

        c.gridx = 0; c.gridy = 5; c.gridwidth = 2;
        add(lblMensaje, c);

        // Empuja el formulario hacia arriba
        c.gridy = 6; c.weighty = 1.0;
        add(new JPanel(), c);

        btnRegistrar.addActionListener(e -> alRegistrar());
        txtPuntaje.addActionListener(e -> alRegistrar()); // Enter en el último campo
    }

    private void agregarFila(GridBagConstraints c, int fila, String etiqueta, JTextField campo) {
        c.gridx = 0; c.gridy = fila; c.fill = GridBagConstraints.NONE;
        add(new JLabel(etiqueta), c);
        c.gridx = 1; c.fill = GridBagConstraints.HORIZONTAL;
        add(campo, c);
    }

    private void alRegistrar() {
        String id = txtId.getText().trim();
        String nombre = txtNombre.getText().trim();
        String textoPuntaje = txtPuntaje.getText().trim();

        if (id.isEmpty() || nombre.isEmpty()) {
            JOptionPane.showMessageDialog(this, "El ID y el nombre no pueden estar vacíos.",
                    "Datos incompletos", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int puntaje;
        try {
            puntaje = Integer.parseInt(textoPuntaje);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "El puntaje debe ser un número entero.",
                    "Puntaje inválido", JOptionPane.WARNING_MESSAGE);
            txtPuntaje.requestFocusInWindow();
            txtPuntaje.selectAll();
            return;
        }

        if (!asignacion.registrar(id, nombre, puntaje)) {
            JOptionPane.showMessageDialog(this, "ID duplicado: ya existe un estudiante con el ID \"" + id + "\".",
                    "ID duplicado", JOptionPane.ERROR_MESSAGE);
            txtId.requestFocusInWindow();
            txtId.selectAll();
            return;
        }

        lblMensaje.setForeground(new Color(0x1B7F3B));
        lblMensaje.setText("Registrado: " + nombre + " (ID " + id + ", puntaje " + puntaje + ")");
        limpiarCampos();
        ventana.refrescarTodo();
    }

    private void limpiarCampos() {
        txtId.setText("");
        txtNombre.setText("");
        txtPuntaje.setText("");
        txtId.requestFocusInWindow();
    }
}