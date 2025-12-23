package com.srt;

import org.junit.Test;
import static org.junit.Assert.*;

/**
 * Tests for the encapsulated fields in ReportGenerator.
 */
public class ReportGeneratorEncapsulationTest {

    @Test
    public void testGetReportType() {
        ReportGenerator generator = new ReportGenerator("data", "PDF");
        assertEquals("PDF", generator.getReportType());
    }

    @Test
    public void testSetReportType() {
        ReportGenerator generator = new ReportGenerator("data", "PDF");
        generator.setReportType("CSV");
        assertEquals("CSV", generator.getReportType());
        
        // Verify that changing the report type affects the output
        String report = generator.generateReport();
        assertTrue(report.contains(ReportConstants.CSV_HEADER));
    }

    @Test
    public void testGetRawData() {
        ReportGenerator generator = new ReportGenerator("Test Data", "PDF");
        assertEquals("Test Data", generator.getRawData());
    }

    @Test
    public void testSetRawData() {
        ReportGenerator generator = new ReportGenerator("Initial Data", "PDF");
        generator.setRawData("New Data");
        assertEquals("New Data", generator.getRawData());
        
        // Verify that changing the data affects the output
        String report = generator.generateReport();
        assertTrue(report.contains("NEW_DATA"));
    }
}
