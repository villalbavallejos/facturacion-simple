package com.facturacion.simple.service;

import com.facturacion.simple.dto.DetalleFacturaDto;
import com.facturacion.simple.model.Factura;
import com.facturacion.simple.model.Producto;
import com.facturacion.simple.model.Cliente;
import com.facturacion.simple.model.DetalleFactura;
import com.facturacion.simple.repository.FacturaRepository;
import com.facturacion.simple.repository.ClienteRepository;
import com.facturacion.simple.repository.ProductoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class FacturaService {

    @Autowired
    private FacturaRepository facturaRepository;

    @Autowired
    private ClienteRepository clienteRepository;

    @Autowired
    private ProductoRepository productoRepository;

    @Transactional
    public Factura createFactura(Long clienteId, List<DetalleFacturaDto> detallesDto) {
        Cliente cliente = clienteRepository.findById(clienteId)
                .orElseThrow(() -> new RuntimeException("Cliente no encontrado con id: " + clienteId));

        List<DetalleFactura> detalles = new ArrayList<>();
        double total = 0.0;

        for (DetalleFacturaDto detalleDto : detallesDto) {
            Producto producto = productoRepository.findById(detalleDto.getProductoId())
                    .orElseThrow(() -> new RuntimeException("Producto no encontrado con id: " + detalleDto.getProductoId()));

            // Opcional: Validar stock
            if (detalleDto.getCantidad() > producto.getStock()) {
                throw new RuntimeException("Stock insuficiente para el producto: " + producto.getNombre());
            }
            producto.setStock(producto.getStock() - detalleDto.getCantidad());
            productoRepository.save(producto);

            DetalleFactura detalle = new DetalleFactura();
            detalle.setProducto(producto);
            detalle.setCantidad(detalleDto.getCantidad());
            detalle.setPrecioUnitario(producto.getPrecio());
            double subtotal = detalle.getCantidad() * detalle.getPrecioUnitario();
            detalle.setSubtotal(subtotal);
            total += subtotal;
            detalles.add(detalle);
        }

        Factura factura = new Factura();
        factura.setCliente(cliente);
        factura.setFecha(LocalDate.now());
        factura.setTotal(total);
        factura.setDetalles(detalles);

        for (DetalleFactura detalle : detalles) {
            detalle.setFactura(factura);
        }

        return facturaRepository.save(factura);
    }

    public List<Factura> getAllFacturas() {
        return facturaRepository.findAll();
    }

    public Optional<Factura> getFacturaById(Long id) {
        return facturaRepository.findById(id);
    }
}