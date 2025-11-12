package com.ms.transformer;

import com.ms.constant.Message;
import com.ms.dto.requestDto.MedilabServicesRequest;
import com.ms.dto.responseDto.MedilabServicesResponse;
import com.ms.entity.MedilabServices;
import com.ms.utils.IdGenerator;

import java.util.HashMap;
import java.util.Map;

public class MedilabServicesTransformer
{
    public static MedilabServicesResponse msTomsResponse(MedilabServices medilabServices)
    {
        Map<String,String> res = new HashMap<>();
        res.put(medilabServices.getName(),medilabServices.getDescription());

        MedilabServicesResponse servicesResponse = MedilabServicesResponse.builder()
                .medilabServices(res)
                .active(medilabServices.getIsActive())
                .build();
        return servicesResponse;
    }

    public static MedilabServicesResponse msTomsResponse(Map<String,String> servicesMap) {
        return MedilabServicesResponse.builder()
                .medilabServices(servicesMap)
                .build();
    }

    public static MedilabServices msRequestToMedilabServices(MedilabServicesRequest request)
    {
        MedilabServices ms = MedilabServices.builder()
                .id(IdGenerator.generateId())
                .isActive(Message.TRUE)
                .deleted(Message.FALSE)
                .name(request.getName())
                .description(request.getDescription())
                .image(request.getImage())
                .build();
        return ms;
    }

}
