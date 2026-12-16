package com.springflow.security.repo;

import com.springflow.security.entity.User;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepo extends JpaRepository<User, Long> {

//    Optional<User> readUserByName(String name);

    @EntityGraph(attributePaths = {"role"})
    Optional<User> readUserByName(String name);

    @EntityGraph(attributePaths = {"role"})
    Optional<User> readUserById(Long id);
}
