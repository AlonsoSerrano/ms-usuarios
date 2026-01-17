package com.mx.ms_usuarios.dto;

public class UsuarioDTO {

	private String nombre;
	private String paterno;
	private String materno;
	private String fechaNacimiento;
	private String genero;
	private String curp;
	private String rfc;
	private DireccionDTO direccion;

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getPaterno() {
		return paterno;
	}

	public void setPaterno(String paterno) {
		this.paterno = paterno;
	}

	public String getMaterno() {
		return materno;
	}

	public void setMaterno(String materno) {
		this.materno = materno;
	}

	public String getFechaNacimiento() {
		return fechaNacimiento;
	}

	public void setFechaNacimiento(String fechaNacimiento) {
		this.fechaNacimiento = fechaNacimiento;
	}

	public String getGenero() {
		return genero;
	}

	public void setGenero(String genero) {
		this.genero = genero;
	}

	public String getCurp() {
		return curp;
	}

	public void setCurp(String curp) {
		this.curp = curp;
	}

	public String getRfc() {
		return rfc;
	}

	public void setRfc(String rfc) {
		this.rfc = rfc;
	}

	public DireccionDTO getDireccion() {
		return direccion;
	}

	public void setDireccion(DireccionDTO direccion) {
		this.direccion = direccion;
	}

	public UsuarioDTO(String nombre, String paterno, String materno, String fechaNacimiento, String genero, String curp,
			String rfc, DireccionDTO direccion) {
		super();
		this.nombre = nombre;
		this.paterno = paterno;
		this.materno = materno;
		this.fechaNacimiento = fechaNacimiento;
		this.genero = genero;
		this.curp = curp;
		this.rfc = rfc;
		this.direccion = direccion;
	}

	public UsuarioDTO() {
		super();
	}

}
