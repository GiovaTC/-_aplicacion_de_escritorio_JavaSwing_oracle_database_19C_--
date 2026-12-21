package com.oracle.desktop.modelo;

public class Cliente {

    private int id;
    private String identificacion;
    private String nombre;
    private String apellido;
    private String correo;
    private String telefono;
    private String direccion;

    public Cliente()
    {
        // vacio!
    }

    public Cliente(int id, String identificacion, String nombre, String apellido, String correo, String telefono, String direccion)
    {
        this.id = id;
        this.identificacion = identificacion;
        this.nombre = nombre;
        this.apellido = apellido;
        this.correo = correo;
        this.telefono = telefono;
        this.direccion = direccion;
    }   
}
