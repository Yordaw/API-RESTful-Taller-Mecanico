package edu.alumno.yordan.taller_mecanico.security;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;

public interface JwtService {
    String generateToken(Authentication authentication);
    String getNicknameFromToken(String token);
    boolean isTokenValid(String token, UserDetails userDetails);
}
