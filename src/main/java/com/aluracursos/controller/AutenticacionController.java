package com.aluracursos.controller;

import com.aluracursos.domain.usuario.DatosAutenticacionUsuario;
import com.aluracursos.domain.usuario.Usuario;
import com.aluracursos.domain.usuario.UsuarioRepository;
import com.aluracursos.infra.security.TokenService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.*;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/login")
public class AutenticacionController {

    @Autowired private AuthenticationManager authenticationManager;
    @Autowired private TokenService tokenService;
    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private UsuarioRepository usuarioRepository;

    @PostMapping("/registro")
    public ResponseEntity<String> registrar(@RequestBody DatosAutenticacionUsuario datos) {
        var usuario = new Usuario(null, datos.login(),
                passwordEncoder.encode(datos.clave()));
        usuarioRepository.save(usuario);
        return ResponseEntity.ok("Usuario creado");
    }

    @PostMapping
    public ResponseEntity<String> autenticar(@RequestBody @Valid DatosAutenticacionUsuario datos) {
        Authentication auth = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(datos.login(), datos.clave()));
        var token = tokenService.generarToken((Usuario) auth.getPrincipal());
        return ResponseEntity.ok(token);
    }
}