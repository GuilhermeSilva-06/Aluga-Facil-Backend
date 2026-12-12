package com.example.alugal_facil_api.repositories;

import com.example.alugal_facil_api.domain.user.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User,String> {
}
