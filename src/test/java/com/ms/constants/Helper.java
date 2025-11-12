package com.ms.constants;

import com.ms.utils.AgeCalculator;

import java.time.LocalDate;
import java.time.LocalTime;

public class Helper
{
    //  Department
    public static String CARDIO_DESC="Cardiology specializes in diagnosing and treating heart conditions, offering advanced care for cardiovascular health.";
    public static String CARDIO_IMG="cardio.jpeg";
    public static String CARDIO_ID="DEPT-001";
    public static String CARDIO_UPDATE_IMG="cardiology.svg";

    //  Doctor
    public static String DOCTOR_ID="DOC-001";
    public static String DOCTOR_NAME="Jagdish Kumar";
    public static String DOCTOR_DESIGNATION="Chief Medical Officer";
    public static String DOCTOR_EMAIL="jagdish@kumar11gmail.com";
    public static String DOCTOR_CONTACT="8899007766";
    public static String DOCTOR_DESCRIPTION="Expert in spine and nerve care.";
    public static Integer DOCTOR_AGE=35;
    public static Double DOCTOR_EXPERIENCE=8.0;
    public static Integer DOCTOR_CONSULTANCY_FEE=300;
    public static String DOCTOR_TWITTER="https://twitter.com/jagdishkumar";
    public static String DOCTOR_FACEBOOK="https://facebook.com/jagdishkumar";
    public static String DOCTOR_INSTAGRAM="https://instagram.com/jagdishkumar";
    public static String DOCTOR_LINKEDIN="https://linkedin.com/in/jagdishkumar";
    public static String DOCTOR_IMAGE="jagdish.jpeg";

    // Appointment
    public static String APPOINTMENT_ID="APT-001";
    public static LocalDate APPOINTMENT_DATE=LocalDate.now();
    public static String APPOINTMENT_STATUS="Scheduled";
    public static String APPOINTMENT_PURPOSE="General Check Up.";
    public static String APPOINTMENT_TIME="09:30 - 09:40";
    public static String APPOINTMENT_COMPLETED="Completed";
    public static Integer TOTAL_SLOTS=1;
    public static Integer BUFFER_TIME=30;

    // DoctorSlots
    public static String DOCTORSLOT_ID="DOCSLOT-001";

    // Patient
    public static String PATIENT_ID="Patient-001";
    public static String PATIENT_NAME="Patient Name";
    public static LocalDate PATIENT_DOB=LocalDate.of(2004,04,05);
    public static String PATIENT_GENDER="Male";
    public static Integer PATIENT_AGE= AgeCalculator.calculateAge(PATIENT_DOB);
    public static String PATIENT_CONTACT="9090787800";
    public static String PATIENT_EMAIL="patient@gmail.com";
    public static String PATIENT_ADDRESS="Apartment Towers, Flat No. 1xx, Unknown Street, State, Country";
    public static String PATIENT_BLOOD_GROUP="B+";
    public static Double PATIENT_BODY_WEIGHT=57.5;
    public static Integer PATIENT_HEIGHT=145;
    public static String PATIENT_IMAGE="patient.svg";

    // Doctor Slots
    public static LocalTime DS_BEGIN_TIME_1=LocalTime.of(9,0);
    public static LocalTime DS_END_TIME_1=LocalTime.of(10,0);
    public static LocalTime DS_BEGIN_TIME_2=LocalTime.of(10,0);
    public static LocalTime DS_END_TIME_2=LocalTime.of(11,0);
    public static String DS_ID = "123";

    // TimeSlot info
    public static String TS_ID = "slot1";
    public static LocalTime TS_START_TIME=LocalTime.of(21,0);
    public static LocalTime TS_END_TIME=LocalTime.of(22,0);
    public static LocalDate TS_DATE = LocalDate.now();
    public static Integer TS_PER_SLOT_TIME =30;
    public static Integer TS_BUFFER_TIME =5;

    public static LocalTime TS_UPDATED_START_TIME=LocalTime.of(22,0);
    public static LocalTime TS_UPDATED_END_TIME=LocalTime.of(23,0);

    // Medilab Services
    public static String MS_ID = "M1";
    public static String MS_NAME = "Pathology";
    public static String MS_DESCRIPTION = "Blood tests and diagnostics";
    public static String MS_IMAGE = "image.png";

    public static String MS_UPDATED_NAME = "UpdatedName";
    public static String MS_UPDATED_DESCRIPTION = "Updated Desc";
    public static String MS_UPDATED_IMAGE = "updated.png";

    //Email
    public static String EMAIL_TO ="test@example.com";
    public static String EMAIL_SUBJECT ="Test Subject";
    public static String EMAIL_TEXT ="Test Body";

}
