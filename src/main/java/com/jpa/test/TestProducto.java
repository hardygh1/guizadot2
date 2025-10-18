package com.jpa.test;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

import com.jpa.dao.ClassCrudProductoImp;
import com.jpa.modelo.TblProducto;

public class TestProducto {
	public static void main(String[] args) {
		//realizamos la respectiva instancia...
		ClassCrudProductoImp crud=new ClassCrudProductoImp();
		
		//registrarProducto(crud);
		//listarProducto(crud);
		//eliminarProducto(crud);
		buscarProducto(crud);
	}
	
	private static void registrarProducto(ClassCrudProductoImp crud){
		Date fecha=new Date();
		 Date fechasql=new Date(fecha.getTime());
		TblProducto prod=new TblProducto();
		prod.setNombret2("Bruno Hardy");
		prod.setCantidadt2(1);
		prod.setDescripciont2("descrici3");
		prod.setEstadot2("estadito3");
		prod.setFechafabrit2(fechasql);
		prod.setFechavencimt2(fechasql);
		prod.setNrolotet2("nro3");
		prod.setPreciot2(1.5);
		crud.registrarProducto(prod);
		System.out.println("datos registrados en BD ****");
	}
	
	private static void listarProducto(ClassCrudProductoImp crud){
				List<TblProducto> listaProducto=crud.listadoProducto();
				SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
				for(TblProducto lista:listaProducto){
					System.out.println("nombre "+lista.getNombret2()+
							" estado "+lista.getEstadot2()+" Descripcion "+
							lista.getDescripciont2()+" Fecha Fabricacion "+
							sdf.format(lista.getFechafabrit2())+
							" nro de lote "+lista.getNrolotet2());
				}
	}
	
	private static void eliminarProducto(ClassCrudProductoImp crud){
		TblProducto prod =new TblProducto();
		prod.setIdproductot2(2);
		crud.eliminarProducto(prod);
	}
	
	private static void buscarProducto(ClassCrudProductoImp crud){
		TblProducto prod=new TblProducto();
		prod.setIdproductot2(2);
		TblProducto prodBuscado = crud.buscarProducto(prod);
		System.out.println("Producto buscado (" + prodBuscado.getNombret2()+ "): - Descripcion :" + prodBuscado.getDescripciont2()+" - Precio :"+ prodBuscado.getPreciot2());

	}
}
