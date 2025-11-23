package com.app.authservice.repository;

import com.app.authservice.entity.User;
import org.springframework.data.jpa.repository.support.JpaRepositoryImplementation;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepositoryImplementation<User,Long> {
    @Override
    Optional<User> findById(Long id);

    Optional<User> findByUserName(String userName);

    boolean existsByUserName(String userName);
}
