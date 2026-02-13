package org.university.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.university.entity.User;

public interface UserRepository extends JpaRepository<User,Long>{
	Optional<User> findByUsername(String username);
	Optional<User> findByEmail(String email);

}
