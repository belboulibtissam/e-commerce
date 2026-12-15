package com.ibtissam.commandems.repositories;

import com.ibtissam.commandems.entities.Commande;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CommandeRepository extends JpaRepository<Commande, Long> {
}
