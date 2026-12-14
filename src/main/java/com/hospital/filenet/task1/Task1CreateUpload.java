
package com.hospital.filenet.task1;

// Java imports
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;

// FileNet constants
import com.filenet.api.constants.AutoClassify;
import com.filenet.api.constants.CheckinType;
import com.filenet.api.constants.RefreshMode;

// FileNet core imports
import com.filenet.api.core.Document;
import com.filenet.api.core.Factory;
import com.filenet.api.core.ObjectStore;

// FileNet content imports
import com.filenet.api.core.ContentTransfer;
import com.filenet.api.collection.ContentElementList;

// Common connection import
import com.hospital.filenet.connection.FileNetConnection;

public class Task1CreateUpload {

    public static void main(String[] args) throws Exception {

        try {
        	
            // 1. ESTABLISH FILENET CONNECTION
            FileNetConnection.connect();

            // Get Object Store
            ObjectStore objectStore =FileNetConnection.getObjectStore();

            // 2. GET INPUT FILE
            File file = new File(Task1Config.PRESCRIPTION_INPUT);

            // Check whether file exists
            if (!file.exists()) {
                throw new Exception("Prescription input file not found: "+ file.getAbsolutePath());
            }

            // 3. CREATE PRESCRIPTION DOCUMENT
            Document document =Factory.Document.createInstance(objectStore,Task1Config.PRESCRIPTION_CLASS);
            System.out.println("Prescription document created.");
            
            // 4. SET DOCUMENT PROPERTIES
            document.getProperties().putValue("DocumentTitle",Task1Config.DOCUMENT_TITLE);
            document.getProperties().putValue("PatientID1",Task1Config.PATIENT_ID);
            System.out.println("Document properties assigned.");

            // 5. UPLOAD DOCUMENT CONTENT
            ContentTransfer contentTransfer =Factory.ContentTransfer.createInstance();

            try (InputStream inputStream = new FileInputStream(file)) {

                // Set uploaded file name
                contentTransfer.set_RetrievalName(file.getName());

                // Set MIME type
                contentTransfer.set_ContentType("text/plain");

                // Set file content
                contentTransfer.setCaptureSource(inputStream);

                // Create content element list
                ContentElementList contentList =Factory.ContentElement.createList();
                contentList.add(contentTransfer);

                // Attach content to document
                document.set_ContentElements(contentList);
            }

            System.out.println("Prescription content uploaded.");
            
            // 6. CHECK-IN DOCUMENT
            document.checkin(AutoClassify.DO_NOT_AUTO_CLASSIFY,CheckinType.MAJOR_VERSION);

            // Save document
            document.save(RefreshMode.REFRESH);
            System.out.println("Prescription document checked in successfully.");
            
            // 7. DISPLAY DOCUMENT DETAILS
            System.out.println("\n========== TASK 1 RESULT ==========");
            System.out.println("Document ID: " + document.get_Id());
            System.out.println("Document Class: " + document.get_ClassDescription().get_SymbolicName());
            System.out.println("Document Title: " +Task1Config.DOCUMENT_TITLE);
            System.out.println("Patient ID: " + Task1Config.PATIENT_ID);
            System.out.println("Document Version: " +document.get_MajorVersionNumber()+ 
            					"." +document.get_MinorVersionNumber());
            System.out.println("==================================");

        } finally {
            // 8. CLOSE FILENET CONNECTION
            FileNetConnection.closeConnection();
        }
    }
}
