package com.jtc.jobTracker.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.jtc.jobTracker.entity.Application;

public interface ApplicationRepository
extends JpaRepository<Application, Long> {

    List<Application> findByCompanyName(String companyName);

    List<Application> findByStatus(String status);
}