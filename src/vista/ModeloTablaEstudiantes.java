package vista;

import javax.swing.table.AbstractTableModel;
import estructuras.ArregloDinamico;
import modelos.Estudiante;

/**
 * Modelo de tabla para mostrar colecciones de estudiantes en JTable.
 * Responsable: P5
 */
public class ModeloTablaEstudiantes extends AbstractTableModel {

    private ArregloDinamico<Estudiante> datos;
    private static final String[] NOMBRES_COLUMNAS = {"ID", "Nombre", "Puntaje"};

    public void setDatos(ArregloDinamico<Estudiante> datos) {
        this.datos = datos;
        fireTableDataChanged();
    }

    @Override
    public int getRowCount() {
        return datos == null ? 0 : datos.tamano();
    }

    @Override
    public int getColumnCount() {
        return NOMBRES_COLUMNAS.length;
    }

    @Override
    public String getColumnName(int columna) {
        return NOMBRES_COLUMNAS[columna];
    }

    @Override
    public Object getValueAt(int fila, int columna) {
        if (datos == null || fila < 0 || fila >= datos.tamano()) {
            return null;
        }
        Estudiante est = datos.obtener(fila);
        if (est == null) {
            return null;
        }
        return switch (columna) {
            case 0 -> est.getId();
            case 1 -> est.getNombre();
            case 2 -> est.getPuntaje();
            default -> null;
        };
    }
}