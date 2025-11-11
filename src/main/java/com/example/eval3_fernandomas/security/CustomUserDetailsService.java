package com.example.eval3_fernandomas.security;


import com.example.eval3_fernandomas.entity.Usuario;
import com.example.eval3_fernandomas.repository.UsuarioRepository;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.*;
import org.springframework.stereotype.Service;

import java.util.Collections;

@Service
public class CustomUserDetailsService implements UserDetailsService{
    private final UsuarioRepository usuarioRepo;

    public CustomUserDetailsService(UsuarioRepository usuarioRepo) {
        this.usuarioRepo = usuarioRepo;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Usuario usuario = usuarioRepo.findByNombreUsuario(username)
                .orElseThrow(() -> new UsernameNotFoundException("Usuario no encontrado: " + username));

        // Mapear rol a GrantedAuthority (usar prefijo ROLE_)
        String rolUpper = usuario.getRol().toUpperCase();
        String autoridad = "ROLE_" + rolUpper;

        return new User(
                usuario.getNombreUsuario(),
                usuario.getContrasenia(),
                Collections.singletonList(new SimpleGrantedAuthority(autoridad))
        );
    }
}
