package com.mx.ms_usuarios.service;

import java.util.List;

import com.mx.ms_usuarios.dto.UsuarioDTO;

public interface UsuariosService {

	public void create(UsuarioDTO dto);

	public List<UsuarioDTO> getUsuarios();

	public UsuarioDTO getUsuarioById(Integer usarioId);

	public void updateUsuario(Integer usarioId, UsuarioDTO dto);

	public void deleteUsuario(Integer usarioId);
}
