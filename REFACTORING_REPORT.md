# Refactoring Report: Simple Reporting Tool (SRT)

## Overview
This report documents the application of eight required refactoring techniques to the Simple Reporting Tool codebase. The refactoring addressed multiple design smells including Long Method, Switch Statement complexity, Large Class, Feature Envy, Dead Code, exposed fields, and magic strings.

## Refactoring Techniques Applied

### 1. Extract Method (ReportGenerator.generateReport())
**Problem Addressed:** Long Method - The original `generateReport()` method was over 40 lines and performed multiple responsibilities including validation, processing, formatting logic, and report assembly.

**Solution:** The method was decomposed into five smaller, focused methods:
- `isValidData()`: Validates input data
- `processRawData()`: Delegates to DataProcessor
- `getReportFormatter()`: Obtains appropriate formatter via factory
- `buildReport()`: Assembles header, body, and footer

**Benefit:** Each method now has a single, clear responsibility following the Single Responsibility Principle (SRP). The code is more readable, testable, and maintainable.

### 2. Replace Conditional with Polymorphism (ReportGenerator.generateReport())
**Problem Addressed:** Switch Statement/Conditional Complexity - The large if/else structure for PDF and CSV formatting violated the Open/Closed Principle (OCP) as adding new report types required modifying the ReportGenerator class.

**Solution:** Created a `ReportFormatter` interface with concrete implementations (`PdfReportFormatter` and `CsvReportFormatter`). A factory pattern (`ReportFormatterFactory`) instantiates the appropriate formatter based on report type.

**Benefit:** New report formats can now be added by creating new formatter classes without modifying existing code, fully adhering to OCP. The polymorphic approach eliminates conditional logic and makes the system extensible.

### 3. Move Method/Class (Formatting Logic)
**Problem Addressed:** Large Class and Feature Envy - Report formatting logic was too complex for the generator and belonged in dedicated formatter classes.

**Solution:** Moved PDF-specific formatting to `PdfReportFormatter` and CSV-specific formatting to `CsvReportFormatter`. Each formatter encapsulates its own format-specific logic including header generation and body formatting.

**Benefit:** Separation of concerns improves maintainability. Each class now has a focused responsibility, reducing coupling and improving cohesion.

### 4. Extract Interface (ReportFormatter)
**Problem Addressed:** Need for dependency inversion and improved testability.

**Solution:** Created the `ReportFormatter` interface with methods `formatReport()` and `getHeader()`. All formatter classes implement this interface.

**Benefit:** Enables dependency injection and makes the system more testable. Client code depends on abstractions rather than concrete implementations, following the Dependency Inversion Principle.

### 5. Remove Unused Code (printStatus() method)
**Problem Addressed:** Dead Code - The `printStatus()` method was unused and left over from previous development.

**Solution:** Completely removed the `printStatus()` method from the ReportGenerator class.

**Benefit:** Reduces code clutter and maintenance burden. Eliminates confusion about whether the method should be called and reduces the codebase size.

### 6. Encapsulate Field (reportType)
**Problem Addressed:** Public/Exposed Field - The `reportType` field was accessible but lacked controlled access and type safety.

**Solution:** Made `reportType` private and added `getReportType()` and `setReportType()` methods for controlled access.

**Benefit:** Enforces encapsulation and allows for future validation or additional logic when getting/setting the report type. Provides a stable public API.

### 7. Replace Magic Number with Symbolic Constant
**Problem Addressed:** Magic Strings - Hardcoded strings like "PDF", "CSV", "--- End of Report ---" scattered throughout code reduced readability and maintainability.

**Solution:** Created `ReportConstants` class containing all constant values: `REPORT_TYPE_PDF`, `REPORT_TYPE_CSV`, `DEFAULT_FOOTER`, `PDF_HEADER`, `CSV_HEADER`, and error messages.

**Benefit:** Constants can be changed in one location. Code is more readable with meaningful names. Reduces typo-related bugs.

### 8. Self Encapsulate Field (rawData)
**Problem Addressed:** Direct field access prevents future subclassing or validation without breaking clients.

**Solution:** Added `getRawData()` and `setRawData()` methods. Updated internal code to use getters/setters instead of direct field access.

**Benefit:** Allows for future data validation, transformation, or lazy initialization without changing the public API. Supports extensibility through inheritance.

## Impact on Design Principles

**Single Responsibility Principle (SRP):** Each class now has one reason to change. ReportGenerator orchestrates report generation, formatters handle format-specific logic, and DataProcessor handles data transformation.

**Open/Closed Principle (OCP):** The system is now open for extension (new report types via new formatters) but closed for modification (no need to change ReportGenerator for new formats).

**Maintainability:** Code is more modular, testable, and readable. Each component can be understood, tested, and modified independently. The refactored codebase has 17 passing tests covering all functionality.

## Conclusion
The refactored Simple Reporting Tool demonstrates significant improvements in design quality. The codebase is now more maintainable, extensible, and adheres to SOLID principles. Future enhancements such as adding new report formats or modifying existing ones can be accomplished with minimal changes to existing code.
