package com.example.nomenclaturas.models;

public class Nomenclatura {
    private int idNomenclatura;
    private String nombre;
    private double calificacion;
    private int idGeneracion;

    public int getIdNomenclatura() { return idNomenclatura; }
    public void setIdNomenclatura(int idNomenclatura) { this.idNomenclatura = idNomenclatura; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public double getCalificacion() { return calificacion; }
    public void setCalificacion(double calificacion) { this.calificacion = calificacion; }

    public int getIdGeneracion() { return idGeneracion; }
    public void setIdGeneracion(int idGeneracion) { this.idGeneracion = idGeneracion; }
}
