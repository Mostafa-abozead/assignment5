package com.srt;

/**
 * PDF-specific report formatter.
 * This class addresses the "Move Method/Class" and "Replace Conditional with Polymorphism" refactorings.
 */
public class PdfReportFormatter implements ReportFormatter {
    
    @Override
    public String getHeader() {
        return ReportConstants.PDF_HEADER;
    }
    
    @Override
    public String formatReport(String processedData) {
        return formatPdfBody(processedData);
    }
    
    /**
     * Formats data specifically for PDF output.
     * This is an extracted method that was previously inline in ReportGenerator.
     * 
     * @param processedData the processed data
     * @return formatted PDF body
     */
    private String formatPdfBody(String processedData) {
        return "PDF formatted data: " + processedData.toUpperCase();
    }
}
