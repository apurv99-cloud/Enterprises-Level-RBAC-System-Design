package com.example.demo.Repository;

import com.example.demo.Entity.Users;
import com.example.demo.Entity.Users_Role;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface UserRoleRepository extends JpaRepository<Users_Role, Long> {
    List<Users_Role> findByUsers(Users users);
}
