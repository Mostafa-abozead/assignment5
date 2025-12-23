package com.srt;

/**
 * Factory class for creating appropriate ReportFormatter instances.
 * This supports the polymorphism refactoring by centralizing formatter creation.
 */
public class ReportFormatterFactory {
    
    /**
     * Creates and returns the appropriate formatter for the given report type.
     * 
     * @param reportType the type of report (e.g., "PDF", "CSV")
     * @return the appropriate ReportFormatter instance, or null if unsupported
     */
    public static ReportFormatter getFormatter(String reportType) {
        if (ReportConstants.REPORT_TYPE_PDF.equalsIgnoreCase(reportType)) {
            return new PdfReportFormatter();
        } else if (ReportConstants.REPORT_TYPE_CSV.equalsIgnoreCase(reportType)) {
            return new CsvReportFormatter();
        }
        return null;
    }
}
