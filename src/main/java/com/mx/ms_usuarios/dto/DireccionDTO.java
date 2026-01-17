package com.mx.ms_usuarios.dto;

public class DireccionDTO {

	private String calle;
	private Integer numInt;
	private Integer numExt;
	private String colonia;
	private String cp;
	private String municipio;
	private String estado;
	private String pais;

	public String getCalle() {
		return calle;
	}

	public void setCalle(String calle) {
		this.calle = calle;
	}

	public Integer getNumInt() {
		return numInt;
	}

	public void setNumInt(Integer numInt) {
		this.numInt = numInt;
	}

	public Integer getNumExt() {
		return numExt;
	}

	public void setNumExt(Integer numExt) {
		this.numExt = numExt;
	}

	public String getColonia() {
		return colonia;
	}

	public void setColonia(String colonia) {
		this.colonia = colonia;
	}

	public String getCp() {
		return cp;
	}

	public void setCp(String cp) {
		this.cp = cp;
	}

	public String getMunicipio() {
		return municipio;
	}

	public void setMunicipio(String municipio) {
		this.municipio = municipio;
	}

	public String getEstado() {
		return estado;
	}

	public void setEstado(String estado) {
		this.estado = estado;
	}

	public String getPais() {
		return pais;
	}

	public void setPais(String pais) {
		this.pais = pais;
	}

	public DireccionDTO() {
		super();
	}

	public DireccionDTO(String calle, Integer numInt, Integer numExt, String colonia, String cp, String municipio,
			String estado, String pais) {
		super();
		this.calle = calle;
		this.numInt = numInt;
		this.numExt = numExt;
		this.colonia = colonia;
		this.cp = cp;
		this.municipio = municipio;
		this.estado = estado;
		this.pais = pais;
	}

}
