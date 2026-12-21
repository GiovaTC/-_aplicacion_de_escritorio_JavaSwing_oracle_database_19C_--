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


    private void validar(Cliente cliente) {
    }
}
