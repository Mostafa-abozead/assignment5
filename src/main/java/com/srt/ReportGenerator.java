package com.srt;

/**
 * Refactored ReportGenerator class.
 * This class demonstrates all eight required refactoring techniques:
 * 1. Extract Method - generateReport() is now smaller with extracted methods
 * 2. Replace Conditional with Polymorphism - Uses ReportFormatter strategy pattern
 * 3. Move Method/Class - Formatting logic moved to separate formatter classes
 * 4. Extract Interface - ReportFormatter interface created
 * 5. Remove Unused Code - printStatus() method removed
 * 6. Encapsulate Field - reportType has getter/setter
 * 7. Replace Magic Number with Symbolic Constant - Uses ReportConstants
 * 8. Self Encapsulate Field - rawData has getter/setter for future extensibility
 */
public class ReportGenerator {
    private String reportType; // e.g., "PDF", "CSV"
    private String rawData;

    public ReportGenerator(String rawData, String reportType) {
        this.rawData = rawData;
        this.reportType = reportType;
    }

    /**
     * Generates a report based on the configured report type.
     * This method has been refactored to be much smaller and more maintainable.
     * 
     * @return the formatted report string
     */
    public String generateReport() {
        // Validate input data
        if (!isValidData()) {
            return ReportConstants.ERROR_NO_DATA;
        }

        // Process the data
        String processedData = processRawData();

        // Get the appropriate formatter
        ReportFormatter formatter = getReportFormatter();
        if (formatter == null) {
            return ReportConstants.ERROR_UNSUPPORTED_TYPE + getReportType();
        }

        // Build and return the report
        return buildReport(formatter, processedData);
    }

    /**
     * Validates that raw data is not null or empty.
     * Extracted method to improve readability (Refactoring #1: Extract Method).
     * 
     * @return true if data is valid, false otherwise
     */
    private boolean isValidData() {
        return getRawData() != null && !getRawData().isEmpty();
    }

    /**
     * Processes the raw data using DataProcessor.
     * Extracted method to improve readability (Refactoring #1: Extract Method).
     * 
     * @return processed data string
     */
    private String processRawData() {
        return DataProcessor.processData(getRawData());
    }

    /**
     * Gets the appropriate formatter for the report type.
     * Extracted method to improve readability (Refactoring #1: Extract Method).
     * Uses factory pattern to support polymorphism (Refactoring #2).
     * 
     * @return ReportFormatter instance or null if unsupported
     */
    private ReportFormatter getReportFormatter() {
        return ReportFormatterFactory.getFormatter(getReportType());
    }

    /**
     * Builds the complete report with header, body, and footer.
     * Extracted method to improve readability (Refactoring #1: Extract Method).
     * 
     * @param formatter the report formatter to use
     * @param processedData the processed data
     * @return complete formatted report
     */
    private String buildReport(ReportFormatter formatter, String processedData) {
        String header = formatter.getHeader();
        String body = formatter.formatReport(processedData);
        String footer = ReportConstants.DEFAULT_FOOTER;
        
        return header + "\n" + body + "\n" + footer;
    }

    // Refactoring #6: Encapsulate Field - Getter for reportType
    public String getReportType() {
        return reportType;
    }

    // Refactoring #6: Encapsulate Field - Setter for reportType
    public void setReportType(String reportType) {
        this.reportType = reportType;
    }

    // Refactoring #8: Self Encapsulate Field - Getter for rawData
    public String getRawData() {
        return rawData;
    }

    // Refactoring #8: Self Encapsulate Field - Setter for rawData
    public void setRawData(String rawData) {
        this.rawData = rawData;
    }

    // Refactoring #5: Remove Unused Code - printStatus() method has been removed
}
