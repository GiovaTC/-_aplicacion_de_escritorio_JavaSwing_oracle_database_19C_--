package com.oracle.desktop.dao;

import com.oracle.desktop.conexion.ConexionOracle;
import com.oracle.desktop.modelo.Cliente;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ClienteDAO {

    public void insertar(Cliente cliente) throws SQLException
    {
        String sql = """
                INSERT INTO CLIENTES_X (IDENTIFICACION, NOMBRE, APELLIDO, CORREO, TELEFONO, DIRECCION)
                VALUES (?, ?, ?, ?, ?, ?)
                """;

        try (Connection cn = ConexionOracle.obtenerConexion();
            PreparedStatement ps = cn.prepareStatement(sql))
        {
            asignarParametros(ps, cliente);
            ps.executeUpdate();
        }
    }

    public List<Cliente> listar() throws SQLException
    {
        String sql = """
                SELECT ID, IDENTIFICACION, MOMBRE, APELLIDO, CORREO, TELEFONO, DIRECCION
                FROM CLIENTES_X ORDER BY ID
                """;

        List<Cliente> clientes = new ArrayList<>();

        try (Connection cn = ConexionOracle.obtenerConexion();
        PreparedStatement ps = cn.prepareStatement(sql);
        ResultSet rs = ps.executeQuery())
        {
            while (rs.next())
            {
                clientes.add(mapearCliente(rs));
            }
        }
        return clientes;
    }

    public void actualizar(Cliente cliente) throws SQLException
    {
        String sql = """
                UPDATE CLIENTES_X
                SET IDENTIFICACION = ?, NOMBRE = ?, APELLIDO = ?, CORREO = ?, TELEFONO = ?, DIRECCION = ?
                WHERE ID = ?
                """;

        try (Connection cn = ConexionOracle.obtenerConexion();
             PreparedStatement ps = cn.prepareStatement(sql)) {

            asignarParametros(ps, cliente);
            ps.setInt(7, cliente.getId());

            int filas = ps.executeUpdate();
            if (filas == 0) {
                throw new SQLException("No existe un cliente con ese ID.");
            }
        }
    }

    public void eliminar(int id) throws SQLException
    {
        String sql = "DELETE FROM CLIENTES_X WHERE ID = ?";

        try (Connection cn = ConexionOracle.obtenerConexion();
             PreparedStatement ps = cn.prepareStatement(sql))
        {
            ps.setInt(1, id);
            int filas = ps.executeUpdate();

            if (filas == 0)
            {
                throw new SQLException("NO existe un cliente con ese ID!");
            }
        }
    }

    private void asignarParametros(PreparedStatement ps, Cliente cliente) throws SQLException
    {
        ps.setString(1, cliente.getIdentificacion());
        ps.setString(2, cliente.getNombre());
        ps.setString(3, cliente.getApellido());
        ps.setString(4, cliente.getCorreo());
        ps.setString(5, cliente.getTelefono());
        ps.setString(6, cliente.getDireccion());
    }

    private Cliente mapearCliente(ResultSet rs) throws SQLException
    {
        return new Cliente(
                rs.getInt("ID"),
                rs.getString("IDENTIFICACION"),
                rs.getString("NOMBRE"),
                rs.getString("APELLIDO"),
                rs.getString("CORREO"),
                rs.getString("TELEFONO"),
                rs.getString("DIRECCION")
        );
    }
}
