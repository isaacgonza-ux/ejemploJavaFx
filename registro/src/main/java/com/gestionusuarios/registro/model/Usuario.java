package com.gestionusuarios.registro.model;

public class Usuario {
    private int id, edad;
    private String nombre,apellido, telefono;
    private String rut,contrasena;
    private Plan plan;
    private String descrip;

    public Usuario(int id, int edad, String nombre, String telefono, String rut,String contrasena, String apellido, Plan plan, String descrip) {
        this.id = id;
        this.edad = edad;
        this.nombre = nombre;
        this.telefono = telefono;
        this.rut = rut;
        this.contrasena = contrasena;
        this.apellido = apellido;
        this.plan = plan;
        this.descrip = descrip;
    }

    public Usuario() {
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getRut() {
        return rut;
    }

    public void setRut(String rut) {
        this.rut = rut;
    }

    public String getContrasena(){
        return contrasena;
    }

    public void setContrasena(String contrasena){
        this.contrasena = contrasena;
    }

    public Plan getPlan() {
        return plan;
    }

    public void setPlan(Plan plan) {
        this.plan = plan;
    }

    public String getDescrip() {
        return descrip;
    }

    public void setDescrip(String descrip) {
        this.descrip = descrip;
    }

    @Override
    public String toString() {
        return "Usuario{" +
                "id=" + id +
                ", edad=" + edad +
                ", nombre='" + nombre + '\'' +
                ", apellido='" + apellido + '\'' +
                ", telefono='" + telefono + '\'' +
                ", rut='" + rut + '\'' +
                ", plan=" + plan +
                ", descrip='" + descrip + '\'' +
                '}';
    }
}
