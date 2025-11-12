package com.ms.repository;

import com.ms.entity.MedicalRecord;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MedicalRecordRepository  extends JpaRepository<MedicalRecord,String> {
}
