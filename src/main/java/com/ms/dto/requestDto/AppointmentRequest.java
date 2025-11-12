package com.ms.dto.requestDto;

import com.ms.constant.Message;
import com.ms.entity.Doctor;
import com.ms.entity.Patient;
import com.ms.enums.Status;
import com.ms.exception.RequestFailedException;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AppointmentRequest
{
    private LocalDate appointmentDate;
    private String purpose;

    public void validate()
    {
        if((appointmentDate == null ||
           appointmentDate.isBefore(LocalDate.now()) ) ||
           (purpose == null || purpose.isEmpty())
        )
            throw new RequestFailedException();
    }

    public void validate(String purpose)
    {
        if (purpose.length() < 5)
            throw new RequestFailedException(Message.PURPOSE+Message.TAB+Message.IS+Message.TAB+Message.TOO+Message.TAB+Message.SHORT+Message.DOT);
    }
}
