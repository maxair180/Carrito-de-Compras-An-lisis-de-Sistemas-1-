package com.umg.grupo5.carritocompras.dto;

import java.util.List;

public class CarritoDTO {
    private Long id;
    private List<ItemCarritoDTO> items;
    private double total;

    public CarritoDTO() {}

    // Getters y Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public List<ItemCarritoDTO> getItems() { return items; }
    public void setItems(List<ItemCarritoDTO> items) { this.items = items; }
    public double getTotal() { return total; }
    public void setTotal(double total) { this.total = total; }
}