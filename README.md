# File Comparison Tool

This is a Maven-based Java application designed to compare the content of two different files, supporting a wide range of formats. It extracts content intelligently from each file and provides a detailed comparison report in a Word document.

## Features

- **Cross-Format Comparison**: Compare files with different extensions (e.g., Excel vs. PDF, CSV vs. TXT).
- **Multiple File Types Supported**:
  - Excel (.xlsx, .xls)
  - PDF (.pdf)
  - PowerPoint (.pptx)
  - CSV (.csv)
  - Text (.txt)
- **Intelligent Content Extraction**:
  - **Excel/CSV**: Extracts data from tables/sheets.
  - **PDF**: Extracts text and images.
  - **PowerPoint**: Extracts text, tables, and images from slides.
  - **Text**: Extracts plain text.
- **Structured Output Report**: Generates a `.docx` report detailing the comparison, including a summary and specific differences found in text, tables, and images.

## Prerequisites

- **Java 11** or higher.
- **Apache Maven** to build the project.

## How to Build

1. **Clone the repository.**
2. **Navigate to the project root directory.**
3. **Run the Maven build command:**

   ```bash
   mvn clean package
   ```

   This will compile the code and create a single, executable JAR file with all dependencies in the `target/` directory. The file will be named `file-comparison-tool-1.0.0-jar-with-dependencies.jar`.

## How to Run

Execute the JAR from the command line, providing the paths to the two files you want to compare and the desired path for the output report.

**Syntax:**
```bash
java -jar target/file-comparison-tool-1.0.0-jar-with-dependencies.jar <path/to/file1> <path/to/file2> <path/to/output.docx>
```

**Example using the included sample files:**

This command compares `sample1.txt` and `sample2.txt` and saves the report to `comparison_report.docx`.

```bash
java -jar target/file-comparison-tool-1.0.0-jar-with-dependencies.jar src/main/resources/sample1.txt src/main/resources/sample2.txt comparison_report.docx
```

After running, a `comparison_report.docx` file will be created in your project's root directory.

## Sample Files

The `src/main/resources` directory contains simple `.txt` and `.csv` files to demonstrate the tool's functionality. Due to environment constraints, sample `.pdf`, `.xlsx`, and `.pptx` files are not included. You can test these formats by providing your own files.

## Limitations & Future Improvements

- **Basic Comparison Logic**: The current comparison is basic (e.g., checking for exact equality in text and tables). Future versions could implement more sophisticated "diff" algorithms.
- **No Deep Image Comparison**: Image comparison is based on exact byte-for-byte matching. It does not perform visual or perceptual hashing.
- **Simple Table Matching**: The tool assumes a simple one-to-one mapping of tables (e.g., the first table in file 1 is compared to the first table in file 2).

This project is designed to be modular and scalable, allowing for these and other features to be added in the future.
