package com.oracle.desktop.vista;

import com.oracle.desktop.modelo.Cliente;
import com.oracle.desktop.servicio.ClienteServicio;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.SQLException;
import java.util.List;

public class FormularioCliente extends JFrame
{
    private final ClienteServicio servicio = new ClienteServicio();

    private final JTextField txtId = new JTextField();
    private final JTextField txtIdentificacion = new JTextField();
    private final JTextField txtNombre = new JTextField();
    private final JTextField txtApellido = new JTextField();
    private final JTextField txtCorreo = new JTextField();
    private final JTextField txtTelefono = new JTextField();
    private final JTextField txtDireccion = new JTextField();

    private final DefaultTableModel modeloTabla = new DefaultTableModel(
            new String[]{"ID", "Identificación", "Nombre", "Apellido",
                    "Correo", "Teléfono", "Dirección"}, 0) {
        @Override
        public boolean isCellEditable(int row, int column) {
            return false;
        }
    };

    private final JTable tabla = new JTable(modeloTabla);

    public FormularioCliente() {
        configurarVentana();
        construirInterfaz();
        cargarClientes();
    }

    private void configurarVentana() {
        setTitle("Sistema de gestión de clientes - Oracle 19c");
        setSize(1050, 650);
        setMinimumSize(new Dimension(850, 550));
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    private void construirInterfaz() {
        JPanel principal = new JPanel(new BorderLayout(10, 10));
        principal.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        JLabel titulo = new JLabel("FORMULARIO DE REGISTRO DE CLIENTES");
        titulo.setFont(new Font("Arial", Font.BOLD, 21));
        titulo.setHorizontalAlignment(SwingConstants.CENTER);
        principal.add(titulo, BorderLayout.NORTH);

        JPanel centro = new JPanel(new BorderLayout(10, 10));
        centro.add(crearPanelFormulario(), BorderLayout.NORTH);

        tabla.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tabla.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);
        tabla.getSelectionModel().addListSelectionListener(event -> {
            if (!event.getValueIsAdjusting() && tabla.getSelectedRow() >= 0) {
                cargarSeleccionEnFormulario();
            }
        });

        centro.add(new JScrollPane(tabla), BorderLayout.CENTER);
        principal.add(centro, BorderLayout.CENTER);

        JLabel pie = new JLabel("Conectado mediante JDBC a Oracle Database 19c");
        pie.setHorizontalAlignment(SwingConstants.CENTER);
        principal.add(pie, BorderLayout.SOUTH);

        setContentPane(principal);
    }

    private JPanel crearPanelFormulario() {
        JPanel panel = new JPanel(new GridLayout(0, 4, 8, 8));
        panel.setBorder(BorderFactory.createTitledBorder("Datos del cliente"));

        txtId.setEditable(false);

        agregarCampo(panel, "ID:", txtId);
        agregarCampo(panel, "Identificación:", txtIdentificacion);
        agregarCampo(panel, "Nombre:", txtNombre);
        agregarCampo(panel, "Apellido:", txtApellido);
        agregarCampo(panel, "Correo:", txtCorreo);
        agregarCampo(panel, "Teléfono:", txtTelefono);
        agregarCampo(panel, "Dirección:", txtDireccion);

        JButton btnGuardar = new JButton("Guardar");
        JButton btnConsultar = new JButton("Consultar");
        JButton btnActualizar = new JButton("Actualizar");
        JButton btnEliminar = new JButton("Eliminar");
        JButton btnLimpiar = new JButton("Limpiar");

        btnGuardar.addActionListener(e -> guardar());
        btnConsultar.addActionListener(e -> cargarClientes());
        btnActualizar.addActionListener(e -> actualizar());
        btnEliminar.addActionListener(e -> eliminar());
        btnLimpiar.addActionListener(e -> limpiarFormulario());

        panel.add(btnGuardar);
        panel.add(btnConsultar);
        panel.add(btnActualizar);
        panel.add(btnEliminar);
        panel.add(btnLimpiar);

        return panel;
    }

    private void agregarCampo(JPanel panel, String etiqueta, JTextField campo) {
        panel.add(new JLabel(etiqueta));
        panel.add(campo);
    }

