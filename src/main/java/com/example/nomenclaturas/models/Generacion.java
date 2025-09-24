package com.example.nomenclaturas.models;

public class Generacion {
    private int idGeneracion;
    private String nombreGeneracion;
    private String mes;
    private int anio;

    public int getIdGeneracion() { return idGeneracion; }
    public void setIdGeneracion(int idGeneracion) { this.idGeneracion = idGeneracion; }

    public String getNombreGeneracion() { return nombreGeneracion; }
    public void setNombreGeneracion(String nombreGeneracion) { this.nombreGeneracion = nombreGeneracion; }

    public String getMes() { return mes; }
    public void setMes(String mes) { this.mes = mes; }

    public int getAnio() { return anio; }
    public void setAnio(int anio) { this.anio = anio; }
}
