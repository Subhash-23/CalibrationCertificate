package com.calibration;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import lombok.Data;

@Entity
@Data
public class MeterReading {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private double range;
    private double standardReading;
    private double dutReading;
    private double average;
    private double observedError;
    private double allowedError;
    private double uncertaintyTypeA;
    private double uncertaintyTypeB;
    private double masterUncertainty;
    private double resolution;
    private double coverageFactor;
    private double expandedUncertainty;

    @ManyToOne
    private Device device;

}

