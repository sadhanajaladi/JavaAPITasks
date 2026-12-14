# IBM FileNet Content Engine – Java API Tasks

## Project Overview

This repository contains Java-based implementations of IBM FileNet Content Engine (CE) API operations.

The project demonstrates how to connect to IBM FileNet Content Engine and perform document management operations using Java 8 and the FileNet Java API.

The project is organized into separate packages for connection management and individual tasks to improve code readability, reusability, and maintenance.

## Technologies Used

- Java 8
- IBM FileNet Content Engine Java API
- IBM FileNet P8
- Jace.jar
- Eclipse / Spring Tool Suite
- Visual Studio Code
- Windows Command Prompt
- Git and GitHub

## Project Structure

```text
EventSubsJavaAPI/
│
├── src/
│   └── main/
│       └── java/
│           └── com/
│               └── hospital/
│                   └── filenet/
│                       │
│                       ├── connection/
│                       │   └── FileNetConnection.java
│                       │
│                       ├── task1/
│                       │   └── Task1CreateUpload.java
│                       │
│                       ├── task2/
│                       │   └── Task2Download.java
│                       │
│                       ├── task3/
│                       │   └── Task3UpdatePrescription.java
│                       │
│                       └── task4/
│                           └── Task4CreateFolderAndFile.java
│
├── lib/
│   └── Jace.jar
│
├── input/
│   └── Prescription-Test.txt
│
├── output/
│   └── downloads/
│
├── bin/
│
└── README.md
```

*Note: The project structure represents the current package organization. Additional configuration or supporting files may be included as the project develops.*

## Implemented Tasks

### Task 1 – Document Creation and Upload

- Establish a connection to FileNet Content Engine.
- Retrieve the configured Object Store.
- Create a Prescription document.
- Upload document content from a local input file.
- Set the required document properties and metadata.
- Save the document in the Object Store.

### Task 2 – Document Retrieval and Download

- Retrieve an existing Prescription document using its GUID.
- Access document properties and metadata.
- Retrieve the document content.
- Download the content to a local directory.
- Save the downloaded file under the output folder.

### Task 3 – Document Checkout, Update and Check-in

- Retrieve an existing Prescription document.
- Check its current version and reservation status.
- Check out the document.
- Update document properties and business metadata.
- Replace the existing document content.
- Check in the updated document as a major version.
- Verify the updated document and its new version in ACCE.

### Task 4 – Folder Creation and Document Filing

- Connect to the configured Object Store.
- Retrieve the existing Prescription document.
- Identify the required folder hierarchy.
- Create missing folders when necessary.
- Reuse existing folders to avoid duplicates.
- File the Prescription document into the appropriate folder.
- Verify the document's filing location.

 ### Task 5 – Event Action and Subscription (Prescription Check-in Audit)

- Develop a custom Java event handler using the FileNet Content Engine Java API.
- Create an Event Action in ACCE and associate it with the Java event handler.
- Configure a Code Module and upload the event handler JAR file.
- Create an Event Subscription for the Prescription document class.
- Configure the subscription to trigger on document check-in events.
- Enable synchronous event processing.
- Retrieve the Prescription document details when the check-in event occurs.
- Generate an audit document containing relevant Prescription information.
- Automatically store the audit document in the configured Event Audit folder.
- Verify the event execution and generated audit document in ACCE.

**Event Configuration Details:**

| Component | Configuration |
|---|---|
| Event Action | Prescription_Checkin_Action |
| Event Handler | PrescriptionCheckinEventHandler |
| ProgId | com.hospital.event.PrescriptionCheckinEventHandler |
| Code Module | Prescription_Checkin_CodeModule |
| Subscription | Prescription_Checkin_Subscription |
| Event | Check-in |
| Document Class | Prescription |
| Audit Folder | /Patient Records/Event Audit/ |

**Learning Outcome:**

- Understanding FileNet event-driven architecture.
- Implementing custom Java event handlers.
- Configuring Event Actions and Subscriptions.
- Working with Code Modules.
- Automating audit document generation.
- Understanding synchronous event execution.
- Tracking document check-in activities.

## Connection Management

The `connection` package contains the reusable FileNet connection implementation.

The connection class is responsible for:

- Establishing a connection with FileNet Content Engine.
- Configuring the required authentication details.
- Retrieving the configured Object Store.
- Providing a reusable connection for all four tasks.

This approach avoids repeating connection logic in every task class.

## Execution Prerequisites

Before executing the programs, ensure the following are available:

- Java Development Kit (JDK 8).
- IBM FileNet Content Engine environment.
- Compatible FileNet Java API libraries.
- Jace.jar.
- Valid FileNet user credentials.
- Access to the configured Object Store.
- Required document classes and properties configured in ACCE.

## Compilation and Execution

Compile and execute the Java programs using the FileNet API libraries.

### Step 1 – Compile the Java source files

From the project root directory, compile the source files:

```cmd
javac -cp "lib\*;bin" -d bin src\main\java\com\hospital\filenet\connection\*.java src\main\java\com\hospital\filenet\task1\*.java src\main\java\com\hospital\filenet\task2\*.java src\main\java\com\hospital\filenet\task3\*.java src\main\java\com\hospital\filenet\task4\*.java
```

### Step 2 – Execute individual tasks

Execute the required task using its fully qualified class name.

**Task 1 – Create and Upload Prescription**

```cmd
java -cp "bin;lib\*" com.hospital.filenet.task1.Task1CreateUpload
```

**Task 2 – Download Prescription**

```cmd
java -cp "bin;lib\*" com.hospital.filenet.task2.Task2Download "{DOCUMENT_GUID}"
```

**Task 3 – Update Prescription**

```cmd
java -cp "bin;lib\*" com.hospital.filenet.task3.Task3UpdatePrescription "{DOCUMENT_GUID}"
```

**Task 4 – Create Folder and File Prescription**

```cmd
java -cp "bin;lib\*" com.hospital.filenet.task4.Task4CreateFolderAndFile
```

*Note: Replace the document GUID with the appropriate document identifier wherever required. Ensure that the input and configuration paths are correctly set before execution.*

## Configuration and Security

- Connection-related configuration is maintained separately from individual task implementations.
- Update the required FileNet connection settings before execution.
- Provide valid authentication credentials through the configured mechanism.
- Do not commit passwords, authentication details, private server addresses, or other confidential information to GitHub.
- Keep local configuration files and sensitive information out of version control.

## Learning Outcomes

This project provides practical experience with:

- FileNet Content Engine connectivity.
- Object Store access.
- Document creation and retrieval.
- Content upload and download.
- Document properties and metadata management.
- Document versioning.
- Checkout and check-in lifecycle.
- Folder hierarchy creation.
- Document filing and folder management.
- Reusable Java connection management.
- FileNet CE Java API implementation.

## Author

**IBM FileNet Content Engine Java API Learning Project**

