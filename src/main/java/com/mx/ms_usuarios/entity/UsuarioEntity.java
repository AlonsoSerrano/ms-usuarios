package com.mx.ms_usuarios.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="TBL_USUARIO")
public class UsuarioEntity {

    @Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "USUARIO_ID")
    private Integer id;
    
    @Column(name = "NOMBRE")
    private String nombre;
    
    @Column(name = "PATERNO")
    private String paterno;
    
    @Column(name = "MATERNO")
    private String materno;
    
    @Column(name = "FECHA_NACIMIENTO")
    private String fechaNacimiento;
    
    @Column(name = "GENERO")
    private String genero;
    
    @Column(name = "CURP")
    private String curp;
    
    @Column(name = "RFC")
    private String rfc;
    
    @Column(name = "CALLE")
    private String calle;
    
    @Column(name = "NUM_INT")
    private Integer numIint;
    
    @Column(name = "NUM_EXT")
    private Integer numExt;
    
    @Column(name = "COLONIA")
    private String colonia;
    
    @Column(name = "CP")
    private String cp;
    
    @Column(name = "MUNICIPIO")
    private String municipio;
    
    @Column(name = "ESTADO")
    private String estado;
    
    @Column(name = "PAIS")
    private String pais;

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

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

	public String getCalle() {
		return calle;
	}

	public void setCalle(String calle) {
		this.calle = calle;
	}

	public Integer getNumIint() {
		return numIint;
	}

	public void setNumIint(Integer numIint) {
		this.numIint = numIint;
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

	public UsuarioEntity(Integer id, String nombre, String paterno, String materno, String fechaNacimiento,
			String genero, String curp, String rfc, String calle, Integer numIint, Integer numExt, String colonia,
			String cp, String municipio, String estado, String pais) {
		super();
		this.id = id;
		this.nombre = nombre;
		this.paterno = paterno;
		this.materno = materno;
		this.fechaNacimiento = fechaNacimiento;
		this.genero = genero;
		this.curp = curp;
		this.rfc = rfc;
		this.calle = calle;
		this.numIint = numIint;
		this.numExt = numExt;
		this.colonia = colonia;
		this.cp = cp;
		this.municipio = municipio;
		this.estado = estado;
		this.pais = pais;
	}

	public UsuarioEntity() {
		super();
	}
    
}
