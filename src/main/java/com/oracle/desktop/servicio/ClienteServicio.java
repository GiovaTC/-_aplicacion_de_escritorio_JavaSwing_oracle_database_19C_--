package com.oracle.desktop.servicio;

import com.oracle.desktop.dao.ClienteDAO;
import com.oracle.desktop.modelo.Cliente;

import  java.sql.SQLException;
import java.util.List;

public class ClienteServicio
{
    private final ClienteDAO clienteDAO = new ClienteDAO();

    public void registrar(Cliente cliente) throws SQLException
    {
        validar(cliente);
        clienteDAO.insertar(cliente);
    }

    public List<Cliente> consultarTodos() throws SQLException
    {
        return clienteDAO.listar();
    }

    public void actualizar(Cliente cliente) throws SQLException
    {
        if (cliente.getId() <= 0)
        {
            throw new IllegalArgumentException("SELECCION un registro valido!");
        }
        validar(cliente);
        clienteDAO.actualizar(cliente);
    }

    public void eliminar(int id) throws SQLException
    {
        if (id <= 0)
        {
            throw  new IllegalArgumentException("ID de cliente no valido");
        }
        clienteDAO.eliminar(id);
    }

    private void validar(Cliente cliente)
    {
        if (cliente.getIdentificacion() == null || cliente.getIdentificacion().isBlank())
        {
            throw new IllegalArgumentException("La identificacion es obligatoria!");
        }
        if (cliente.getNombre() == null || cliente.getNombre().isBlank())
        {
            throw  new IllegalArgumentException("El nombre es obligatorio!");
        }
        if (cliente.getApellido() == null || cliente.getApellido().isBlank())
        {
            throw  new IllegalArgumentException("El apellido es obligatorio!");
        }

        String correo = cliente.getCorreo();
        if (correo != null && !correo.isBlank() && !correo.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$"))
        {
            throw  new IllegalArgumentException("El correo electronico no es valido");
        }
    }
}   
