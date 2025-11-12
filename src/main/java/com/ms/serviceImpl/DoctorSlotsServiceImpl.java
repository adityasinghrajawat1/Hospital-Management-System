package com.ms.serviceImpl;

import com.ms.constant.Message;
import com.ms.entity.Doctor;
import com.ms.entity.DoctorSlots;
import com.ms.exception.NotFoundException;
import com.ms.repository.DoctorSlotsRepository;
import com.ms.service.DoctorSlotsService;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Transactional
public class DoctorSlotsServiceImpl implements DoctorSlotsService
{
    @Autowired
    private DoctorSlotsRepository doctorSlotsRepository;

    @Override
    public List<DoctorSlots> saveAll(List<DoctorSlots> slots) {
        return doctorSlotsRepository.saveAll(slots);
    }

    @Override
    public void delete(String id) {
        doctorSlotsRepository.deleteById(id);
    }

    @Override
    public DoctorSlots findById(String id) {
        DoctorSlots doctorSlots = doctorSlotsRepository.findById(id)
                .orElseThrow(() -> NotFoundException.getExceptionWithDesc(Message.DOCTORSLOT));
        return doctorSlots;
    }
}
