package pe.angeltapia.bean;

import java.io.Serializable;

import javax.faces.application.FacesMessage;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.ViewScoped;
import javax.faces.context.FacesContext;

@ManagedBean
@ViewScoped
public class RegistroUsuarioBean implements Serializable {

	private static final long serialVersionUID = 1L;
	private String login;
	private String nombre;
	
	public RegistroUsuarioBean() {
	}
	
	
	public void verificarDisponibilidad() {
		
		FacesMessage msg = null;
		System.out.println("verifica disponibilidad " + this.login);
		
		try {
			Thread.sleep(2000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		if("angel".equalsIgnoreCase(login)) {
			msg = new FacesMessage("Login esta en uso");
			msg.setSeverity(FacesMessage.SEVERITY_WARN);
			
		}else {
			msg = new FacesMessage("Login disponible");
		}
		
		FacesContext.getCurrentInstance().addMessage(null, msg);
	}
	
	
	public void registrar() {
		
		System.out.println("registando: " + login + " - " + nombre);
		
	}
	
	
	/**
	 * @return the login
	 */
	public String getLogin() {
		return login;
	}
	/**
	 * @param login the login to set
	 */
	public void setLogin(String login) {
		this.login = login;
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
