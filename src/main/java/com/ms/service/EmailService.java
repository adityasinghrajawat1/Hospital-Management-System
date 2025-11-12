package com.ms.service;

public interface EmailService
{
    void sendAppointmentEmail(String to ,String subject,String text);
}
