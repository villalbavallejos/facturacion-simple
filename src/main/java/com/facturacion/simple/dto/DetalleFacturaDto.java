package com.facturacion.simple.dto;

import lombok.Data;

@Data
public class DetalleFacturaDto {
    private Long productoId;
    private int cantidad;
}