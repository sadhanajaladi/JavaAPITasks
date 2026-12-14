
package com.hospital.filenet.task2;

// Java imports
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;

// FileNet imports
import com.filenet.api.core.Document;
import com.filenet.api.core.Factory;
import com.filenet.api.core.ObjectStore;
import com.filenet.api.collection.ContentElementList;
import com.filenet.api.core.ContentTransfer;

// Common connection import
import com.hospital.filenet.connection.FileNetConnection;

public class Task2Download {

    public static void main(String[] args) throws Exception {

        try {
        	
            // 1. ESTABLISH FILENET CONNECTION
            FileNetConnection.connect();

            // Get Object Store
            ObjectStore objectStore =FileNetConnection.getObjectStore();

            // 2. RETRIEVE DOCUMENT USING GUID
            Document document =Factory.Document.fetchInstance(
                            objectStore,
                            Task2Config.DOCUMENT_GUID,
                            null);

            System.out.println("Prescription document retrieved successfully.");

            // 3. GET DOCUMENT CONTENT
            ContentElementList contentList =document.get_ContentElements();

            if (contentList == null || contentList.isEmpty()) {
                throw new Exception("Document does not contain any content.");
            }

            // Get first content element
            ContentTransfer contentTransfer =(ContentTransfer) contentList.get(0);

            // 4. CREATE DOWNLOAD FOLDER
            File downloadFolder =new File(Task2Config.DOWNLOAD_FOLDER);

            if (!downloadFolder.exists()) {
                downloadFolder.mkdirs();
            }
            
            // 5. DOWNLOAD DOCUMENT CONTENT
            File outputFile = new File(
                    downloadFolder,
                    Task2Config.DOWNLOAD_FILE_NAME);

            try (
                InputStream inputStream = contentTransfer.accessContentStream();

                FileOutputStream outputStream =new FileOutputStream(outputFile)
            ) {

                byte[] buffer = new byte[4096];
                int bytesRead;
                while ((bytesRead =inputStream.read(buffer)) != -1) {
                    outputStream.write(
                            buffer,
                            0,
                            bytesRead);
                }
            }

            System.out.println("Prescription content downloaded successfully.");

            // 6. DISPLAY DOWNLOAD DETAILS
            System.out.println("\n========== TASK 2 RESULT ==========");
            System.out.println("Document GUID: " + Task2Config.DOCUMENT_GUID);
            System.out.println("Downloaded File: " + outputFile.getName());
            System.out.println("Download Location: " +outputFile.getAbsolutePath());
            System.out.println("File Size: " + outputFile.length() + " bytes");
            System.out.println("==================================");

        } finally {
            // 7. CLOSE FILENET CONNECTION
            FileNetConnection.closeConnection();
        }
    }
}
