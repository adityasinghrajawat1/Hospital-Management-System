package com.ms.serviceImpl;

import com.ms.constant.Message;
import com.ms.dto.requestDto.MedilabServicesRequest;
import com.ms.dto.responseDto.MedilabServicesResponse;
import com.ms.entity.MedilabServices;
import com.ms.exception.AlreadyPresentException;
import com.ms.exception.NotFoundException;
import com.ms.repository.MedilabServicesRepository;
import com.ms.service.MedilabServicesService;
import com.ms.transformer.MedilabServicesTransformer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.stream.Collectors;

@Service
public class MedilabServicesServiceImpl implements MedilabServicesService
{
    @Autowired
    private MedilabServicesRepository repository;

    @Override
    public MedilabServicesResponse getAll()
    {
        Map<String,String> servicesMap = repository.findAll().stream().collect(Collectors.toMap(
                MedilabServices::getName,
                MedilabServices::getDescription
        ));
        if (servicesMap.isEmpty())
            throw NotFoundException.getExceptionWithDesc(Message.SERVICES);
        return MedilabServicesTransformer.msTomsResponse(servicesMap);
    }

    @Override
    public MedilabServicesResponse add(MedilabServicesRequest request)
    {
        request.validate();

        boolean exists = repository.existsByName(request.getName());

        if (exists)
            throw AlreadyPresentException.getExceptionWithDesc(Message.MLSERVICE);


        MedilabServices ms = MedilabServicesTransformer.msRequestToMedilabServices(request);
        repository.save(ms);

        return MedilabServicesTransformer.msTomsResponse(ms);
    }

    @Override
    public MedilabServicesResponse getById(String id) {

        MedilabServices medilabServices = repository.findById(id)
                .orElseThrow(() -> NotFoundException.getExceptionWithDesc(Message.MLSERVICE));

        return MedilabServicesTransformer.msTomsResponse(medilabServices);
    }

    @Override
    public MedilabServicesResponse update(String id, MedilabServicesRequest request) {
        MedilabServices medilabServices = repository.findById(id)
                .orElseThrow(() -> NotFoundException.getExceptionWithDesc(Message.MLSERVICE));

        request.validate();

        repository.findByNameAndIdNot(request.getName(), id)
                .ifPresent(existing -> {
                    throw AlreadyPresentException.getExceptionWithDesc(Message.MLSERVICE);
                });

        medilabServices.setName(request.getName());
        medilabServices.setDescription(request.getDescription());
        medilabServices.setImage(request.getImage());

        repository.save(medilabServices);

        return MedilabServicesTransformer.msTomsResponse(medilabServices);
    }

    @Override
    public MedilabServicesResponse serviceStatus(String id)
    {
        MedilabServices medilabServices = repository.findById(id)
                .orElseThrow(() -> NotFoundException.getExceptionWithDesc(Message.MLSERVICE));

        medilabServices.setIsActive(medilabServices.getIsActive() ? Message.FALSE:Message.TRUE);
        repository.save(medilabServices);
        return MedilabServicesTransformer.msTomsResponse(medilabServices);
    }

}
