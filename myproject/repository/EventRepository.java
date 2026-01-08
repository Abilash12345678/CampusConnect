package com.myproject.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.myproject.model.Event;
@Repository
public interface EventRepository extends JpaRepository<Event, Long>  {

}
