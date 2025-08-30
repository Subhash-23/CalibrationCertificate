package com.calibration;

import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;

@Entity
@Data
public class Company {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String address;
    private String certificateNo;
    private String urlNo;
    private String srfNo;
    private LocalDate calibrationDate;
    private LocalDate nextDueDate;
    private String contactPerson;
}

