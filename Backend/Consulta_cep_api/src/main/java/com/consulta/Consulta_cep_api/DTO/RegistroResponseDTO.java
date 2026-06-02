package com.consulta.Consulta_cep_api.DTO;

import java.time.LocalDateTime;

public record RegistroResponseDTO(
        String cep,
        String logradouro,
        String bairro,
        String localidade,
        String uf,
        LocalDateTime dataConsulta
) {}
