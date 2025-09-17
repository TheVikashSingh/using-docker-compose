package com.example.aprtmentsociety.people_database.service;

import com.example.aprtmentsociety.people_database.model.People;
import com.example.aprtmentsociety.people_database.repository.PeopleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PeopleServiceImpl implements PeopleService{

    @Autowired
    PeopleRepository peopleRepository;

    @Override
    public List<People> getListOfPeople() {
        return peopleRepository.findAll().stream().toList();
    }
}
