package org.example.repository;

import org.example.entity.FirmaTransport;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface FirmaTransportRepository extends JpaRepository<FirmaTransport, Long> {

    Optional<FirmaTransport> findByContId(Long contId);
    boolean existsByCui(String cui);

}
