# IBM FileNet Content Engine – Java API Tasks

## Project Overview

This repository contains Java-based implementations of IBM FileNet Content Engine (CE) API operations.

The project demonstrates how to connect to FileNet Content Engine and perform document management operations using Java.

## Technologies Used

- Java 8
- IBM FileNet Content Engine Java API
- IBM FileNet P8
- Jace.jar
- Eclipse / Spring Tool Suite
- Windows Command Prompt

## Project Structure

```text
EventSubsJavaAPI/
│
├── src/
│   └── com/
│       └── hospital/
│           └── filenet/
│               ├── config/
│               │   ├── FileNetConfig.java
│               │   └── FileNetConnection.java
│               │
│               └── tasks/
│                   ├── Task1CreatePrescription.java
│                   ├── Task2RetrievePrescription.java
│                   ├── Task3UpdatePrescription.java
│                   └── Task4FilePrescription.java
│
├── lib/
│   └── Jace.jar
│
├── input/
│
├── bin/
│
└── README.md
```

*Note: The filenames above illustrate the project organization. Adjust them to match the actual source files.*

## Implemented Tasks

### Task 1 – Document Creation and Upload
- Connect to FileNet Content Engine.
- Retrieve the Object Store.
- Create a Prescription document.
- Upload document content.

### Task 2 – Document Retrieval and Download
- Retrieve an existing document using its GUID.
- Access document properties.
- Download document content.

### Task 3 – Document Checkout, Update and Check-in
- Retrieve the existing Prescription document.
- Check its reservation status.
- Check out the document.
- Update business metadata.
- Replace document content.
- Check in the document as a major version.

### Task 4 – Document Filing
- Retrieve the existing document.
- Identify the required folder hierarchy.
- Create missing folders or reuse existing folders.
- File the document into the appropriate folder.
- Avoid duplicate filing.

## Execution Prerequisites

- Java Development Kit (JDK 8)
- IBM FileNet Content Engine environment
- Compatible FileNet Java API libraries
- Valid FileNet user credentials
- Access to the configured Object Store

## Compilation and Execution

Compile Java source files using the FileNet API libraries.

Example:

```cmd
javac -cp "lib\*;bin" -d bin src\com\hospital\filenet\tasks\Task3UpdatePrescription.java
```

Execute the program:

```cmd
java -cp "bin;lib\*" com.hospital.filenet.tasks.Task3UpdatePrescription "{DOCUMENT_GUID}"
```

Replace the document GUID with the appropriate document identifier.

## Configuration

Update the connection and document configuration in the configuration classes before execution.

Do not commit passwords, authentication details, private server addresses, or other confidential information.

## Learning Outcome

This project provides practical experience with:

- FileNet Content Engine connectivity
- Document creation and retrieval
- Content upload and download
- Document versioning
- Checkout and check-in lifecycle
- Metadata updates
- Folder creation and document filing

## Author

IBM FileNet Content Engine Java API Learning Project
