package org.example.security3.repository;

import org.example.security3.entity.UsersData;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserJpaRepository extends JpaRepository<UsersData, Long> {
    Optional<UsersData> findByUsername(String username);
}
