package com.srt;

/**
 * CSV-specific report formatter.
 * This class addresses the "Move Method/Class" and "Replace Conditional with Polymorphism" refactorings.
 */
public class CsvReportFormatter implements ReportFormatter {
    
    @Override
    public String getHeader() {
        return ReportConstants.CSV_HEADER;
    }
    
    @Override
    public String formatReport(String processedData) {
        return formatCsvBody(processedData);
    }
    
    /**
     * Formats data specifically for CSV output.
     * This is an extracted method that was previously inline in ReportGenerator.
     * The method handles CSV-specific formatting including quote wrapping.
     * 
     * @param processedData the processed data
     * @return formatted CSV body
     */
    private String formatCsvBody(String processedData) {
        String[] dataLines = processedData.split(",");
        StringBuilder csvContent = new StringBuilder();
        for (String line : dataLines) {
            csvContent.append("\"").append(line.trim()).append("\",");
        }
        return "CSV Data:\n" + csvContent.toString();
    }
}
