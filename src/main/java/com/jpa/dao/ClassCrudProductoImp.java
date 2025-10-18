package com.jpa.dao;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

import com.jpa.interfaces.IProducto;
import com.jpa.modelo.TblProducto;

public class ClassCrudProductoImp implements IProducto{
	
	EntityManagerFactory  conex=Persistence.createEntityManagerFactory("ProyectoMavenJpa2025");
	EntityManager em=conex.createEntityManager();
	
	
	@Override
	public void registrarProducto(TblProducto tblProducto) {
		em.getTransaction().begin();
		em.persist(tblProducto);
		em.getTransaction().commit();
		em.close();		
	}
	
	
	@Override
	public void actualizarProducto(TblProducto tblProducto) {
		em.getTransaction().begin();
		em.merge(tblProducto);
		em.getTransaction().commit();
		em.close();		
	}
	
	@Override
	public void eliminarProducto(TblProducto tblProducto) {
		em.getTransaction().begin();
		TblProducto elim=em.merge(tblProducto);
		em.remove(elim);
		System.out.println("Dato Eliminado de la BD");
		em.getTransaction().commit();
		em.close();		
	}

	@Override
	public List<TblProducto> listadoProducto() {
		em.getTransaction().begin();
		List<TblProducto> listado=em.createQuery("select e from TblProducto e",TblProducto.class).getResultList();
		em.getTransaction().commit();
		em.close();
		return listado;
	}

	@Override
	public TblProducto buscarProducto(TblProducto tblProducto) {
		em.getTransaction().begin();
		TblProducto buscar=em.find(TblProducto.class, tblProducto.getIdproductot2());
		em.getTransaction().commit();
		em.close();
	return buscar;
	}
}
