import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.DefaultComboBoxModel;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.WindowConstants;
import javax.swing.table.DefaultTableModel;

public class FrmDevuelta extends JFrame {

    // Variables globales o vbles de clase
    private int[] denominaciones = new int[] { 100000, 50000, 20000, 10000, 5000, 2000, 1000, 500, 200, 100, 50 };
    private int[] existencias = new int[denominaciones.length];
    private String[] encabezados = new String[] {"Cantidad", "Presentacion", "Denominacion"};
    private JComboBox cmbDenominacion;
    private JTextField txtExistencia;
    private JTextField txtDevuelta;

    // metodo constructor
    public FrmDevuelta() {

        setTitle("Cálculo devuelta");
        setSize(500, 400);
        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        setLayout(null); // anula diseño predeterminado

        JLabel lblDenominacion = new JLabel("Denominacion"); // Declarar
        lblDenominacion.setBounds(130, 10, 100, 25); // Ubicar
        getContentPane().add(lblDenominacion); // Agregar al frame

        cmbDenominacion = new JComboBox(); // Declarar
        cmbDenominacion.setBounds(220, 10, 100, 25); // Ubicar
        getContentPane().add(cmbDenominacion); // Agregar al panel

        // Pasar las denominaciones de enteros a string, casi todo lo que aparece en la
        // interfaz son textos.
        String[] strDenominaciones = new String[denominaciones.length];
        for (int i = 0; i < denominaciones.length; i++) {
            strDenominaciones[i] = String.valueOf(denominaciones[i]);
        }

        // Asignar el modelo de datos a la lista desplegable
        cmbDenominacion.setModel(new DefaultComboBoxModel(strDenominaciones));

        JButton btnActualizarExistencia = new JButton("Actualizar Existencia");
        btnActualizarExistencia.setBounds(30, 40, 180, 25);
        getContentPane().add(btnActualizarExistencia);

        // Caja de texto del boton
        txtExistencia = new JTextField();
        txtExistencia.setBounds(220, 40, 100, 25);
        getContentPane().add(txtExistencia);


        // Eventos para las lecturas de las existencias

        // 1. Que cuando cambio el valor de la lista desplegable, actalice la
        // existencia.
        cmbDenominacion.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {
                consultarActualExistencia();
            }
        });

        // 2do evento para actualizar existencia
        btnActualizarExistencia.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {
                actualizarExistencia();
            }

        });

        JLabel lblDevuelta = new JLabel("Valor de devolver: "); // Declarar
        lblDevuelta.setBounds(107, 70, 150, 25); // Ubicar
        getContentPane().add(lblDevuelta); // Agregar al frame

        txtDevuelta = new JTextField();
        txtDevuelta.setBounds(220, 70, 100, 25);
        getContentPane().add(txtDevuelta);

        JButton btnDevuelta = new JButton("Calcular devuelta");
        btnDevuelta.setBounds(30, 130, 150, 25);
        getContentPane().add(btnDevuelta);

        JTable tblDevuelta = new JTable();
        JScrollPane spDevuelta = new JScrollPane(tblDevuelta);
        spDevuelta.setBounds(30, 160, 430, 180);
        getContentPane().add(spDevuelta);

        DefaultTableModel dtmDevuelta = new DefaultTableModel(null, encabezados);
        tblDevuelta.setModel(dtmDevuelta);

    }

    private void consultarActualExistencia() {
        int existencia = existencias[cmbDenominacion.getSelectedIndex()];
        txtExistencia.setText(String.valueOf(existencia));

    }

    private void actualizarExistencia() {
        existencias[cmbDenominacion.getSelectedIndex()] = Integer.parseInt(txtExistencia.getText());
    }

}
