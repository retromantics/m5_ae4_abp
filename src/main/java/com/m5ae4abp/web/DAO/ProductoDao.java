package com.m5ae4abp.web.DAO;

import java.util.List;

import com.m5ae4abp.web.models.Producto;

public interface ProductoDao {
    void crear(Producto producto);
    List<Producto> obtenerTodos();
    void eliminar(int id);
}
