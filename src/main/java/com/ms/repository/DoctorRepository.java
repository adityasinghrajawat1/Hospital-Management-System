package com.ms.repository;

import com.ms.entity.Doctor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;

public interface DoctorRepository extends JpaRepository<Doctor,String> {

    Boolean existsByEmailAndContact(String email,String contact);

    Optional<Doctor> findByEmailAndContact(String email,String contact);

    List<Doctor> findAllByDepartmentId(String deptId);
}
