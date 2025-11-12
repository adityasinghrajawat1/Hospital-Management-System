package com.ms.serviceImpl;

import com.ms.constants.Helper;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.*;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class EmailServiceImplTest {

    @Mock
    private JavaMailSender mailSender;

    @InjectMocks
    private EmailServiceImpl emailService;

    @Test
    void sendAppointmentEmail_success() throws InterruptedException {
        String to = Helper.EMAIL_TO;
        String subject = Helper.EMAIL_SUBJECT;
        String text = Helper.EMAIL_TEXT;

        emailService.sendAppointmentEmail(to, subject, text);

        // Wait for async thread to execute
        Thread.sleep(100);
        verify(mailSender, times(1)).send(any(SimpleMailMessage.class));
    }

    @Test
    void sendAppointmentEmail_fail() throws InterruptedException {
        doThrow(new RuntimeException("SMTP Error")).when(mailSender).send(any(SimpleMailMessage.class));

        emailService.sendAppointmentEmail(Helper.EMAIL_TO, Helper.EMAIL_SUBJECT, Helper.EMAIL_TEXT);

        // Wait for async thread
        Thread.sleep(100);
        verify(mailSender, times(1)).send(any(SimpleMailMessage.class));
    }
}
