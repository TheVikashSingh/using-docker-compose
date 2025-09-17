package com.example.aprtmentsociety.people_database.repository;

import com.example.aprtmentsociety.people_database.model.People;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PeopleRepository extends JpaRepository<People,Long> {
}
