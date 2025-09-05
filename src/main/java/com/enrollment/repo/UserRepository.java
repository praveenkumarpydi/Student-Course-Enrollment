package com.enrollment.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.enrollment.entity.User;

public interface UserRepository extends JpaRepository<User, Long>{

}
