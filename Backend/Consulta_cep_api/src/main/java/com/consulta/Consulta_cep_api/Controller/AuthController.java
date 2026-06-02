package com.consulta.Consulta_cep_api.Controller;

import com.consulta.Consulta_cep_api.DTO.LoginRequestDTO;
import com.consulta.Consulta_cep_api.DTO.LoginResponseDTO;
import com.consulta.Consulta_cep_api.Security.JwtService;
import com.consulta.Consulta_cep_api.Service.AuthService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@CrossOrigin(origins = "http://localhost:4200")  //local do front
public class AuthController {

    private final AuthService authService;
    private final JwtService jwtService;

    public AuthController(AuthService authService, JwtService jwtService) {
        this.authService = authService;
        this.jwtService = jwtService;
    }

    @PostMapping("/login")
    public LoginResponseDTO login(@RequestBody LoginRequestDTO request) {
        return authService.login(request);
    }

    @GetMapping("/token")
    public String token() {
        return jwtService.generateToken("teste@gmail.com");
    }
}