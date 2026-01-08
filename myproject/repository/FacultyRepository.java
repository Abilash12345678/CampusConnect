package com.myproject.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.myproject.model.Faculty;

public interface FacultyRepository extends JpaRepository<Faculty, Long> {

}
