package org.example.repository;

import org.example.entity.Remorca;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface RemorcaRepository extends JpaRepository<Remorca, Long> {

    Optional<Remorca> findByNrInmatriculare(String nrInmatriculare);

}
