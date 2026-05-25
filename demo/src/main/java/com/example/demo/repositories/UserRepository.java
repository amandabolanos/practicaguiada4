package com.example.demo.repositories;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.stereotype.Repository;
import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.entities.User;

@Repository

public interface UserRepository extends JpaRepository<User, BigDecimal> {
     default List<User> getAll() {
        return findAll();
    }

    Optional<User> findByResourceId(UUID resourceId);

    default User addUser(User user){
        return save(user);
    }

    default User updateUser(User user){
        return save(user);
    }

    default User getByResourceId(UUID resourceId){
        return this.findByResourceId(resourceId).orElse(null);

    }
}
