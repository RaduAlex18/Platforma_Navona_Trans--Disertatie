package org.example.repository;

import org.example.entity.Cont;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ContRepository extends JpaRepository<Cont, Long> {

    Optional<Cont> findByUsername(String username);
    Optional<Cont> findByEmail(String email);
    boolean existsByUsername(String username);
    boolean existsByEmail(String email);

}
