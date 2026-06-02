package com.consulta.Consulta_cep_api.Service;

import com.consulta.Consulta_cep_api.Entity.Usuario;
import com.consulta.Consulta_cep_api.Repository.UsuarioRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;

    public UsuarioService(
            UsuarioRepository usuarioRepository,
            PasswordEncoder passwordEncoder) {

        this.usuarioRepository = usuarioRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public Usuario salvar(Usuario usuario) {

        // Criptografa a senha antes de salvar
        usuario.setSenha(
                passwordEncoder.encode(usuario.getSenha())
        );

        // Define perfil padrão
        if (usuario.getRole() == null) {
            usuario.setRole("USER");
        }

        return usuarioRepository.save(usuario);
    }
}
