package com.consulta.Consulta_cep_api.Controller;

import com.consulta.Consulta_cep_api.Entity.Usuario;
import com.consulta.Consulta_cep_api.Service.UsuarioService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/usuarios")
public class UsuarioController {

    private final UsuarioService usuarioService;

    public UsuarioController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    @PostMapping
    public Usuario cadastrar (@RequestBody Usuario usuario) {
        return usuarioService.salvar(usuario);
    }
}
