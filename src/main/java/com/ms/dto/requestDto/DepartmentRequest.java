package com.ms.dto.requestDto;

import com.ms.constant.Message;
import com.ms.enums.DepartmentName;
import com.ms.exception.RequestFailedException;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DepartmentRequest
{
    private String name;
    private String description;

    public void validate()
    {
        if ((name == null || name.isEmpty()) ||
            (description == null || description.isEmpty())
           )
            throw new RequestFailedException();

        DepartmentName.validate(name);
        validate(name,description);
    }

    public void validate(String name, String description)
    {
        if (name.length() < 3)
            throw new RequestFailedException(Message.NAME+Message.TAB+Message.IS+Message.TAB+Message.TOO+Message.TAB+Message.SHORT+Message.DOT);

        if (description.length() < 100)
            throw new RequestFailedException(Message.DESCRIPTION+Message.TAB+Message.IS+Message.TAB+Message.TOO+Message.TAB+Message.SHORT+Message.DOT);
    }
}
