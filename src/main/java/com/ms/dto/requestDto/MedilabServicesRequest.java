package com.ms.dto.requestDto;

import com.ms.exception.RequestFailedException;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class MedilabServicesRequest
{
    private String name;
    private String description;
    private String image;

    public void validate()
    {
        if ((name == null || name.isEmpty()) || (description == null || description.isEmpty()) ||
            (image == null || image.isEmpty())
            )
            throw new RequestFailedException();
    }
}
