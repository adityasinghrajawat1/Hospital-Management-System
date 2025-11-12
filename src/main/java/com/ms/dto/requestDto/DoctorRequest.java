package com.ms.dto.requestDto;

import com.ms.constant.Message;
import com.ms.enums.DepartmentName;
import com.ms.enums.Specialization;
import com.ms.exception.RequestFailedException;
import lombok.*;

import java.util.regex.Pattern;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DoctorRequest
{
    private String name;
    private String designation;
    private String email;
    private String contact;
    private String description;
    private Integer age;
    private Double experience;
    private Integer consultancyFee;
    private String twitter;
    private String facebook;
    private String instagram;
    private String linkedIn;
    private String image;


    public void validate()
    {
        if ((name == null || name.isEmpty()) || (designation == null || designation.isEmpty())
            || (email == null || email.isEmpty()) || (consultancyFee == null || consultancyFee < 0)
            || (contact == null || contact.isEmpty()) || (image == null || image.isEmpty())
            || (age == null || age < 20 || age > 90) || (experience > age  || experience < 0)

        )
            throw new RequestFailedException();

        validate(name,designation,email,contact);
        validate(description,twitter,facebook,instagram,linkedIn);

    }

    public void validate(String name,String designation ,String email,String contact)
    {
        if (name.length() < 3)
            throw new RequestFailedException(Message.NAME+Message.TAB+Message.IS+Message.TAB+Message.TOO+Message.TAB+Message.SHORT+Message.DOT);

        if (designation.length() < 3)
            throw new RequestFailedException(Message.DESIGNATION+Message.TAB+Message.IS+Message.TAB+Message.TOO+Message.TAB+Message.SHORT+Message.DOT);

        String emailRegex = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$";
        boolean isEmailValid = Pattern.matches(emailRegex, email);
        if (!isEmailValid)
            throw new RequestFailedException(Message.INVALID+Message.TAB+Message.EMAIL+Message.DOT);

        String mobileRegex = "^[6-9][0-9]{9}$";
        boolean isContactValid = Pattern.matches(mobileRegex, contact);
        if (!isContactValid)
            throw new RequestFailedException(Message.INVALID+Message.TAB+Message.CONTACT+Message.DOT);

    }

    public void validate(String name)
    {

    }

    public void validate(String descp,String twitter,String facebook ,String instagram,String linkedIn)
    {
        if (descp.length() < 30)
            throw new RequestFailedException(Message.DESCRIPTION+Message.TAB+Message.IS+Message.TAB+Message.TOO+Message.TAB+Message.SHORT+Message.DOT);

        if (twitter.length() < 30)
            throw new RequestFailedException(Message.INVALID+Message.TAB+Message.TWITTER+Message.TAB+Message.URL+Message.DOT);

        if (facebook.length() < 30)
                throw new RequestFailedException(Message.INVALID+Message.TAB+Message.FACEBOOK+Message.TAB+Message.URL+Message.DOT);

        if (instagram.length() < 30)
                throw new RequestFailedException(Message.INVALID+Message.TAB+Message.INSTAGRAM+Message.TAB+Message.URL+Message.DOT);

        if (linkedIn.length() < 30)
                throw new RequestFailedException(Message.INVALID+Message.TAB+Message.LINKEDIN+Message.TAB+Message.URL+Message.DOT);
    }
}
