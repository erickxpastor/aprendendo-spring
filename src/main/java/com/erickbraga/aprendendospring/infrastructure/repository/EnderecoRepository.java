package com.erickbraga.aprendendospring.infrastructure.repository;

import com.erickbraga.aprendendospring.infrastructure.entity.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EnderecoRepository extends JpaRepository<Usuario, Long> {
}
