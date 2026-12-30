package com.msn.hospital_appointment_management.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalTime;

@Entity
@Table(name = "appointments")
@Setter
@Getter
public class HospitalEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String patientName;
    private String doctorName;
    private Integer patientAge;
    private LocalDate appointmentDate;
    private LocalTime appointmentTime;
    private String reason;
    private String appointmentStatus;
}
