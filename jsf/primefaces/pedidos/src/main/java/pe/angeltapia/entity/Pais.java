package pe.angeltapia.entity;

import java.io.Serializable;

public class Pais implements Serializable{
	
	private Integer codigo;
	private String nombre;
	
	
	
	
	public Pais() {
		super();
	}




	public Pais(Integer codigo, String nombre) {
		super();
		this.codigo = codigo;
		this.nombre = nombre;
	}




	/**
	 * @return the codigo
	 */
	public Integer getCodigo() {
		return codigo;
	}




	/**
	 * @param codigo the codigo to set
	 */
	public void setCodigo(Integer codigo) {
		this.codigo = codigo;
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
