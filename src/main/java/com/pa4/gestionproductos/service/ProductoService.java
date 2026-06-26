package com.pa4.gestionproductos.service;

import com.pa4.gestionproductos.model.Producto;
import java.util.List;

public interface ProductoService {

    List<Producto> listar();

    Producto guardar(Producto producto);

    Producto buscarPorId(Long id);

    void eliminar(Long id);

    List<Producto> buscar(String nombre);
}