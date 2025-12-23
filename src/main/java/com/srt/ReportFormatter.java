package com.srt;

/**
 * Interface for report formatting strategies.
 * This interface supports the "Extract Interface" refactoring and enables
 * the "Replace Conditional with Polymorphism" refactoring.
 */
public interface ReportFormatter {
    /**
     * Formats the processed data into a specific report format.
     * 
     * @param processedData the data that has been processed and ready for formatting
     * @return formatted report body
     */
    String formatReport(String processedData);
    
    /**
     * Returns the header for this report format.
     * 
     * @return report header
     */
    String getHeader();
}
