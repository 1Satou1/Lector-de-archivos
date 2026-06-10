package Vista;

/**
 *
 * @author Miguel
 */
import javax.swing.*;
import java.awt.*;
import javax.swing.table.DefaultTableModel;

public class clsPersona {

    private JFrame frame;
    private JTable table;
    private DefaultTableModel tableMode1;

//se crea constructor de la clade de persona
    public clsPersona(JFrame frame, JTable table, DefaultTableModel tableMode1) {
        this.frame = frame;
        this.table = table;
        this.tableMode1 = tableMode1;
    }

// Metodo para inicializar la interfaz grafica
    private void initialize() {
        // se crea el marco de la ventana principal
        frame = new JFrame();
        //establecer el titulo del marco
        frame.setTitle("Formulario Empleados");
        //establecer el tamaño del marco
        frame.setSize(600,400);
        //se establece la operacion por defecto cuando se cierra el marco
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

    }

}
