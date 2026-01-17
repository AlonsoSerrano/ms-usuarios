package com.mx.ms_usuarios.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.mx.ms_usuarios.dto.DireccionDTO;
import com.mx.ms_usuarios.dto.UsuarioDTO;
import com.mx.ms_usuarios.entity.UsuarioEntity;
import com.mx.ms_usuarios.entity.UsuarioEntityDAO;
import com.mx.ms_usuarios.exception.NotFoundException;

@Service
public class UsuariosServiceImpl implements UsuariosService {

	@Autowired
	private UsuarioEntityDAO usuarioEntityDAO;

	@Override
	public void create(UsuarioDTO dto) {
		DireccionDTO direccion = dto.getDireccion();
		UsuarioEntity entity = new UsuarioEntity();
		entity.setNombre(dto.getNombre());
		entity.setPaterno(dto.getPaterno());
		entity.setMaterno(dto.getMaterno());
		entity.setFechaNacimiento(dto.getFechaNacimiento());
		entity.setGenero(dto.getGenero());
		entity.setCurp(dto.getCurp());
		entity.setRfc(dto.getRfc());
		entity.setCalle(direccion.getCalle());
		entity.setNumIint(direccion.getNumInt());
		entity.setNumExt(direccion.getNumExt());
		entity.setColonia(direccion.getColonia());
		entity.setCp(direccion.getCp());
		entity.setMunicipio(direccion.getMunicipio());
		entity.setEstado(direccion.getEstado());
		entity.setPais(direccion.getPais());

		usuarioEntityDAO.save(entity);
	}

	@Override
	public List<UsuarioDTO> getUsuarios() {
		List<UsuarioEntity> result = usuarioEntityDAO.findAll();
		List<UsuarioDTO> usuarios = new ArrayList<>();

		if (result == null) {
			throw new NotFoundException("No se encontraron Usuarios");
		}

		result.forEach(entidad -> {
			UsuarioDTO dto = new UsuarioDTO();
			DireccionDTO direccion = new DireccionDTO();
			dto.setNombre(entidad.getNombre());
			dto.setPaterno(entidad.getPaterno());
			dto.setMaterno(entidad.getMaterno());
			dto.setFechaNacimiento(entidad.getFechaNacimiento());
			dto.setGenero(entidad.getGenero());
			dto.setCurp(entidad.getCurp());
			dto.setRfc(entidad.getRfc());
			direccion.setCalle(entidad.getCalle());
			direccion.setNumInt(entidad.getNumIint());
			direccion.setNumExt(entidad.getNumExt());
			direccion.setColonia(entidad.getColonia());
			direccion.setCp(entidad.getCp());
			direccion.setMunicipio(entidad.getMunicipio());
			direccion.setEstado(entidad.getEstado());
			direccion.setPais(entidad.getPais());
			dto.setDireccion(direccion);

			usuarios.add(dto);
		});
		return usuarios;
	}

	@Override
	public UsuarioDTO getUsuarioById(Integer usarioId) {
		UsuarioEntity result = usuarioEntityDAO.findById(usarioId)
				.orElseThrow(() -> new NotFoundException("Usuario no encontrado"));
		
		UsuarioDTO usuario = new UsuarioDTO();
		DireccionDTO direccion = new DireccionDTO();
		usuario.setNombre(result.getNombre());
		usuario.setPaterno(result.getPaterno());
		usuario.setMaterno(result.getMaterno());
		usuario.setFechaNacimiento(result.getFechaNacimiento());
		usuario.setGenero(result.getGenero());
		usuario.setCurp(result.getCurp());
		usuario.setRfc(result.getRfc());
		direccion.setCalle(result.getCalle());
		direccion.setNumInt(result.getNumIint());
		direccion.setNumExt(result.getNumExt());
		direccion.setColonia(result.getColonia());
		direccion.setCp(result.getCp());
		direccion.setMunicipio(result.getMunicipio());
		direccion.setEstado(result.getEstado());
		direccion.setPais(result.getPais());
		usuario.setDireccion(direccion);
		
		return usuario;
	}

	@Override
	public void updateUsuario(Integer usarioId, UsuarioDTO dto) {
		UsuarioEntity result = usuarioEntityDAO.findById(usarioId)
				.orElseThrow(() -> new NotFoundException("Usuario no encontrado"));
		
		DireccionDTO direccion = dto.getDireccion()
;		
		result.setNombre(dto.getNombre());
		result.setPaterno(dto.getPaterno());
		result.setMaterno(dto.getMaterno());
		result.setFechaNacimiento(dto.getFechaNacimiento());
		result.setGenero(dto.getGenero());
		result.setCurp(dto.getCurp());
		result.setRfc(dto.getRfc());
		result.setCalle(direccion.getCalle());
		result.setNumIint(direccion.getNumInt());
		result.setNumExt(direccion.getNumExt());
		result.setColonia(direccion.getColonia());
		result.setCp(direccion.getCp());
		result.setMunicipio(direccion.getMunicipio());
		result.setEstado(direccion.getEstado());
		result.setPais(direccion.getPais());
		
		usuarioEntityDAO.save(result);
	}

	@Override
	public void deleteUsuario(Integer usarioId) {
		usuarioEntityDAO.deleteById(usarioId);
	}

}
