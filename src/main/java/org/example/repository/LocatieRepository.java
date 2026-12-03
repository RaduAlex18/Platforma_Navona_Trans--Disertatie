package org.example.repository;

import org.example.entity.Locatie;
import org.example.enums.TipLocatie;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface LocatieRepository extends JpaRepository<Locatie,Long> {

    List<Locatie> findByTipLocatie(TipLocatie tipLocatie);
    List<Locatie> findByClientId(Long clientId);

}
