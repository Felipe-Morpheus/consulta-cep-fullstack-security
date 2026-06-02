package com.consulta.Consulta_cep_api.Repository;

import com.consulta.Consulta_cep_api.Entity.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository

public interface UsuarioRepository extends JpaRepository <Usuario, Long> {



    Optional<Usuario> findByEmail(String email);
}
