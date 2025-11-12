package com.ms.repository;

import com.ms.entity.Department;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface DepartmentRepository extends JpaRepository<Department,String>
{
    Boolean existsByName(String name);

    Optional<Department> findByName(String name);
}
