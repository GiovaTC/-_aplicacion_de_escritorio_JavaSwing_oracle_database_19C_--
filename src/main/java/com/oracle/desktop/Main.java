package com.oracle.desktop;

import com.oracle.desktop.conexion.ConexionOracle;
import com.oracle.desktop.vista.FormularioCliente;

import javax.swing.*;

public class Main {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            if (!ConexionOracle.probarConexion())
            {
                JOptionPane.showMessageDialog(null,
                        "NO se pudo establecer conexion con oracle 19c.\n"
                + "verifica el servicio, puerto, usuario y contraseña!","error de conexion",
                        JOptionPane.ERROR_MESSAGE
                );
                return;
            }

            new FormularioCliente().setVisible(true);
        });
    }   
}