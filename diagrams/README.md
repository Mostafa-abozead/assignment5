# Class Diagrams

This directory contains UML class diagrams for the Simple Reporting Tool project in PlantUML format.

## Files

- `initial_class_diagram.puml` - Shows the class structure before refactoring
- `refactored_class_diagram.puml` - Shows the class structure after applying all 8 refactoring techniques

## Viewing the Diagrams

### Online
You can view these diagrams online using the PlantUML web server:
1. Copy the content of a `.puml` file
2. Go to http://www.plantuml.com/plantuml/uml/
3. Paste the content and view the generated diagram

### Local Generation
To generate PNG/SVG images from these PlantUML files:

#### Using PlantUML JAR
```bash
# Install PlantUML (requires Java)
# Download from https://plantuml.com/download

# Generate diagram
java -jar plantuml.jar initial_class_diagram.puml
java -jar plantuml.jar refactored_class_diagram.puml
```

#### Using VS Code
Install the "PlantUML" extension and use Alt+D to preview diagrams.

#### Using IntelliJ IDEA
Install the "PlantUML Integration" plugin and right-click the file to generate diagrams.

## Diagram Descriptions

### Initial Class Diagram
Shows the original design with:
- ReportGenerator (with design smells)
- DataProcessor

### Refactored Class Diagram
Shows the improved design with:
- ReportGenerator (refactored, following SRP)
- ReportFormatter interface
- PdfReportFormatter class
- CsvReportFormatter class
- ReportFormatterFactory class
- ReportConstants class
- DataProcessor (unchanged)

The refactored diagram illustrates the application of all 8 refactoring techniques and demonstrates improved adherence to SOLID principles.
