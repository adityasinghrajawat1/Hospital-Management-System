package com.ms.dto.responseDto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Map;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class MedilabServicesResponse
{
    private Map<String,String> medilabServices;
    private Boolean active;
}
