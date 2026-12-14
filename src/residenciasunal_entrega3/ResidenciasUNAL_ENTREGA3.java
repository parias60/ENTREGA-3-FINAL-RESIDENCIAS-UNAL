package residenciasunal_entrega3;

import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;
import logica.Asignacion;
import vista.VentanaPrincipal;

/**
 * Punto de entrada: crea Asignacion, pide los cupos iniciales (con validación)
 * y abre la ventana principal.
 */
public class ResidenciasUNAL_ENTREGA3 {

    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ex) {
            // Si falla se usa el aspecto por defecto de Swing
        }

        Asignacion asignacion = new Asignacion();

        int cupos = pedirCupos();
        if (cupos < 0) {
            return; // el usuario canceló: se cierra el programa sin abrir la ventana
        }
        asignacion.configurarCupos(cupos);

        SwingUtilities.invokeLater(() -> new VentanaPrincipal(asignacion).setVisible(true));
    }

    /**
     * Pide los cupos en un JOptionPane hasta recibir un entero >= 0.
     * @return los cupos ingresados, o -1 si el usuario cancela.
     */
    private static int pedirCupos() {
        String mensaje = "Ingrese la cantidad de cupos disponibles(LUEGO PUEDE MODIFICAR LA CIRFRA):";
        while (true) {
            String entrada = JOptionPane.showInputDialog(null, mensaje,
                    "Residencias UNAL", JOptionPane.QUESTION_MESSAGE);
            if (entrada == null) {
                return -1;
            }
            try {
                int cupos = Integer.parseInt(entrada.trim());
                if (cupos >= 0) {
                    return cupos;
                }
                mensaje = "Los cupos no pueden ser negativos.\nIngrese la cantidad de cupos disponibles:";
            } catch (NumberFormatException ex) {
                mensaje = "\"" + entrada.trim() + "\" no es un número entero.\nIngrese la cantidad de cupos disponibles:";
            }
        }
    }
}
