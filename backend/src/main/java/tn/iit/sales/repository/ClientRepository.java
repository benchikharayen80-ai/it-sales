package tn.iit.sales.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.iit.sales.entities.Client;

public interface ClientRepository extends JpaRepository<Client, Long> {
    boolean existsByEmail(String email);
    boolean existsByEmailAndIdNot(String email, Long id);
}