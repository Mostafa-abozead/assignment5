package com.srt;

/**
 * Example usage demonstrating the refactored Simple Reporting Tool.
 * This class shows how to use the system and how easy it is to extend.
 */
public class UsageExample {

    public static void main(String[] args) {
        demonstrateBasicUsage();
        demonstrateDynamicReportTypeChange();
        demonstrateExtensibility();
    }

    /**
     * Basic usage example - Generate PDF and CSV reports
     */
    private static void demonstrateBasicUsage() {
        System.out.println("=== Basic Usage ===\n");

        // Generate PDF report
        ReportGenerator pdfGenerator = new ReportGenerator("Sample Data", "PDF");
        String pdfReport = pdfGenerator.generateReport();
        System.out.println("PDF Report:");
        System.out.println(pdfReport);
        System.out.println();

        // Generate CSV report
        ReportGenerator csvGenerator = new ReportGenerator("Data1, Data2, Data3", "CSV");
        String csvReport = csvGenerator.generateReport();
        System.out.println("CSV Report:");
        System.out.println(csvReport);
        System.out.println();
    }

    /**
     * Demonstrates using setters to dynamically change report type
     * This showcases Refactoring #6 (Encapsulate Field) and #8 (Self Encapsulate Field)
     */
    private static void demonstrateDynamicReportTypeChange() {
        System.out.println("=== Dynamic Report Type Change ===\n");

        ReportGenerator generator = new ReportGenerator("Initial Data", "PDF");

        // Generate PDF
        System.out.println("First as PDF:");
        System.out.println(generator.generateReport());
        System.out.println();

        // Change to CSV using setter
        generator.setReportType("CSV");
        System.out.println("Same data as CSV:");
        System.out.println(generator.generateReport());
        System.out.println();

        // Change data and type
        generator.setRawData("New Data");
        generator.setReportType("PDF");
        System.out.println("New data as PDF:");
        System.out.println(generator.generateReport());
        System.out.println();
    }

    /**
     * Demonstrates how easy it is to extend the system with new report types
     * This showcases the Open/Closed Principle (OCP) benefits from the refactoring
     */
    private static void demonstrateExtensibility() {
        System.out.println("=== Extensibility ===\n");
        System.out.println("To add a new report format (e.g., XML, JSON):");
        System.out.println("1. Create a new class implementing ReportFormatter interface");
        System.out.println("2. Add the format constant to ReportConstants");
        System.out.println("3. Update ReportFormatterFactory to return your formatter");
        System.out.println("4. No changes needed to ReportGenerator or any other classes!");
        System.out.println();
        System.out.println("This demonstrates adherence to the Open/Closed Principle:");
        System.out.println("- Open for extension (new formats)");
        System.out.println("- Closed for modification (existing code unchanged)");
    }

    /**
     * Example of how to add a new report format (commented out as it's just an example)
     */
    /*
    // Step 1: Create new formatter
    public static class JsonReportFormatter implements ReportFormatter {
        @Override
        public String getHeader() {
            return "--- JSON Report Header ---";
        }

        @Override
        public String formatReport(String processedData) {
            return "{ \"data\": \"" + processedData + "\" }";
        }
    }

    // Step 2: Add to ReportConstants
    // public static final String REPORT_TYPE_JSON = "JSON";

    // Step 3: Update factory
    // In ReportFormatterFactory.getFormatter(), add:
    // else if (ReportConstants.REPORT_TYPE_JSON.equalsIgnoreCase(reportType)) {
    //     return new JsonReportFormatter();
    // }

    // That's it! Now you can use:
    // ReportGenerator jsonGenerator = new ReportGenerator("data", "JSON");
    // String report = jsonGenerator.generateReport();
    */
}
