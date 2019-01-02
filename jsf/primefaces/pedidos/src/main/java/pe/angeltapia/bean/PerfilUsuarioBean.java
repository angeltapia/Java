package pe.angeltapia.bean;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.faces.application.FacesMessage;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.ViewScoped;
import javax.faces.context.FacesContext;

import pe.angeltapia.entity.Interes;

@ManagedBean
@ViewScoped
public class PerfilUsuarioBean {

	private String nombre;
	private Date fechaNacimiento;
	private String profesion;
	private Interes interes;
	
	public static final List<Interes> INTERESES = new ArrayList<>();
	
	static {
		INTERESES.add(new Interes("Deportes","deportes"));
		INTERESES.add(new Interes("Computacion","computacion"));
		INTERESES.add(new Interes("Lectura","lectura"));
		INTERESES.add(new Interes("Cine","cine"));
	}
	
	public PerfilUsuarioBean() {
		super();
	}

	
	public List<Interes> getIntereses(){
		return INTERESES;
	}
	
	public void actualizar() {
		
		FacesContext.getCurrentInstance().addMessage(null, new FacesMessage("Perfil actualizado"));
		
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

	/**
	 * @return the fechaNacimiento
	 */
	public Date getFechaNacimiento() {
		return fechaNacimiento;
	}

	/**
	 * @param fechaNacimiento the fechaNacimiento to set
	 */
	public void setFechaNacimiento(Date fechaNacimiento) {
		this.fechaNacimiento = fechaNacimiento;
	}


	/**
	 * @return the profesion
	 */
	public String getProfesion() {
		return profesion;
	}


	/**
	 * @param profesion the profesion to set
	 */
	public void setProfesion(String profesion) {
		this.profesion = profesion;
	}


	/**
	 * @return the interes
	 */
	public Interes getInteres() {
		return interes;
	}


	/**
	 * @param interes the interes to set
	 */
	public void setInteres(Interes interes) {
		this.interes = interes;
	}
	
	
	
	
}
