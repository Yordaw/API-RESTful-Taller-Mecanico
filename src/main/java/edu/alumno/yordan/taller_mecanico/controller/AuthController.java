package edu.alumno.yordan.taller_mecanico.controller;

import java.util.HashSet;
import java.util.Set;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import edu.alumno.yordan.taller_mecanico.model.db.RolDb;
import edu.alumno.yordan.taller_mecanico.model.db.UsuarioDb;
import edu.alumno.yordan.taller_mecanico.model.dto.Mensaje;
import edu.alumno.yordan.taller_mecanico.security.dto.AuthResponse;
import edu.alumno.yordan.taller_mecanico.security.dto.LoginRequest;
import edu.alumno.yordan.taller_mecanico.security.dto.NuevoUsuario;
import edu.alumno.yordan.taller_mecanico.model.enums.RolNombre;
import edu.alumno.yordan.taller_mecanico.security.JwtService;
import edu.alumno.yordan.taller_mecanico.service.RolService;
import edu.alumno.yordan.taller_mecanico.service.UsuarioService;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/usuarios")
@RequiredArgsConstructor
public class AuthController {

    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;
    private final PasswordEncoder passwordEncoder;
    private final UsuarioService usuarioService;
    private final RolService rolService;

    @Operation(summary = "Autenticacion: devuelve token JWT")
    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@Valid @RequestBody LoginRequest loginRequest) {
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(loginRequest.getNickname(), loginRequest.getPassword()));
        String token = jwtService.generateToken(authentication);
        UserDetails userDetails = (UserDetails) authentication.getPrincipal();
        return ResponseEntity.status(HttpStatus.OK).body(new AuthResponse(token, userDetails.getUsername(), userDetails.getAuthorities()));
    }

    @Operation(summary = "Registro de usuario")
    @PostMapping("/nuevo")
    public ResponseEntity<Mensaje> nuevo(@Valid @RequestBody NuevoUsuario nuevoUsuario, BindingResult bindingResult) {
        if (bindingResult.hasErrors()) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new Mensaje("Datos incorrectos"));
        }
        if (usuarioService.existsByNickname(nuevoUsuario.getNickname())) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new Mensaje("El nickname del usuario ya existe"));
        }
        if (usuarioService.existsByEmail(nuevoUsuario.getEmail())) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new Mensaje("El email del usuario ya existe"));
        }

        UsuarioDb usuarioDb = new UsuarioDb();
        usuarioDb.setNickname(nuevoUsuario.getNickname());
        usuarioDb.setEmail(nuevoUsuario.getEmail());
        usuarioDb.setPassword(passwordEncoder.encode(nuevoUsuario.getPassword()));
        usuarioDb.setActivo(true);

        Set<RolDb> rolesDb = new HashSet<>();
        rolesDb.add(rolService.getByRolNombre(RolNombre.ROLE_MECANICO).get());
        if (nuevoUsuario.getRoles() != null) {
            if (nuevoUsuario.getRoles().contains("ROLE_ADMIN")) {
                rolesDb.add(rolService.getByRolNombre(RolNombre.ROLE_ADMIN).get());
            }
            if (nuevoUsuario.getRoles().contains("ROLE_CLIENTE")) {
                rolesDb.add(rolService.getByRolNombre(RolNombre.ROLE_CLIENTE).get());
            }
            if (nuevoUsuario.getRoles().contains("ROLE_MECANICO")) {
                rolesDb.add(rolService.getByRolNombre(RolNombre.ROLE_MECANICO).get());
            }
        }
        usuarioDb.setRoles(rolesDb);

        usuarioService.save(usuarioDb);
        return ResponseEntity.status(HttpStatus.CREATED).body(new Mensaje("Usuario creado"));
    }
}
