package com.umg.grupo5.carritocompras.dto;

public class PagoRequest {
    private Long carritoId;
    private String metodoPago; // "TARJETA" o "EFECTIVO"
    
    // Datos para tarjeta
    private String nombreTitular;
    private String numeroTarjeta;
    
    // Datos para efectivo/transferencia
    private String numeroBoleta;

    // Getters y Setters
    public Long getCarritoId() { return carritoId; }
    public void setCarritoId(Long carritoId) { this.carritoId = carritoId; }

    public String getMetodoPago() { return metodoPago; }
    public void setMetodoPago(String metodoPago) { this.metodoPago = metodoPago; }

    public String getNombreTitular() { return nombreTitular; }
    public void setNombreTitular(String nombreTitular) { this.nombreTitular = nombreTitular; }

    public String getNumeroTarjeta() { return numeroTarjeta; }
    public void setNumeroTarjeta(String numeroTarjeta) { this.numeroTarjeta = numeroTarjeta; }

    public String getNumeroBoleta() { return numeroBoleta; }
    public void setNumeroBoleta(String numeroBoleta) { this.numeroBoleta = numeroBoleta; }
}