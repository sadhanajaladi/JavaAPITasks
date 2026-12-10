
package com.hospital.filenet.tasks;

// Java imports
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;

// FileNet imports
import com.filenet.api.core.Document;
import com.filenet.api.core.Factory;
import com.filenet.api.core.ObjectStore;
import com.filenet.api.core.ContentElement;
import com.filenet.api.collection.ContentElementList;
import com.filenet.api.core.ContentTransfer;
import com.filenet.api.property.Properties;
import com.filenet.api.util.Id;

// Configuration imports
import com.hospital.filenet.config.FileNetConfig;
import com.hospital.filenet.config.FileNetConnection;

public class Task2Download {

    public static void main(String[] args) {

        InputStream inputStream = null;
        FileOutputStream outputStream = null;

        try {

            // Check whether Document GUID is provided
            if (args.length == 0) {
                throw new Exception(
                        "Please provide the Prescription Document GUID."
                );
            }

            // Establish FileNet connection
            FileNetConnection.connect();

            // Get Object Store
            ObjectStore objectStore =
                    FileNetConnection.getObjectStore();

            // Read Document GUID from command-line argument
            Id documentId = new Id(args[0]);

            // Retrieve Prescription document
            Document document = Factory.Document.fetchInstance(
                    objectStore,
                    documentId,
                    null
            );

            System.out.println("Prescription retrieved successfully.");

            // Display document details
            Properties properties = document.getProperties();

            System.out.println("\n----- DOCUMENT DETAILS -----");

            System.out.println("Document ID: " + document.get_Id());

            System.out.println("Document Title: " +properties.getStringValue("DocumentTitle"));

            System.out.println("Patient ID: " +properties.getStringValue("PatientID1"));

            System.out.println("Patient Name: " +properties.getStringValue("PatientName1"));

            System.out.println("Medical Record Number: " +properties.getStringValue("MedicalRecordNumber"));

            System.out.println("Medication Name: " +properties.getStringValue("MedicationName"));

            System.out.println("Dosage: " +properties.getStringValue("Dosage"));

            System.out.println("Version: " +document.get_MajorVersionNumber() + "." +document.get_MinorVersionNumber());

            // Get document content elements
            ContentElementList contentList =
                    document.get_ContentElements();

            if (contentList == null || contentList.isEmpty()) {
                throw new Exception("Document has no content.");
            }

            // Create download directory if it does not exist
            File downloadDirectory =new File(FileNetConfig.DOWNLOAD_FOLDER);

            if (!downloadDirectory.exists()) {
                downloadDirectory.mkdirs();
            }

            // Download each content element
            for (int i = 0; i < contentList.size(); i++) {

                ContentElement contentElement =(ContentElement) contentList.get(i);

                if (contentElement instanceof ContentTransfer) {

                    ContentTransfer contentTransfer =(ContentTransfer) contentElement;

                    // Get original file name
                    String fileName =contentTransfer.get_RetrievalName();

                    if (fileName == null || fileName.trim().isEmpty()) {
                        fileName = "Prescription-Downloaded.txt";
                    }

                    // Create output file
                    File outputFile =new File(downloadDirectory, fileName);

                    // Avoid overwriting an existing file
                    int count = 1;

                    while (outputFile.exists()) {

                        String newFileName ="Downloaded-" + count + "-" + fileName;

                        outputFile =new File(downloadDirectory, newFileName);

                        count++;
                    }

                    // Read content from FileNet
                    inputStream =contentTransfer.accessContentStream();

                    outputStream =new FileOutputStream(outputFile);

                    byte[] buffer = new byte[4096];

                    int bytesRead;
                    long totalBytes = 0;

                    while ((bytesRead = inputStream.read(buffer)) != -1) {

                        outputStream.write(buffer, 0, bytesRead);

                        totalBytes += bytesRead;
                    }

                    outputStream.flush();

                    System.out.println("\n----- DOWNLOAD DETAILS -----");

                    System.out.println("File Name: " +outputFile.getName());

                    System.out.println("Saved Location: " +outputFile.getAbsolutePath());

                    System.out.println("Total Bytes: " + totalBytes);

                    inputStream.close();
                    inputStream = null;

                    outputStream.close();
                    outputStream = null;
                }
            }

            System.out.println("\nTask 2 completed successfully.");

        } catch (Exception e) {

            e.printStackTrace();

        } finally {

            try {
                if (inputStream != null) {
                    inputStream.close();
                }

                if (outputStream != null) {
                    outputStream.close();
                }

            } catch (Exception e) {
                e.printStackTrace();
            }

            // Close FileNet connection
            FileNetConnection.closeConnection();
        }
    }
}
