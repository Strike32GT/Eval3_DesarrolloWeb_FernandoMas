package com.example.eval3_fernandomas.aspect;


import com.example.eval3_fernandomas.entity.Bitacora;
import com.example.eval3_fernandomas.entity.Usuario;
import com.example.eval3_fernandomas.repository.BitacoraRepository;
import com.example.eval3_fernandomas.repository.UsuarioRepository;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.Optional;

@Aspect
@Component
public class AuditoriaAspect {
    private final BitacoraRepository bitacoraRepository;
    private final UsuarioRepository usuarioRepository;

    public AuditoriaAspect(BitacoraRepository bitacoraRepository, UsuarioRepository usuarioRepository) {
        this.bitacoraRepository = bitacoraRepository;
        this.usuarioRepository = usuarioRepository;
    }

    /**
     * Punto de corte para métodos que modifiquen datos: crear, guardar, eliminar, actualizar.
     */
    @Pointcut("execution(* com.example.eval3_fernandomas.service.*.guardar*(..)) || " +
            "execution(* com.example.eval3_fernandomas.service.*.crear*(..)) || " +
            "execution(* com.example.eval3_fernandomas.service.*.eliminar*(..)) || " +
            "execution(* com.example.eval3_fernandomas.service.*.actualizar*(..))")
    public void operacionesCriticas(){}

    @AfterReturning("operacionesCriticas()")
    public void registrarAccion(JoinPoint jp){
        String metodo = jp.getSignature().getName();
        String accion = "Ejecución del método: " + metodo;

        // obtener usuario autenticado si existe
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        Usuario usuarioEntity = null;

        if (auth != null && auth.isAuthenticated() && !"anonymousUser".equals(auth.getPrincipal())) {
            String nombreUsuario = auth.getName();
            Optional<Usuario> u = usuarioRepository.findByNombreUsuario(nombreUsuario);
            if (u.isPresent()) usuarioEntity = u.get();
        }

        Bitacora b = Bitacora.builder()
                .usuario(usuarioEntity)
                .accion(accion)
                .fechaHora(LocalDateTime.now())
                .build();

        bitacoraRepository.save(b);
    }
}
