package com.ms.repository;

import com.ms.entity.MedilabServices;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface MedilabServicesRepository extends JpaRepository<MedilabServices,String>
{
    Boolean existsByName(String name);

    Optional<MedilabServices> findByNameAndIdNot(String name, String id);
}
