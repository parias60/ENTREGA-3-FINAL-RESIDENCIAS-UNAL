package vista;

import java.awt.FlowLayout;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import estructuras.ArregloDinamico;
import logica.Asignacion;
import modelos.Estudiante;

/**
 * Reconfiguración de cupos y ejecución de rondas de asignación.
 */
public class PanelAsignacion extends JPanel {

    private Asignacion asignacion;
    private VentanaPrincipal ventana;
    private JTextField txtCupos;
    private JButton btnConfigurarCupos, btnEjecutarRonda;
    private JLabel lblCuposDisponibles;

    public PanelAsignacion(Asignacion asignacion, VentanaPrincipal ventana) {
        this.asignacion = asignacion;
        this.ventana = ventana;

        txtCupos = new JTextField(8);
        btnConfigurarCupos = new JButton("Configurar cupos");
        btnEjecutarRonda = new JButton("Ejecutar ronda");
        lblCuposDisponibles = new JLabel();

        setLayout(new java.awt.BorderLayout());
        setBorder(BorderFactory.createEmptyBorder(24, 24, 24, 24));

        JPanel contenido = new JPanel();
        contenido.setLayout(new javax.swing.BoxLayout(contenido, javax.swing.BoxLayout.Y_AXIS));

        JLabel titulo = new JLabel("Asignación de cupos");
        titulo.setFont(titulo.getFont().deriveFont(java.awt.Font.BOLD, 18f));
        JPanel filaTitulo = new JPanel(new FlowLayout(FlowLayout.LEFT));
        filaTitulo.add(titulo);

        JPanel filaCupos = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 4));
        filaCupos.add(new JLabel("Total de cupos:"));
        filaCupos.add(txtCupos);
        filaCupos.add(btnConfigurarCupos);

        JPanel filaEstado = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 4));
        filaEstado.add(lblCuposDisponibles);

        JPanel filaRonda = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 4));
        filaRonda.add(btnEjecutarRonda);

        contenido.add(filaTitulo);
        contenido.add(filaCupos);
        contenido.add(filaEstado);
        contenido.add(filaRonda);
        add(contenido, java.awt.BorderLayout.NORTH);

        btnConfigurarCupos.addActionListener(e -> alConfigurarCupos());
        txtCupos.addActionListener(e -> alConfigurarCupos());
        btnEjecutarRonda.addActionListener(e -> alEjecutarRonda());

        actualizarEtiquetaCupos();
    }

    private void alConfigurarCupos() {
        int cupos;
        try {
            cupos = Integer.parseInt(txtCupos.getText().trim());
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Los cupos deben ser un número entero.",
                    "Cupos inválidos", JOptionPane.WARNING_MESSAGE);
            return;
        }
        if (cupos < 0) {
            JOptionPane.showMessageDialog(this, "Los cupos no pueden ser negativos.",
                    "Cupos inválidos", JOptionPane.WARNING_MESSAGE);
            return;
        }
        asignacion.configurarCupos(cupos);
        txtCupos.setText("");
        ventana.refrescarTodo();
    }

    private void alEjecutarRonda() {
        int cuposAntes = asignacion.getCuposDisponibles();
        ArregloDinamico<Estudiante> asignados = asignacion.ejecutarRonda();
        int sinCupo = asignacion.listarSinCupo().tamano();

        StringBuilder resumen = new StringBuilder();
        resumen.append("Cupos disponibles al iniciar: ").append(cuposAntes).append('\n');
        resumen.append("Estudiantes asignados en esta ronda: ").append(asignados.tamano()).append('\n');
        resumen.append("Estudiantes que siguen sin cupo: ").append(sinCupo).append('\n');
        resumen.append("Cupos restantes: ").append(asignacion.getCuposDisponibles());

        int mostrar = Math.min(asignados.tamano(), 10);
        if (mostrar > 0) {
            resumen.append("\n\nAsignados (menor puntaje primero):");
            for (int i = 0; i < mostrar; i++) {
                Estudiante e = asignados.obtener(i);
                resumen.append("\n  ").append(i + 1).append(". ").append(e.getId())
                        .append(" - ").append(e.getNombre())
                        .append(" (").append(e.getPuntaje()).append(")");
            }
            if (asignados.tamano() > mostrar) {
                resumen.append("\n  ... y ").append(asignados.tamano() - mostrar).append(" más");
            }
        }

        JOptionPane.showMessageDialog(this, resumen.toString(),
                "Resumen de la ronda", JOptionPane.INFORMATION_MESSAGE);
        ventana.refrescarTodo();
    }

    /** Vuelve a leer los cupos disponibles de Asignacion y los muestra. */
    public void actualizarEtiquetaCupos() {
        lblCuposDisponibles.setText("Cupos disponibles: " + asignacion.getCuposDisponibles());
    }
}