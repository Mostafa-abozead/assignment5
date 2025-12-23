package com.srt;

import org.junit.Test;
import static org.junit.Assert.*;

/**
 * Tests for the refactored ReportFormatter classes.
 */
public class ReportFormatterTest {

    @Test
    public void testPdfFormatterHeader() {
        ReportFormatter formatter = new PdfReportFormatter();
        assertEquals(ReportConstants.PDF_HEADER, formatter.getHeader());
    }

    @Test
    public void testPdfFormatterFormat() {
        ReportFormatter formatter = new PdfReportFormatter();
        String result = formatter.formatReport("test_data");
        assertEquals("PDF formatted data: TEST_DATA", result);
    }

    @Test
    public void testCsvFormatterHeader() {
        ReportFormatter formatter = new CsvReportFormatter();
        assertEquals(ReportConstants.CSV_HEADER, formatter.getHeader());
    }

    @Test
    public void testCsvFormatterFormat() {
        ReportFormatter formatter = new CsvReportFormatter();
        String result = formatter.formatReport("data1,data2");
        assertTrue(result.startsWith("CSV Data:"));
        assertTrue(result.contains("\"data1\","));
        assertTrue(result.contains("\"data2\","));
    }

    @Test
    public void testFormatterFactoryPdf() {
        ReportFormatter formatter = ReportFormatterFactory.getFormatter("PDF");
        assertNotNull(formatter);
        assertTrue(formatter instanceof PdfReportFormatter);
    }

    @Test
    public void testFormatterFactoryCsv() {
        ReportFormatter formatter = ReportFormatterFactory.getFormatter("CSV");
        assertNotNull(formatter);
        assertTrue(formatter instanceof CsvReportFormatter);
    }

    @Test
    public void testFormatterFactoryCaseInsensitive() {
        ReportFormatter formatter1 = ReportFormatterFactory.getFormatter("pdf");
        assertNotNull(formatter1);
        
        ReportFormatter formatter2 = ReportFormatterFactory.getFormatter("csv");
        assertNotNull(formatter2);
    }

    @Test
    public void testFormatterFactoryUnsupported() {
        ReportFormatter formatter = ReportFormatterFactory.getFormatter("XML");
        assertNull(formatter);
    }
}
