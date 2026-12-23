package com.example.emplaptoptdemo.repo;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import com.example.emplaptoptdemo.model.Employee;

@Repository
public interface EmployeeRepo extends JpaRepository<Employee, Integer> {

    List<Employee> findByExperienceGreaterThan(int exp);
    List<Employee> findTop3ByOrderBySalaryDesc();

    @Query(value = "SELECT * FROM employee WHERE salary > :minSalary AND department = :dept", nativeQuery = true)
    List<Employee> findHighEarnersInDept(@Param("minSalary") int minSalary, @Param("dept") String dept);
}