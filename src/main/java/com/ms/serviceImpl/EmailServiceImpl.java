package com.ms.serviceImpl;

import com.ms.service.EmailService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailServiceImpl implements EmailService
{
    @Autowired
    private JavaMailSender mailSender;

    public void sendAppointmentEmail(String to ,String subject,String text)
    {
        new Thread(() -> {
            try {
                SimpleMailMessage mailMessage = new SimpleMailMessage();

                mailMessage.setTo(to);
                mailMessage.setSubject(subject);
                mailMessage.setText(text);

                mailSender.send(mailMessage);

                System.out.println("Email sent to : "+to);
            }
            catch (Exception e)
            {
                System.err.println("Failed to send email to : "+to+" - "+e.getMessage());
            }
        }).start();
    }
}
