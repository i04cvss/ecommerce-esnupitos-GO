package com.esnupitos.ecommerce.esnupitos_backend.controller;

import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.esnupitos.ecommerce.esnupitos_backend.model.Producto;
import com.esnupitos.ecommerce.esnupitos_backend.model.TipoProducto;
import com.esnupitos.ecommerce.esnupitos_backend.service.ProductoService;

@RestController
@RequestMapping("/api/productos")
@CrossOrigin(origins = "http://localhost:5173")
public class ProductoController {

    private final ProductoService productoService;

    public ProductoController(ProductoService productoService) {
        this.productoService = productoService;
    }

    @GetMapping
    public List<Producto> listarProductos() {
        return productoService.listarProductos();
    }

    @PostMapping
    public Producto guardarProducto(@RequestBody Producto producto) {
        return productoService.guardarProducto(producto);
    }

    @GetMapping("/{id}")
    public Producto buscarProducto(@PathVariable Long id) {
        return productoService.buscarPorId(id);
    }

    @DeleteMapping("/{id}")
    public void eliminarProducto(@PathVariable Long id) {
        productoService.eliminarProducto(id);
    }

    @GetMapping("/grupo/{grupo}")
    public List<Producto> buscarPorGrupo(
            @PathVariable String grupo) {
        return productoService.buscarPorGrupo(grupo);
    }

    @GetMapping("/tipo/{tipo}")
    public List<Producto> buscarPorTipo(
            @PathVariable TipoProducto tipo) {
        return productoService.buscarPorTipo(tipo);
    }

    @GetMapping("/categoria/{categoria}")
    public List<Producto> buscarPorCategoria(
            @PathVariable String categoria) {
        return productoService.buscarPorCategoria(categoria);
    }

    @PutMapping("/{id}")
    public Producto actualizarProducto(
            @PathVariable Long id,
            @RequestBody Producto producto) {
        return productoService.actualizarProducto(id, producto);
    }
}