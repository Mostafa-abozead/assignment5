package com.srt;

import org.junit.Test;
import static org.junit.Assert.*;

public class ReportGeneratorTest {

    @Test
    public void testPDFReport() {
        ReportGenerator generator = new ReportGenerator("Test Data", "PDF");
        String report = generator.generateReport();
        assertTrue(report.contains("--- PDF Report Header ---"));
        assertTrue(report.contains("TEST_DATA"));
        assertTrue(report.contains("--- End of Report ---"));
    }

    @Test
    public void testCSVReport() {
        ReportGenerator generator = new ReportGenerator("Data One, Data Two", "CSV");
        String report = generator.generateReport();
        assertTrue(report.contains("--- CSV Report Header ---"));
        assertTrue(report.contains("CSV Data:"));
        assertTrue(report.contains("--- End of Report ---"));
    }

    @Test
    public void testUnsupportedReportType() {
        ReportGenerator generator = new ReportGenerator("Test Data", "XML");
        String report = generator.generateReport();
        assertTrue(report.contains("Error: Unsupported report type"));
    }

    @Test
    public void testNoData() {
        ReportGenerator generator = new ReportGenerator("", "PDF");
        String report = generator.generateReport();
        assertEquals("Error: No data provided.", report);
    }

    @Test
    public void testNullData() {
        ReportGenerator generator = new ReportGenerator(null, "PDF");
        String report = generator.generateReport();
        assertEquals("Error: No data provided.", report);
    }
}
