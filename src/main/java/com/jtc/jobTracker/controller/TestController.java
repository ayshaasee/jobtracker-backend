package com.jtc.jobTracker.controller;

import org.springframework.web.bind.annotation.CrossOrigin;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.jtc.jobTracker.entity.Application;
import com.jtc.jobTracker.repository.ApplicationRepository;
@CrossOrigin(origins = "http://localhost:5173")@RestController
public class TestController {

    @Autowired
    private ApplicationRepository repository;

    @GetMapping("/")
    public String test() {
        return "Backend Working Successfully";
    }

    @PostMapping("/add")
    public Application addApplication(@RequestBody Application application) {
        return repository.save(application);
    }

    // ADD HERE
    @GetMapping("/all")
    public List<Application> getAllApplications() {
        return repository.findAll();
    }
    @DeleteMapping("/delete/{id}")
    public String deleteApplication(
            @PathVariable Long id) {

        repository.deleteById(id);

        return "Application Deleted Successfully";
    }
    @PutMapping("/update/{id}")
    public Application updateApplication(
            @PathVariable Long id,
            @RequestBody Application updatedApplication) {

        Application application = repository.findById(id).orElse(null);

        if (application != null) {

            application.setCompanyName(updatedApplication.getCompanyName());
            application.setRole(updatedApplication.getRole());
            application.setStatus(updatedApplication.getStatus());

            return repository.save(application);
        }

        return null;
    }
    @GetMapping("/search/{companyName}")
    public List<Application> searchByCompany(
            @PathVariable String companyName) {

        return repository.findByCompanyName(companyName);
    }
    @GetMapping("/status/{status}")
    public List<Application> getByStatus(
            @PathVariable String status) {

        return repository.findByStatus(status);
    }
    @GetMapping("/application/{id}")
    public Application getApplicationById(
            @PathVariable Long id) {

        return repository.findById(id).orElse(null);
    }
    
}