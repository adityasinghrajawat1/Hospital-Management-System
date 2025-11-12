package com.ms.service;

import com.ms.dto.requestDto.MedilabServicesRequest;
import com.ms.dto.responseDto.MedilabServicesResponse;

public interface MedilabServicesService
{
    MedilabServicesResponse getAll();

    MedilabServicesResponse add(MedilabServicesRequest request);

    MedilabServicesResponse getById(String id);

    MedilabServicesResponse update(String id , MedilabServicesRequest request);

    MedilabServicesResponse serviceStatus(String id);
}
