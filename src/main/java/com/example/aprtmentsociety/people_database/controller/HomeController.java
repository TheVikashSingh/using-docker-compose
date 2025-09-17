package com.example.aprtmentsociety.people_database.controller;


import com.example.aprtmentsociety.people_database.model.People;
import com.example.aprtmentsociety.people_database.service.PeopleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class HomeController {

    @Autowired
    PeopleService peopleService;

    @GetMapping
    public List<People> showPeople(){
        return peopleService.getListOfPeople();
    }

}
