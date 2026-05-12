package com.esnupitos.ecommerce.esnupitos_backend.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.esnupitos.ecommerce.esnupitos_backend.model.Producto;
import com.esnupitos.ecommerce.esnupitos_backend.model.TipoProducto;

public interface ProductoRepository extends JpaRepository<Producto, Long> {

    List<Producto> findByGrupoKpop(String grupoKpop);

    List<Producto> findByTipoProducto(TipoProducto tipoProducto);

    List<Producto> findByCategoria(String categoria);

}

