package bus;

import javax.swing.*;
import java.util.HashMap;
import java.util.Map;

public class Ventana {

    private JPanel panel1;
    private JButton comprarButton;
    private JTextField textField1; // Cédula
    private JTextField textField2; // Nombre del pasajero
    private JComboBox<String> comboBox1;   // Ruta
    private JTextField textField3; // Número de boletos
    private JTextArea textArea1;   // Detalle de compra

    private JLabel BolVenQG;
    private JLabel BolDispQG;
    private JLabel BolVenQC;
    private JLabel BolDispQC;
    private JLabel BolVenQL;
    private JLabel BolDispQL;
    private JLabel TotalRecaudado;

    private Bus bus = new Bus();

    private Map<String, Integer> boletosPorCedula = new HashMap<>();

    public Ventana() {
        cargarRutas();
        actualizarLabels();
        textArea1.setEditable(false);
        comprarButton.addActionListener(e -> realizarCompra());
    }

    private void cargarRutas() {
        comboBox1.removeAllItems();
        comboBox1.addItem("QUITO - GUAYAQUIL");
        comboBox1.addItem("QUITO - CUENCA");
        comboBox1.addItem("QUITO - LOJA");
    }

    private void realizarCompra() {
        String cedula = textField1.getText().trim();
        String nombre = textField2.getText().trim();
        String ruta = (String) comboBox1.getSelectedItem();
        String cantidadStr = textField3.getText().trim();

        if (cedula.isEmpty() || nombre.isEmpty() || cantidadStr.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Por favor, complete todos los campos.");
            return;
        }

        try {
            int cantidad = Integer.parseInt(cantidadStr);

            if (!bus.validarBoletos(cantidad)) {
                JOptionPane.showMessageDialog(null, "La cantidad de boletos debe estar entre 1 y 5.");
                return;
            }

            int compradosAnteriormente = boletosPorCedula.getOrDefault(cedula, 0);
            if (compradosAnteriormente + cantidad > 5) {
                JOptionPane.showMessageDialog(null, "El pasajero con cédula " + cedula +
                        " ya posee " + compradosAnteriormente + " boletos. No puede exceder los 5 boletos en total.");
                return;
            }

            if (!bus.hayEspacio(ruta, cantidad)) {
                JOptionPane.showMessageDialog(null, "No hay asientos disponibles suficientes en la ruta seleccionada.");
                return;
            }

            double total = bus.comprar(ruta, cantidad, nombre);

            boletosPorCedula.put(cedula, compradosAnteriormente + cantidad);
            textArea1.append(
                    "Ruta: " + ruta + ", " +
                            "Cantidad: " + cantidad + ", " +
                            "Pasajero: " + nombre + ", " +
                            "Precio Total: $" + String.format("%.2f", total) + "\n" +
                            "------------------------------------------\n"
            );

            actualizarLabels();
            limpiarCampos();
            JOptionPane.showMessageDialog(null, "Compra realizada con éxito.");

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Error: Ingrese un número válido en el campo de boletos.");
        }
    }

    private void actualizarLabels() {
        int vendidosQG = bus.getVendidos("QUITO - GUAYAQUIL");
        int vendidosQC = bus.getVendidos("QUITO - CUENCA");
        int vendidosQL = bus.getVendidos("QUITO - LOJA");

        BolVenQG.setText(String.valueOf(vendidosQG));
        BolVenQC.setText(String.valueOf(vendidosQC));
        BolVenQL.setText(String.valueOf(vendidosQL));

        BolDispQG.setText(String.valueOf(20 - vendidosQG));
        BolDispQC.setText(String.valueOf(20 - vendidosQC));
        BolDispQL.setText(String.valueOf(20 - vendidosQL));

        TotalRecaudado.setText("$" + String.format("%.2f", bus.getTotalRecaudado()));
    }

    private void limpiarCampos() {
        textField1.setText("");
        textField2.setText("");
        textField3.setText("");
        comboBox1.setSelectedIndex(0);
        textField1.requestFocus();
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Sistema de Venta de Boletos - Programación III");
        frame.setContentPane(new Ventana().panel1);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}