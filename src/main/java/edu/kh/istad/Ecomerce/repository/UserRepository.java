package edu.kh.istad.Ecomerce.repository;

import edu.kh.istad.Ecomerce.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;
@Repository

public interface UserRepository extends JpaRepository<User,UUID> {

    List<User> id(UUID id);

    boolean existsByUsernameIsAndIsActive(String username,boolean isActive);

    Optional<User> findAllByUsernameAndIsActiveTrue(String username);


    List<User> findByFullNameStartsWithIgnoreCase(String fullName);

    // Infix
    List<User> findByFullNameContainsIgnoreCase(String fullName);

    List<User> findByFullNameStartingWithIgnoreCase(String search);

    Optional<Object> findByUsernameAndIsActiveTrue(String username);
}


