package com.umg.grupo5.carritocompras.dto;

public class AgregarProductoDTO {
    private Long carritoId;
    private Long productoId;
    private int cantidad;

    public AgregarProductoDTO() {}

    // Getters y Setters
    public Long getCarritoId() { return carritoId; }
    public void setCarritoId(Long carritoId) { this.carritoId = carritoId; }
    public Long getProductoId() { return productoId; }
    public void setProductoId(Long productoId) { this.productoId = productoId; }
    public int getCantidad() { return cantidad; }
    public void setCantidad(int cantidad) { this.cantidad = cantidad; }
}