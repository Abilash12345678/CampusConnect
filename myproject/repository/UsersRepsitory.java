package com.myproject.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.myproject.model.Users;
@Repository
public interface UsersRepsitory extends JpaRepository<Users, Long> {

}
