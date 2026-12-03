package org.example.repository;

import org.example.entity.Camion;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface CamionRepository extends JpaRepository<Camion, Long> {

    Optional<Camion> findByNrInmatriculare(String nrInmatriculare);
    Optional<Camion> findBySoferId(Long soferId);
    List<Camion> findBySoferIsNull();

}
