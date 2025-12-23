package com.srt;

/**
 * Constants for report types and messages used throughout the application.
 * This addresses the "Replace Magic Number with Symbolic Constant" refactoring.
 */
public final class ReportConstants {
    // Report Types
    public static final String REPORT_TYPE_PDF = "PDF";
    public static final String REPORT_TYPE_CSV = "CSV";
    
    // Default Footer
    public static final String DEFAULT_FOOTER = "--- End of Report ---";
    
    // Error Messages
    public static final String ERROR_NO_DATA = "Error: No data provided.";
    public static final String ERROR_UNSUPPORTED_TYPE = "Error: Unsupported report type: ";
    
    // Report Headers
    public static final String PDF_HEADER = "--- PDF Report Header ---";
    public static final String CSV_HEADER = "--- CSV Report Header ---";
    
    private ReportConstants() {
        // Prevent instantiation
    }
}
