package com.ms.repository;

import com.ms.entity.Patient;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PatientRepository extends JpaRepository<Patient,String>
{
    Boolean existsByEmailAndContact(String email,String contactr);
}
