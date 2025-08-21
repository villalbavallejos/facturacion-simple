package com.facturacion.simple.controller.facturacion;

import com.facturacion.simple.dto.DetalleFacturaDto;
import com.facturacion.simple.model.Factura;
import com.facturacion.simple.service.FacturaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.HttpStatus;

import java.util.List;

@RestController
@RequestMapping("/api/facturas")
public class FacturaController {

    @Autowired
    private FacturaService facturaService;

    @PostMapping("/{clienteId}")
    public ResponseEntity<Factura> createFactura(@PathVariable Long clienteId, @RequestBody List<DetalleFacturaDto> detallesDto) {
        try {
            Factura newFactura = facturaService.createFactura(clienteId, detallesDto);
            return new ResponseEntity<>(newFactura, HttpStatus.CREATED);
        } catch (RuntimeException ex) {
            return new ResponseEntity<>(null, HttpStatus.BAD_REQUEST);
        }
    }

    @GetMapping
    public List<Factura> getAllFacturas() {
        return facturaService.getAllFacturas();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Factura> getFacturaById(@PathVariable Long id) {
        return facturaService.getFacturaById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
}