
package com.ejemplo.gestionusuariosweb.repositories;

import com.ejemplo.gestionusuariosweb.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
}
