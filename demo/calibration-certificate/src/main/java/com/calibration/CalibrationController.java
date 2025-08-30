package com.calibration;

import org.apache.pdfbox.pdmodel.common.PDRectangle;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.pdmodel.font.PDType1Font;

import java.io.IOException;

@Controller
@RequestMapping("/calibration")
public class CalibrationController {

    @Autowired
    private CalibrationService calibrationService;

    @Autowired
    private CompanyRepository companyRepository;

    @Autowired
    private DeviceRepository deviceRepository;

    @Autowired
    private MeterReadingRepository meterReadingRepository;

    @GetMapping("/form")
    public String showForm(Model model) {
        model.addAttribute("company", new Company());
        model.addAttribute("device", new Device());
        model.addAttribute("meterReading", new MeterReading());
        return "form";
    }

    @PostMapping("/submit")
    public String submitForm(@ModelAttribute Company company, @ModelAttribute Device device,
          @ModelAttribute MeterReading meterReading, Model model) {

        meterReading.setObservedError(calibrationService.calculateObservedError(meterReading.getStandardReading(), meterReading.getAverage()));
        meterReading.setExpandedUncertainty(calibrationService.calculateExpandedUncertainty(meterReading.getUncertaintyTypeA(), meterReading.getUncertaintyTypeB(), meterReading.getCoverageFactor()));

        calibrationService.saveCompany(company);
        device.setCompany(company);
        calibrationService.saveDevice(device);
        meterReading.setDevice(device);
        calibrationService.saveMeterReading(meterReading);

        generatePDFReport(company, device, meterReading);

        return "result";
    }

    private void generatePDFReport(Company company, Device device, MeterReading meterReading) {
        try (PDDocument document = new PDDocument()) {
            PDPage page = new PDPage(PDRectangle.A4);
            document.addPage(page);

            PDPageContentStream contentStream = new PDPageContentStream(document, page);
            contentStream.beginText();
            contentStream.setFont(PDType1Font.HELVETICA_BOLD, 14);
            contentStream.newLineAtOffset(100, 750);

            contentStream.showText("Company Name: " + company.getName());
            contentStream.newLine();
            contentStream.showText("Address: " + company.getAddress());

            contentStream.newLine();
            contentStream.showText("Device: " + device.getNomenclature() + " (" + device.getModel() + ")");

            contentStream.newLine();
            contentStream.showText("Range: " + meterReading.getRange() + " V");
            contentStream.newLine();
            contentStream.showText("Observed Error: " + meterReading.getObservedError() + " V");

            contentStream.endText();
            contentStream.close();

            document.save("generated-report.pdf");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

}

