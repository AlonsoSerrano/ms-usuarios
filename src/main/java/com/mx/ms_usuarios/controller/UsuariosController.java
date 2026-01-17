package com.mx.ms_usuarios.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mx.ms_usuarios.dto.UsuarioDTO;
import com.mx.ms_usuarios.service.UsuariosService;

@RestController()
@CrossOrigin("*")
@RequestMapping("WSCentralesMock/api/v1/usuarios")
public class UsuariosController {

	@Autowired
	UsuariosService usuariosService;

	@PostMapping()
	public ResponseEntity<Object> crearUsuario(@RequestBody UsuarioDTO dto) {
		try {
			usuariosService.create(dto);
			return new ResponseEntity<>("", HttpStatus.CREATED);
		} catch (Exception e) {
			return new ResponseEntity<>("" + e.getMessage(), HttpStatus.BAD_REQUEST);
		}

	}

	@GetMapping("")
	public ResponseEntity<Object> getUsuarios() {
		try {
			List<UsuarioDTO> usuarios = usuariosService.getUsuarios();
			return new ResponseEntity<>(usuarios, HttpStatus.OK);
		} catch (Exception e) {
			return new ResponseEntity<>("" + e.getMessage(), HttpStatus.BAD_REQUEST);
		}

	}

	@GetMapping("/{usuarioId}")
	public ResponseEntity<Object> getUsuarioById(@PathVariable(required = true) Integer usuarioId) {
		try {
			UsuarioDTO usuario = usuariosService.getUsuarioById(usuarioId);
			return new ResponseEntity<>(usuario, HttpStatus.OK);
		} catch (Exception e) {
			return new ResponseEntity<>("" + e.getMessage(), HttpStatus.BAD_REQUEST);
		}
	}

	@PutMapping("/{usuarioId}")
	public ResponseEntity<Object> usuarioUpdate(@PathVariable(required = true) Integer usuarioId,
			@RequestBody UsuarioDTO dto) {
		try {
			usuariosService.updateUsuario(usuarioId, dto);
			return new ResponseEntity<>("", HttpStatus.OK);
		} catch (Exception e) {
			return new ResponseEntity<>("" + e.getMessage(), HttpStatus.BAD_REQUEST);
		}

	}
	
	@DeleteMapping("/{usuarioId}")
	public ResponseEntity<Object> usuarioDelete(@PathVariable(required = true) Integer usuarioId) {
		try {
			usuariosService.deleteUsuario(usuarioId);
			return new ResponseEntity<>("", HttpStatus.NO_CONTENT);
		} catch (Exception e) {
			return new ResponseEntity<>("" + e.getMessage(), HttpStatus.BAD_REQUEST);
		}
	}

}
