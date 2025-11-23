package com.tecnoplanta.dueloendpoints.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "dispositivos")
public class Dispositivo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre;

    @Column(name = "numero_serie")
    private String numeroSerie;

    private String estado;
    private String ubicacion;

    @Column(name = "codigo_planta")
    private String codigoPlanta;

    @Column(name = "version_firmware")
    private String versionFirmware;

    @Column(name = "fecha_instalacion")
    private LocalDateTime fechaInstalacion;

    @Column(name = "ultima_lectura")
    private LocalDateTime ultimaLectura;

    private String criticidad;

    // ===== Getters y Setters =====

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getNumeroSerie() {
        return numeroSerie;
    }

    public void setNumeroSerie(String numeroSerie) {
        this.numeroSerie = numeroSerie;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getUbicacion() {
        return ubicacion;
    }

    public void setUbicacion(String ubicacion) {
        this.ubicacion = ubicacion;
    }

    public String getCodigoPlanta() {
        return codigoPlanta;
    }

    public void setCodigoPlanta(String codigoPlanta) {
        this.codigoPlanta = codigoPlanta;
    }

    public String getVersionFirmware() {
        return versionFirmware;
    }

    public void setVersionFirmware(String versionFirmware) {
        this.versionFirmware = versionFirmware;
    }

    public LocalDateTime getFechaInstalacion() {
        return fechaInstalacion;
    }

    public void setFechaInstalacion(LocalDateTime fechaInstalacion) {
        this.fechaInstalacion = fechaInstalacion;
    }

    public LocalDateTime getUltimaLectura() {
        return ultimaLectura;
    }

    public void setUltimaLectura(LocalDateTime ultimaLectura) {
        this.ultimaLectura = ultimaLectura;
    }

    public String getCriticidad() {
        return criticidad;
    }

    public void setCriticidad(String criticidad) {
        this.criticidad = criticidad;
    }
}