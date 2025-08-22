package com.eduardo.oauth.services;

import java.util.Set;

import com.eduardo.oauth.dto.UsuarioRequest;
import com.eduardo.oauth.dto.UsuarioResponse;

public interface UsuarioService {
	
	Set<UsuarioResponse> listarUsuarios();

	UsuarioResponse crearUsuario(UsuarioRequest request);
	
	UsuarioResponse eliminarUsuario(String username);
}
