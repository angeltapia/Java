package pe.angeltapia.bean;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import javax.faces.application.FacesMessage;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.ViewScoped;
import javax.faces.context.FacesContext;

import pe.angeltapia.entity.Pais;

@ManagedBean
@ViewScoped
public class UsuarioBean implements Serializable {
	
	private static final long serialVersionUID = 1L;
	
	private String sexo;
	private String estadoCivil;
	private String nombre;
	private String pais;
	private Pais paispojo;
	private List<String> paises = new ArrayList<>();
	public static final List<Pais> PAIXES = new ArrayList<>();
	
	
	public UsuarioBean() {

		paises.add("Argentina");
		paises.add("Brasil");
		paises.add("Bolivia");
		paises.add("Colombia");
		paises.add("Ecuador");
		paises.add("Perú");
		paises.add("Uruguay");
		paises.add("Venezuela");
		
	}
	
	static {
		PAIXES.add(new Pais(1,"Argentina"));
		PAIXES.add(new Pais(2,"Brasil"));
		PAIXES.add(new Pais(3,"Bolivia"));
		PAIXES.add(new Pais(4,"Colombia"));
		PAIXES.add(new Pais(5,"Perú"));
		PAIXES.add(new Pais(6,"Venezuela"));
	}

	public UsuarioBean(String sexo, String estadoCivil) {
		super();
		this.sexo = sexo;
		this.estadoCivil = estadoCivil;
	}


	public void actualizar() {
				
		System.out.println("Sexo: " + this.sexo);
		System.out.println("EC: " + this.estadoCivil);
		FacesContext.getCurrentInstance().addMessage(null, new FacesMessage("Usuario actualizado"));
		
	}
	
	
	public List<String> sugerirPaises(String consulta){
	
		List<String> paisesSugeridos = new ArrayList<>();
		for(String pais:paises) {
			if(pais.toLowerCase().startsWith(consulta.toLowerCase())) {
				paisesSugeridos.add(pais);
			}
		}
		
		return paisesSugeridos;
		
	}
	
	public void actualizarPerfil() {
		
		if(this.paispojo == null) {
			FacesContext.getCurrentInstance().addMessage(null, new FacesMessage("Perfil actualizado sin pais"));
		}else {
			FacesContext.getCurrentInstance().addMessage(null, new FacesMessage("Perfil actualizado con pais " + this.paispojo.getNombre()));
		}
		
	}
	
	public List<Pais> sugerirPaisesPojo(String consulta){
		
		List<Pais> paisesSugeridos = new ArrayList<>();
		for(Pais pais:PAIXES) {
			if(pais.getNombre().toLowerCase().startsWith(consulta.toLowerCase())) {
				paisesSugeridos.add(pais);
			}
		}
		
		return paisesSugeridos;
		
	}
	
	public void actualizarPaises() {
		
		FacesContext.getCurrentInstance().addMessage(null, new FacesMessage("Paises actualizado"));
		
		
	}

	/**
	 * @return the sexo
	 */
	public String getSexo() {
		return sexo;
	}


	/**
	 * @param sexo the sexo to set
	 */
	public void setSexo(String sexo) {
		this.sexo = sexo;
	}


	/**
	 * @return the estadoCivil
	 */
	public String getEstadoCivil() {
		return estadoCivil;
	}


	/**
	 * @param estadoCivil the estadoCivil to set
	 */
	public void setEstadoCivil(String estadoCivil) {
		this.estadoCivil = estadoCivil;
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
	 * @return the pais
	 */
	public String getPais() {
		return pais;
	}


	/**
	 * @param pais the pais to set
	 */
	public void setPais(String pais) {
		this.pais = pais;
	}


	/**
	 * @return the paises
	 */
	public List<String> getPaises() {
		return paises;
	}


	/**
	 * @param paises the paises to set
	 */
	public void setPaises(List<String> paises) {
		this.paises = paises;
	}


	/**
	 * @return the paixes
	 */
	public static List<Pais> getPaixes() {
		return PAIXES;
	}


	/**
	 * @return the paispojo
	 */
	public Pais getPaispojo() {
		return paispojo;
	}


	/**
	 * @param paispojo the paispojo to set
	 */
	public void setPaispojo(Pais paispojo) {
		this.paispojo = paispojo;
	}

	
	
	

}
