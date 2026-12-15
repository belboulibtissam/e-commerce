package com.ibtissam.clientms.repositories;

import com.ibtissam.clientms.entities.Client;
import org.springframework.data.jpa.repository.JpaRepository;
public interface ClientRepository extends JpaRepository<Client, Long> {
}
