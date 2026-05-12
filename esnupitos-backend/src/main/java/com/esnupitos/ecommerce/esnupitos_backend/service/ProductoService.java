package com.esnupitos.ecommerce.esnupitos_backend.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.esnupitos.ecommerce.esnupitos_backend.model.Producto;
import com.esnupitos.ecommerce.esnupitos_backend.model.TipoProducto;
import com.esnupitos.ecommerce.esnupitos_backend.repository.ProductoRepository;

@Service
public class ProductoService {

    private final ProductoRepository productoRepository;

    public ProductoService(ProductoRepository productoRepository) {
        this.productoRepository = productoRepository;
    }

    public List<Producto> listarProductos() {
        return productoRepository.findAll();
    }

    public Producto guardarProducto(Producto producto) {
    return productoRepository.save(producto);
}

    public Producto buscarPorId(Long id) {
        return productoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Producto no encontrado"));
    }

    public void eliminarProducto(Long id) {
        productoRepository.deleteById(id);
    }

    public List<Producto> buscarPorGrupo(String grupoKpop) {
        return productoRepository.findByGrupoKpop(grupoKpop);
    }

    public List<Producto> buscarPorTipo(TipoProducto tipoProducto) {
        return productoRepository.findByTipoProducto(tipoProducto);
    }

    public List<Producto> buscarPorCategoria(String categoria) {
        return productoRepository.findByCategoria(categoria);
    }

    public Producto actualizarProducto(Long id, Producto productoActualizado) {
        Producto producto = buscarPorId(id);

        producto.setNombre(productoActualizado.getNombre());
        producto.setDescripcion(productoActualizado.getDescripcion());
        producto.setPrecio(productoActualizado.getPrecio());
        producto.setStock(productoActualizado.getStock());
        producto.setCategoria(productoActualizado.getCategoria());
        producto.setGrupoKpop(productoActualizado.getGrupoKpop());
        producto.setMiembro(productoActualizado.getMiembro());
        producto.setImagenUrl(productoActualizado.getImagenUrl());
        producto.setTipoProducto(productoActualizado.getTipoProducto());

        return productoRepository.save(producto);
    }

}