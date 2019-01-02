package pe.angeltapia.bean;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import javax.faces.bean.ManagedBean;
import javax.faces.bean.ViewScoped;

import pe.angeltapia.entity.Alumno;

@ManagedBean
@ViewScoped
public class AlumnoBean implements Serializable {
	
	private static final long serialVersionUID = 1L;
	
	private String nombre;

	private List<Alumno> alumnos; 
	private Alumno alumno;
	
	
	public AlumnoBean() {				
		
		
	}

	
	public void buscar() {
		
		Alumno a1 = new Alumno(1,"ruben","ynocente");
		Alumno a2 = new Alumno(1,"angel","tapia");
		Alumno a3 = new Alumno(1,"maria","torres");
		Alumno a4 = new Alumno(1,"ruben","ynocente");
		Alumno a5 = new Alumno(1,"ruben","ynocente");
		Alumno a6 = new Alumno(1,"ruben","ynocente");
		
		alumnos = new ArrayList<>();
		alumnos.add(a1);
		alumnos.add(a2);
		alumnos.add(a3);
		alumnos.add(a4);
		alumnos.add(a5);
		alumnos.add(a6);
		
	}
	
	
	
	
	
	/**
	 * @return the alumnos
	 */
	public List<Alumno> getAlumnos() {
		return alumnos;
	}


	/**
	 * @param alumnos the alumnos to set
	 */
	public void setAlumnos(List<Alumno> alumnos) {
		this.alumnos = alumnos;
	}


	/**
	 * @return the alumno
	 */
	public Alumno getAlumno() {
		return alumno;
	}


	/**
	 * @param alumno the alumno to set
	 */
	public void setAlumno(Alumno alumno) {
		this.alumno = alumno;
	}


	public void registrar() {
		System.out.println("registrado: " + nombre);
	}
	
	
	/**
	 * @return the nombre
	 */
	public String getNombre() {
		return nombre;
	}

	/**
	 * @param nombre the nombre to set
	 */
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	
	
	
	

}
