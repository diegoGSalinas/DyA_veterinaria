package Capa_Persistencia.Entidades;

import java.time.LocalDate;

public class Mascota {

    private int idMascota;
    private String nombre;
    private String especie;
    private String raza;
    private LocalDate fechaNacimiento;
    private String sexo;
    private double peso;
    private String propietario;
    private String historial;

    public Mascota(int idMascota, String nombre, String especie, String raza, LocalDate fechaNacimiento,
            String sexo, double peso, String propietario, String historial) {
        this.idMascota = idMascota;
        this.nombre = nombre;
        this.especie = especie;
        this.raza = raza;
        this.fechaNacimiento = fechaNacimiento;
        this.sexo = sexo;
        this.peso = peso;
        this.propietario = propietario;
        this.historial = historial;
    }

    public Mascota() {
    }

    public int getIdMascota() {
        return idMascota;
    }

    public String getNombre() {
        return nombre;
    }

    public String getEspecie() {
        return especie;
    }

    public String getRaza() {
        return raza;
    }

    public LocalDate getFechaNacimiento() {
        return fechaNacimiento;
    }

    public String getSexo() {
        return sexo;
    }

    public double getPeso() {
        return peso;
    }

    public String getPropietario() {
        return propietario;
    }

    public String getHistorial() {
        return historial;
    }

    public void setIdMascota(int idMascota) {
        this.idMascota = idMascota;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setEspecie(String especie) {
        this.especie = especie;
    }

    public void setRaza(String raza) {
        this.raza = raza;
    }

    public void setFechaNacimiento(LocalDate fechaNacimiento) {
        this.fechaNacimiento = fechaNacimiento;
    }

    public void setSexo(String sexo) {
        this.sexo = sexo;
    }

    public void setPeso(double peso) {
        this.peso = peso;
    }

    public void setPropietario(String propietario) {
        this.propietario = propietario;
    }

    public void setHistorial(String historial) {
        this.historial = historial;
    }

}