    private Cliente obtenerClienteFormulario() {
        return new Cliente(
                0,
                txtIdentificacion.getText().trim(),
                txtNombre.getText().trim(),
                txtApellido.getText().trim(),
                txtCorreo.getText().trim(),
                txtTelefono.getText().trim(),
                txtDireccion.getText().trim()
        );
    }

    private void guardar() {
        try {
            servicio.registrar(obtenerClienteFormulario());
            mostrarMensaje("Cliente registrado correctamente.");
            limpiarFormulario();
            cargarClientes();
        } catch (IllegalArgumentException | SQLException ex) {
            mostrarError(ex.getMessage());
        }
    }

    private void cargarClientes() {
        try {
            List<Cliente> clientes = servicio.consultarTodos();
            modeloTabla.setRowCount(0);

            for (Cliente c : clientes) {
                modeloTabla.addRow(new Object[]{
                        c.getId(), c.getIdentificacion(), c.getNombre(),
                        c.getApellido(), c.getCorreo(), c.getTelefono(),
                        c.getDireccion()
                });
            }
        } catch (SQLException ex) {
            mostrarError("No fue posible consultar Oracle: " + ex.getMessage());
        }
    }

    private void actualizar() {
        try {
            if (txtId.getText().isBlank()) {
                throw new IllegalArgumentException(
                        "Selecciona un cliente de la tabla para actualizarlo.");
            }

            Cliente cliente = obtenerClienteFormulario();
            cliente.setId(Integer.parseInt(txtId.getText()));

            servicio.actualizar(cliente);
            mostrarMensaje("Cliente actualizado correctamente.");
            limpiarFormulario();
            cargarClientes();
        } catch (IllegalArgumentException | SQLException ex) {
            mostrarError(ex.getMessage());
        }
    }

    private void eliminar() {
        try {
            if (txtId.getText().isBlank()) {
                throw new IllegalArgumentException(
                        "Selecciona un cliente de la tabla para eliminarlo.");
            }

            int confirmacion = JOptionPane.showConfirmDialog(
                    this,
                    "¿Deseas eliminar el cliente seleccionado?",
                    "Confirmar eliminación",
                    JOptionPane.YES_NO_OPTION
            );

            if (confirmacion == JOptionPane.YES_OPTION) {
                servicio.eliminar(Integer.parseInt(txtId.getText()));
                mostrarMensaje("Cliente eliminado correctamente.");
                limpiarFormulario();
                cargarClientes();
            }
        } catch (IllegalArgumentException | SQLException ex) {
            mostrarError(ex.getMessage());
        }
    }

    private void cargarSeleccionEnFormulario() {
        int fila = tabla.getSelectedRow();
        if (fila < 0) return;

        txtId.setText(String.valueOf(modeloTabla.getValueAt(fila, 0)));
        txtIdentificacion.setText(valorCelda(fila, 1));
        txtNombre.setText(valorCelda(fila, 2));
        txtApellido.setText(valorCelda(fila, 3));
        txtCorreo.setText(valorCelda(fila, 4));
        txtTelefono.setText(valorCelda(fila, 5));
        txtDireccion.setText(valorCelda(fila, 6));
    }

    private String valorCelda(int fila, int columna) {
        Object valor = modeloTabla.getValueAt(fila, columna);
        return valor == null ? "" : valor.toString();
    }

    private void limpiarFormulario() {
        txtId.setText("");
        txtIdentificacion.setText("");
        txtNombre.setText("");
        txtApellido.setText("");
        txtCorreo.setText("");
        txtTelefono.setText("");
        txtDireccion.setText("");
        tabla.clearSelection();
        txtIdentificacion.requestFocus();
    }

    private void mostrarMensaje(String mensaje) {
        JOptionPane.showMessageDialog(this, mensaje,
                "Información", JOptionPane.INFORMATION_MESSAGE);
    }

    private void mostrarError(String mensaje) {
        JOptionPane.showMessageDialog(this, mensaje,
                "Error", JOptionPane.ERROR_MESSAGE);
    }   
}
