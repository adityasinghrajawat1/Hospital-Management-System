package com.ms.service;

import com.ms.entity.DoctorSlots;

import java.util.List;

public interface DoctorSlotsService
{
    List<DoctorSlots> saveAll(List<DoctorSlots> slots);
    void delete(String id);
    DoctorSlots findById(String id);
}
