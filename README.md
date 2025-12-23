# Assignment 5: Simple Reporting Tool (SRT) - Refactoring Project

This project demonstrates comprehensive refactoring of a Java codebase to improve design quality, maintainability, and adherence to SOLID principles.

## Project Overview

The Simple Reporting Tool (SRT) is a Java application that generates reports in different formats (PDF, CSV). The initial code suffered from multiple design smells, and this project applies eight required refactoring techniques to improve the codebase.

## Refactoring Techniques Applied

1. **Extract Method** - Broke down long methods into smaller, focused methods
2. **Replace Conditional with Polymorphism** - Implemented strategy pattern for report formatting
3. **Move Method/Class** - Separated formatting logic into dedicated classes
4. **Extract Interface** - Created ReportFormatter interface for polymorphism
5. **Remove Unused Code** - Eliminated dead code (printStatus method)
6. **Encapsulate Field** - Added getters/setters for reportType
7. **Replace Magic Number with Symbolic Constant** - Created ReportConstants class
8. **Self Encapsulate Field** - Added getters/setters for rawData

## Project Structure

```
assignment5/
├── src/
│   ├── main/java/com/srt/
│   │   ├── ReportGenerator.java         # Refactored main class
│   │   ├── ReportFormatter.java         # Interface for formatters
│   │   ├── PdfReportFormatter.java      # PDF formatter implementation
│   │   ├── CsvReportFormatter.java      # CSV formatter implementation
│   │   ├── ReportFormatterFactory.java  # Factory for creating formatters
│   │   ├── ReportConstants.java         # Constants for magic strings
│   │   └── DataProcessor.java           # Data processing utility
│   └── test/java/com/srt/
│       ├── ReportGeneratorTest.java            # Main functionality tests
│       ├── ReportFormatterTest.java            # Formatter tests
│       └── ReportGeneratorEncapsulationTest.java # Encapsulation tests
├── diagrams/
│   ├── initial_class_diagram.puml       # UML before refactoring
│   ├── refactored_class_diagram.puml    # UML after refactoring
│   └── README.md                        # Diagram documentation
├── REFACTORING_REPORT.md                # Detailed refactoring report
├── pom.xml                              # Maven build configuration
└── README.md                            # This file
```

## Building and Testing

### Prerequisites
- Java 11 or higher
- Maven 3.6 or higher

### Build the Project
```bash
mvn clean compile
```

### Run Tests
```bash
mvn test
```

All 17 tests should pass, demonstrating that the refactored code maintains the same functionality as the original while providing better design quality.

### Test Coverage
- Basic report generation (PDF and CSV)
- Error handling (null data, empty data, unsupported types)
- Formatter functionality
- Factory pattern
- Field encapsulation

## Key Design Improvements

### Before Refactoring
- Long method with 40+ lines doing multiple things
- Tightly coupled conditional logic for different report types
- Magic strings scattered throughout code
- Unused dead code
- Direct field access
- Difficult to extend with new report formats

### After Refactoring
- Small, focused methods with single responsibilities
- Strategy pattern allows easy addition of new report formats
- Constants centralized in one location
- Clean, encapsulated fields with controlled access
- Easy to test and maintain
- Adheres to SOLID principles (SRP, OCP, DIP)

## Adding New Report Formats

Thanks to the refactoring, adding a new report format is now simple:

1. Create a new class implementing `ReportFormatter` interface
2. Add the format constant to `ReportConstants`
3. Update `ReportFormatterFactory` to return your new formatter

No changes needed to `ReportGenerator` or any other existing code!

## Documentation

- **[REFACTORING_REPORT.md](REFACTORING_REPORT.md)** - Detailed explanation of each refactoring technique and its benefits (500-750 words)
- **[diagrams/](diagrams/)** - UML class diagrams showing before and after structure

## Design Principles

The refactored code demonstrates:

- **Single Responsibility Principle (SRP)** - Each class has one reason to change
- **Open/Closed Principle (OCP)** - Open for extension, closed for modification
- **Dependency Inversion Principle (DIP)** - Depends on abstractions (ReportFormatter interface)
- **Don't Repeat Yourself (DRY)** - Constants used instead of repeated strings
- **Separation of Concerns** - Clear boundaries between generation, formatting, and processing

## License

This is an educational project for demonstrating refactoring techniques.