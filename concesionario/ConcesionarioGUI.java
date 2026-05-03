import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

public class ConcesionarioGUI extends JFrame {

    private JComboBox<String> comboVehiculos;
    private JTextField txtNombre, txtApellido, txtDocumento, txtMonto;
    private JTextArea areaResultado;

    private ArrayList<Vehiculo> listaVehiculos;

    public ConcesionarioGUI() {
        setTitle("🚗 Concesionario de Vehículos");
        setSize(600, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null); // centrar ventana
        setLayout(new BorderLayout(10, 10));

        listaVehiculos = new ArrayList<>();

        // 🔥 10 VEHÍCULOS
        listaVehiculos.add(new Auto("A001", "Toyota", 2020, 30000));
        listaVehiculos.add(new Auto("A002", "Mazda", 2021, 20000));
        listaVehiculos.add(new Auto("A003", "Chevrolet", 2019, 40000));

        listaVehiculos.add(new Camioneta("C001", "Ford", 2022, 15000));
        listaVehiculos.add(new Camioneta("C002", "Nissan", 2023, 10000));
        listaVehiculos.add(new Camioneta("C003", "Toyota", 2021, 25000));

        listaVehiculos.add(new Motocicleta("M001", "Yamaha", 2020, 8000));
        listaVehiculos.add(new Motocicleta("M002", "Honda", 2022, 5000));
        listaVehiculos.add(new Motocicleta("M003", "Suzuki", 2021, 7000));
        listaVehiculos.add(new Motocicleta("M004", "AKT", 2023, 2000));

        // ===== PANEL SUPERIOR (TÍTULO) =====
        JLabel titulo = new JLabel("Sistema de Ventas", JLabel.CENTER);
        titulo.setFont(new Font("Arial", Font.BOLD, 20));
        add(titulo, BorderLayout.NORTH);

        // ===== PANEL CENTRAL (FORMULARIO) =====
        JPanel panelFormulario = new JPanel(new GridLayout(6, 2, 10, 10));
        panelFormulario.setBorder(BorderFactory.createTitledBorder("Datos de la venta"));

        comboVehiculos = new JComboBox<>();
        for (Vehiculo v : listaVehiculos) {
            comboVehiculos.addItem(v.mostrarInfo());
        }

        txtNombre = new JTextField();
        txtApellido = new JTextField();
        txtDocumento = new JTextField();
        txtMonto = new JTextField();

        panelFormulario.add(new JLabel("Vehículo:"));
        panelFormulario.add(comboVehiculos);

        panelFormulario.add(new JLabel("Nombre:"));
        panelFormulario.add(txtNombre);

        panelFormulario.add(new JLabel("Apellido:"));
        panelFormulario.add(txtApellido);

        panelFormulario.add(new JLabel("Documento:"));
        panelFormulario.add(txtDocumento);

        panelFormulario.add(new JLabel("Monto:"));
        panelFormulario.add(txtMonto);

        JButton btnVender = new JButton("Registrar Venta");
        panelFormulario.add(new JLabel()); // espacio vacío
        panelFormulario.add(btnVender);

        add(panelFormulario, BorderLayout.CENTER);

        // ===== PANEL INFERIOR (RESULTADO) =====
        areaResultado = new JTextArea(8, 40);
        areaResultado.setEditable(false);
        areaResultado.setBorder(BorderFactory.createTitledBorder("Resultado"));

        add(new JScrollPane(areaResultado), BorderLayout.SOUTH);

        // ===== EVENTO BOTÓN =====
        btnVender.addActionListener(e -> {
            try {
                String nombre = txtNombre.getText();
                String apellido = txtApellido.getText();
                String documento = txtDocumento.getText();
                double monto = Double.parseDouble(txtMonto.getText());

                Vehiculo vehiculoSeleccionado = listaVehiculos.get(comboVehiculos.getSelectedIndex());

                areaResultado.setText(
                        "✅ VENTA REGISTRADA\n\n" +
                        "Cliente: " + nombre + " " + apellido + "\n" +
                        "Documento: " + documento + "\n" +
                        "Monto: $" + monto + "\n" +
                        "Vehículo: " + vehiculoSeleccionado.mostrarInfo()
                );

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "⚠️ Error en los datos", "Error", JOptionPane.ERROR_MESSAGE);
            }
        });
    }
}