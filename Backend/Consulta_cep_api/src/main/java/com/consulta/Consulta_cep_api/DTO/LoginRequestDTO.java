package com.consulta.Consulta_cep_api.DTO;

import jakarta.validation.constraints.Email;

public record LoginRequestDTO(
        @Email(message = "Email deve ser válido")
        String email,
        String senha
) {
}
