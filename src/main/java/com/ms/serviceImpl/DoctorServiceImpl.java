package com.ms.serviceImpl;

import com.ms.constant.Message;
import com.ms.dto.requestDto.DoctorRequest;
import com.ms.dto.responseDto.DoctorDetails;
import com.ms.dto.responseDto.DoctorResponse;
import com.ms.entity.Department;
import com.ms.entity.Doctor;
import com.ms.exception.AlreadyPresentException;
import com.ms.exception.NotFoundException;
import com.ms.repository.DoctorRepository;
import com.ms.service.DepartmentService;
import com.ms.service.DoctorService;
import com.ms.transformer.DepartmentTransformer;
import com.ms.transformer.DoctorTransformer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DoctorServiceImpl implements DoctorService
{
    @Autowired
    private DoctorRepository doctorRepository;

    @Autowired
    private DepartmentService departmentService;

    @Override
    public List<DoctorDetails> getAllDoctors() {
        List<Doctor> doctors =  doctorRepository.findAll();
        if (doctors.isEmpty())
            throw NotFoundException.getExceptionWithDesc(Message.DOCTOR);

        List<DoctorDetails> details = doctors.stream()
                .map(DoctorTransformer::doctorToDoctorDetails)
                .toList();
        return details;
    }

    @Override
    public DoctorResponse save(String deptId,DoctorRequest doctorRequest)
    {
        Department department = departmentService.getById(deptId);

        doctorRequest.validate();

        if (doctorRepository.existsByEmailAndContact(doctorRequest.getEmail(),doctorRequest.getContact()))
            throw AlreadyPresentException.getExceptionWithDesc(Message.DOCTOR);

        Doctor doctor = DoctorTransformer.doctorRequestToDoctor(doctorRequest);
        doctor.setDepartment(department);
        doctorRepository.save(doctor);
        return DoctorTransformer.doctorToDoctorResponse(doctor);
    }

    @Override
    public Doctor findById(String id) {
         Doctor doctor = doctorRepository.findById(id)
                .orElseThrow(() -> NotFoundException.getExceptionWithDesc(Message.DOCTOR));
         return doctor;
    }

    @Override
    public DoctorDetails update(String id, DoctorRequest doctorRequest) {

        Doctor doctor = doctorRepository.findById(id)
                .orElseThrow(() -> NotFoundException.getExceptionWithDesc(Message.DOCTOR));

        doctorRequest.validate();

        // Update fields directly
        doctor.setName(doctorRequest.getName());
        doctor.setEmail(doctorRequest.getEmail());
        doctor.setContact(doctorRequest.getContact());
        //doctor.setDepartment(department.getDisplayName());
        //doctor.setSpecialization(specialization.getDisplayName());
        doctor.setAge(doctorRequest.getAge());
        doctor.setExperience(doctorRequest.getExperience());
        doctor.setConsultancyFee(doctorRequest.getConsultancyFee());
        doctor.setImage(doctorRequest.getImage());

        // Save updated doctor
        Doctor updatedDoctor = doctorRepository.save(doctor);

        return DoctorTransformer.doctorToDoctorDetails(updatedDoctor);
    }


    @Override
    public String delete(String id) {
        doctorRepository.findById(id)
                .orElseThrow(() -> NotFoundException.getExceptionWithDesc(Message.DOCTOR));
        doctorRepository.deleteById(id);
        return Message.DOCTOR+Message.TAB+Message.DELETED+Message.TAB+Message.SUCCESSFULLY+Message.DOT;
    }

    @Override
    public DoctorResponse doctorActiveInactive(String id) {
        Doctor doctor = doctorRepository.findById(id)
                .orElseThrow(() -> NotFoundException.getExceptionWithDesc(Message.DOCTOR));

        doctor.setIsActive(doctor.getIsActive() ? Boolean.FALSE:Boolean.TRUE);
        doctorRepository.save(doctor);
        return DoctorTransformer.doctorToDoctorResponse(doctor);
    }

    @Override
    public Doctor getById(String id) {
        Doctor doctor = doctorRepository.findById(id)
                .orElseThrow(() -> NotFoundException.getExceptionWithDesc(Message.DOCTOR));
        return doctor;
    }

    @Override
    public List<Doctor> findDoctorsByDepartment(String deptId)
    {
            departmentService.findById(deptId);

            List<Doctor> doctors = doctorRepository.findAllByDepartmentId(deptId);

            if (doctors.isEmpty())
                throw new  NotFoundException(
                        Message.DOCTOR + Message.TAB + Message.NOT + Message.TAB +
                        Message.FOUND + Message.TAB + Message.IN + Message.TAB +
                        Message.THIS + Message.TAB + Message.DEPARTMENT + Message.DOT);

            return doctors;
    }
}
