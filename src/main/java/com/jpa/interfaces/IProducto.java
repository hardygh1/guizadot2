package com.jpa.interfaces;

import java.util.List;
import com.jpa.modelo.TblProducto;

public interface IProducto {
	void registrarProducto(TblProducto tblProducto);
	void actualizarProducto(TblProducto tblProducto);
	void eliminarProducto(TblProducto tblProducto);
	List<TblProducto> listadoProducto();
	TblProducto buscarProducto(TblProducto tblProducto);
}
