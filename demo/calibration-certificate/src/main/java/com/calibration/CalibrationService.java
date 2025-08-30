package com.calibration;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CalibrationService {

    @Autowired
    private CompanyRepository companyRepository;

    @Autowired
    private DeviceRepository deviceRepository;

    @Autowired
    private MeterReadingRepository meterReadingRepository;

    public double calculateObservedError(double standardReading, double dutAverage) {
        return standardReading - dutAverage;
    }

    public double calculateExpandedUncertainty(double uncertaintyTypeA, double uncertaintyTypeB, double coverageFactor) {
        return Math.sqrt(Math.pow(uncertaintyTypeA, 2) + Math.pow(uncertaintyTypeB, 2)) * coverageFactor;
    }

    public void saveCompany(Company company) {
        companyRepository.save(company);  // Save company data
    }

    public void saveDevice(Device device) {
        deviceRepository.save(device);  // Save device data
    }

    public void saveMeterReading(MeterReading meterReading) {
        meterReadingRepository.save(meterReading);  // Save meter reading data
    }
}

