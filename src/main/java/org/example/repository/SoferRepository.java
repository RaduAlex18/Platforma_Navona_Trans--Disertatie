package org.example.repository;

import org.example.entity.Sofer;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface SoferRepository extends JpaRepository<Sofer, Long> {

    Optional<Sofer> findByContId(Long contId);
    List<Sofer> findByFirmaTransportId(Long FirmaTransportId);
    boolean existsByCnp(String cnp);

}
