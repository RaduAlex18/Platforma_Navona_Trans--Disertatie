package org.example.repository;

import org.example.entity.Produs;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProdusRepository extends JpaRepository<Produs, Long> {

    List<Produs> findByAdr(Boolean adr);
    List<Produs> findByNrOnu(String nrOnu);

}
