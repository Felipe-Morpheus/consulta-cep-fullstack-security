package com.consulta.Consulta_cep_api.Service;

import com.consulta.Consulta_cep_api.DTO.LoginRequestDTO;
import com.consulta.Consulta_cep_api.DTO.LoginResponseDTO;
import com.consulta.Consulta_cep_api.Entity.Usuario;
import com.consulta.Consulta_cep_api.Repository.UsuarioRepository;
import com.consulta.Consulta_cep_api.Security.JwtService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    public AuthService(UsuarioRepository usuarioRepository,
                       PasswordEncoder passwordEncoder,
                       JwtService jwtService) {
        this.usuarioRepository = usuarioRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
    }

    public LoginResponseDTO login(LoginRequestDTO request) {

        Usuario usuario = usuarioRepository.findByEmail(request.email())
                .orElseThrow(() -> new RuntimeException("Usuário não encontrado"));

        if (!passwordEncoder.matches(request.senha(), usuario.getSenha())) {
            throw new RuntimeException("Senha inválida");
        }

        String token = jwtService.generateToken(usuario.getEmail());

        return new LoginResponseDTO(token);
    }
}