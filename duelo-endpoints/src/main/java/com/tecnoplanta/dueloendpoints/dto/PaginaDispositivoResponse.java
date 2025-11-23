package com.tecnoplanta.dueloendpoints.dto;
import java.util.List;

public class PaginaDispositivoResponse {

    private int paginaActual;
    private int tamanioPagina;
    private long totalElementos;
    private int totalPaginas;
    private List<?> contenido;

    public PaginaDispositivoResponse(int paginaActual,
                                     int tamanioPagina,
                                     long totalElementos,
                                     int totalPaginas,
                                     List<?> contenido) {
        this.paginaActual = paginaActual;
        this.tamanioPagina = tamanioPagina;
        this.totalElementos = totalElementos;
        this.totalPaginas = totalPaginas;
        this.contenido = contenido;
    }

    public int getPaginaActual() {
        return paginaActual;
    }

    public void setPaginaActual(int paginaActual) {
        this.paginaActual = paginaActual;
    }

    public int getTamanioPagina() {
        return tamanioPagina;
    }

    public void setTamanioPagina(int tamanioPagina) {
        this.tamanioPagina = tamanioPagina;
    }

    public long getTotalElementos() {
        return totalElementos;
    }

    public void setTotalElementos(long totalElementos) {
        this.totalElementos = totalElementos;
    }

    public int getTotalPaginas() {
        return totalPaginas;
    }

    public void setTotalPaginas(int totalPaginas) {
        this.totalPaginas = totalPaginas;
    }

    public List<?> getContenido() {
        return contenido;
    }

    public void setContenido(List<?> contenido) {
        this.contenido = contenido;
    }
}