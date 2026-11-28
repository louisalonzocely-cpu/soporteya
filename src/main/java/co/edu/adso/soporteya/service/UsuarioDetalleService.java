package co.edu.adso.soporteya.service;

import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import co.edu.adso.soporteya.model.Usuario;
import co.edu.adso.soporteya.repository.UsuarioRepository;

@Service 
public class UsuarioDetalleService implements UserDetailsService{

    private final UsuarioRepository usuarios;

    public UsuarioDetalleService(UsuarioRepository usuarios) {
        this.usuarios = usuarios;
    }

    @Override
    @Transactional(readOnly = true)
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        Usuario usuario = usuarios.findByEmail(email.trim().toLowerCase())
                .filter(u -> u.getPassword() != null)
                .orElseThrow(() -> new UsernameNotFoundException("Usuario o contraseña incorrectos"));
        return User.withUsername(usuario.getEmail())
                .password(usuario.getPassword())          // el hash BCrypt guardado
                .roles(usuario.getRol().name())           // ROLE_SOLICITANTE, ROLE_TECNICO…
                .disabled(!usuario.isActivo())            // un usuario desactivado no entra
                .build();
    }
}
