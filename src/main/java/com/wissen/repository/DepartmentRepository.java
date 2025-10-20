package com.wissen.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.wissen.entity.Department;

public interface DepartmentRepository extends JpaRepository<Department, Long> { }
