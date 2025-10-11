package com.jpa.test;

import java.util.Date;
import java.util.List;

import java.text.SimpleDateFormat;

import com.jpa.dao.ClassCrudEmpleadoImp;
import com.jpa.modelo.TblEmpleado;

public class TestEmpleado {

	public static void main(String[] args) {
		//realizamos la respectiva instancia...
		ClassCrudEmpleadoImp crud=new ClassCrudEmpleadoImp();
		
		//registrarEmpleado(crud);
		//listarEmpleado(crud);
		eliminarEmpleado(crud);
		//buscarEmpleado(crud);

	}
	
	private static void registrarEmpleado(ClassCrudEmpleadoImp crud){
		TblEmpleado emp=new TblEmpleado();
		emp.setNombre("iban jorge");
		emp.setApellido("ramirez");
		emp.setDni("10356669");
		emp.setEmail("luis@gmail.com");
		emp.setSexo("m");
		emp.setTelf("35554689");
		 Date fecha=new Date();
		 Date fechasql=new Date(fecha.getTime());
		emp.setFechanac(fechasql); 
		crud.registrarEmpleado(emp);
		System.out.println("datos registrados en BD ****");
	}
	
	private static void listarEmpleado(ClassCrudEmpleadoImp crud){
				List<TblEmpleado> listaempleado=crud.listadoEmpleado();
				SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
				for(TblEmpleado lista:listaempleado){
					System.out.println("nombre "+lista.getNombre()+
							" apellido "+lista.getApellido()+" dni "+
							lista.getDni()+" email "+lista.getEmail()+
							" sexo "+lista.getSexo()
						+" telefono "+lista.getTelf()+
							" fechanaci "+sdf.format(lista.getFechanac()));
				}
	}
	
	private static void eliminarEmpleado(ClassCrudEmpleadoImp crud){
		TblEmpleado emp=new TblEmpleado();
		emp.setIdempleado(5);
		crud.eliminarEmpleado(emp);
	}
	
	private static void buscarEmpleado(ClassCrudEmpleadoImp crud){
		TblEmpleado emp=new TblEmpleado();
		emp.setIdempleado(1);
		TblEmpleado empBuscado = crud.buscarEmpleado(emp);
		System.out.println("Empleado buscado (" + empBuscado.getIdempleado()+ "): " + empBuscado.getNombre()+" "+empBuscado.getApellido());

	}

}
