package pe.angeltapia.bean;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.faces.application.FacesMessage;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.ViewScoped;
import javax.faces.context.FacesContext;

@ManagedBean
@ViewScoped
public class RegistroBean {

	private String razonSocial;
	private String ruc;
	private List<String> ciudades = new ArrayList<>();
	private int modalidad;
	private Date fechaContrato;
	private String metodoPago;
	private String formaPago;
	private List<String> cursos;
	private String ciudad;
	
	private List<String> metodos = new ArrayList<>();
	private List<String> formas = new ArrayList<>();
	
	
	
	public RegistroBean() {
		super();
		ciudades.add("LIMA");
		ciudades.add("AREQUIPA");
		ciudades.add("TRUJILLO");
		ciudades.add("TUMBES");
		ciudades.add("TACNA");
		ciudades.add("AYACUCHO");
		ciudades.add("CUSCO");
		ciudades.add("PUNO");
		
		metodos.add("TARJETA");
		metodos.add("EFECTIVO");
		
		
	}
	
	
	public void cargarMetodos() {
		
		formas.clear();
		
		if("TARJETA".equals(metodoPago)) {
			formas.add("VISA");
			formas.add("MASTERCARD");
			formas.add("AMEX");
			formas.add("DINERS");
		}else if("EFECTIVO".equals(metodoPago)) {
			formas.add("CONTRAENTREGA");
			formas.add("DEPOSITO");
		}
		
	}

	
	public void registrar() {
		
		FacesContext.getCurrentInstance().addMessage(null, new FacesMessage("Registro satisfactorio"));
		
	}
	
	public List<String> listarCiudades(String consulta) {
		
		List<String> citys = new ArrayList<>();
		for(String city : ciudades) {
			
			if(city.startsWith(consulta.toUpperCase())) {
				citys.add(city);
			}
			
		}
		
		return citys;
		
	}
	
	
	

	/**
	 * @return the metodos
	 */
	public List<String> getMetodos() {
		return metodos;
	}


	/**
	 * @param metodos the metodos to set
	 */
	public void setMetodos(List<String> metodos) {
		this.metodos = metodos;
	}


	/**
	 * @return the formas
	 */
	public List<String> getFormas() {
		return formas;
	}


	/**
	 * @param formas the formas to set
	 */
	public void setFormas(List<String> formas) {
		this.formas = formas;
	}


	/**
	 * @return the ciudad
	 */
	public String getCiudad() {
		return ciudad;
	}


	/**
	 * @param ciudad the ciudad to set
	 */
	public void setCiudad(String ciudad) {
		this.ciudad = ciudad;
	}


	/**
	 * @return the razonSocial
	 */
	public String getRazonSocial() {
		return razonSocial;
	}


	/**
	 * @param razonSocial the razonSocial to set
	 */
	public void setRazonSocial(String razonSocial) {
		this.razonSocial = razonSocial;
	}


	/**
	 * @return the ruc
	 */
	public String getRuc() {
		return ruc;
	}


	/**
	 * @param ruc the ruc to set
	 */
	public void setRuc(String ruc) {
		this.ruc = ruc;
	}


	/**
	 * @return the modalidad
	 */
	public int getModalidad() {
		return modalidad;
	}


	/**
	 * @param modalidad the modalidad to set
	 */
	public void setModalidad(int modalidad) {
		this.modalidad = modalidad;
	}


	/**
	 * @return the fechaContrato
	 */
	public Date getFechaContrato() {
		return fechaContrato;
	}


	/**
	 * @param fechaContrato the fechaContrato to set
	 */
	public void setFechaContrato(Date fechaContrato) {
		this.fechaContrato = fechaContrato;
	}


	/**
	 * @return the metodoPago
	 */
	public String getMetodoPago() {
		return metodoPago;
	}


	/**
	 * @param metodoPago the metodoPago to set
	 */
	public void setMetodoPago(String metodoPago) {
		this.metodoPago = metodoPago;
	}


	/**
	 * @return the formaPago
	 */
	public String getFormaPago() {
		return formaPago;
	}


	/**
	 * @param formaPago the formaPago to set
	 */
	public void setFormaPago(String formaPago) {
		this.formaPago = formaPago;
	}




	/**
	 * @return the ciudades
	 */
	public List<String> getCiudades() {
		return ciudades;
	}


	/**
	 * @param ciudades the ciudades to set
	 */
	public void setCiudades(List<String> ciudades) {
		this.ciudades = ciudades;
	}


	/**
	 * @return the cursos
	 */
	public List<String> getCursos() {
		return cursos;
	}


	/**
	 * @param cursos the cursos to set
	 */
	public void setCursos(List<String> cursos) {
		this.cursos = cursos;
	}
	
	
	
	
	
	
	
	
}
