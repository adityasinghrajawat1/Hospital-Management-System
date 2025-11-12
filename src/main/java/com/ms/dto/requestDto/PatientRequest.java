package com.ms.dto.requestDto;

import com.ms.constant.Message;
import com.ms.enums.Gender;
import com.ms.enums.InsuranceProvider;
import com.ms.exception.RequestFailedException;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.regex.Pattern;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PatientRequest
{
    private String name;
    private LocalDate dob;
    private String gender;
    private String contact;
    private String email;
    private String address;
    private String bloodGroup;
    private Double bodyWeight;
    private Integer height;
    private String image;

    public void validate()
    {
        if((name == null || name.isEmpty()) || (dob == null) || (gender == null || gender.isEmpty()) ||
           (contact == null || contact.isEmpty()) || (email == null || email.isEmpty()) ||
           (address == null || address.isEmpty()) ||
           (bloodGroup == null || bloodGroup.isEmpty()) || ( bodyWeight == null || bodyWeight < 0) ||
           (height == null || height < 50) || (image == null || image.isEmpty())
          )
            throw new RequestFailedException();

        Gender.validate(gender);
        validate(name,address,email,contact);
        validate(dob);
    }

    public void validate(LocalDate date)
    {
        // DOB validation: not in the future
        if (dob.isAfter(LocalDate.now())) {
            throw new RequestFailedException(Message.DOB+Message.TAB+Message.CANNOT+Message.TAB+Message.BE+Message.TAB
                    +Message.IN+Message.TAB+Message.THE+Message.TAB+Message.FUTURE+Message.DOT);
        }

        // Optional: Age must be at least 0 (or e.g., 1 year)
        int age = LocalDate.now().getYear() - dob.getYear();
        if (age < 0) {
            throw new RequestFailedException(Message.INVALID+Message.TAB+Message.DOB+Message.DOT);
        }
    }

    public void validate(String name, String address,String email,String contact)
    {
        if(name.length() < 3)
            throw new RequestFailedException(Message.NAME+Message.TAB+Message.IS+Message.TAB+Message.TOO
                                                +Message.TAB+Message.SHORT+Message.DOT);

        if (address.length() < 8)
            throw new RequestFailedException(Message.ADDRESS+Message.TAB+Message.IS+Message.TAB+Message.TOO
                                                +Message.TAB+Message.SHORT+Message.DOT);

        String emailRegex = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$";
        boolean isEmailValid = Pattern.matches(emailRegex, email);
        if (!isEmailValid)
            throw new RequestFailedException(Message.INVALID+Message.TAB+Message.EMAIL+Message.DOT);

        String mobileRegex = "^[6-9][0-9]{9}$";
        boolean isContactValid = Pattern.matches(mobileRegex, contact);
        if (!isContactValid)
            throw new RequestFailedException(Message.INVALID+Message.TAB+Message.CONTACT+Message.DOT);
    }
}
