package com.ainyx.ainyx_java_backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ainyx.ainyx_java_backend.model.User;

@Repository
public interface UserRepository extends JpaRepository<User, Integer> {
}
