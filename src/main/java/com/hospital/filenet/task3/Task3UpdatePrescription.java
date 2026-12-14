
package com.hospital.filenet.task3;

import java.io.File;
import java.io.FileInputStream;

import com.filenet.api.constants.RefreshMode;
import com.filenet.api.core.ContentTransfer;
import com.filenet.api.core.Document;
import com.filenet.api.core.Factory;
import com.filenet.api.core.ObjectStore;
import com.filenet.api.core.VersionSeries;
import com.filenet.api.util.Id;

import com.hospital.filenet.connection.FileNetConnection;

public class Task3UpdatePrescription {

    public static void main(String[] args) {

        try {
            // Get document GUID from arguments or config
            String documentId;

            if (args.length > 0) {
                documentId = args[0];
            } else {
                documentId = Task3Config.DOCUMENT_GUID;
            }

            // Connect to FileNet
            FileNetConnection.connect();

            ObjectStore objectStore =FileNetConnection.getObjectStore();

            // Retrieve the original document
            Document originalDocument = Factory.Document.fetchInstance(
                            objectStore,
                            new Id(documentId),
                            null);

            // Retrieve the document's VersionSeries
            VersionSeries versionSeries =Factory.VersionSeries.fetchInstance(
                            objectStore,
                            originalDocument.get_VersionSeries().get_Id(),
                            null);

            // Retrieve the latest released version
            Document document =(Document) versionSeries.get_CurrentVersion();

            String oldTitle =document.getProperties().getStringValue("DocumentTitle");

            String oldVersion =document.get_MajorVersionNumber() + "." +document.get_MinorVersionNumber();

            System.out.println("Original Document");
            System.out.println("Document ID: " + document.get_Id());
            System.out.println("Old Title: " + oldTitle);
            System.out.println("Old Version: " + oldVersion);

            // Check whether the document is already reserved
            boolean isReserved =document.getProperties().getBooleanValue("IsReserved");

            if (isReserved) {
                System.out.println("Document is already reserved.");
                return;
            }

            // Check out the current document
            System.out.println("Checkout started...");
            document.checkout(Task3Config.RESERVATION_TYPE,
                    null,
                    null,
                    null);

            document.save(RefreshMode.REFRESH);
            System.out.println("Checkout successful.");

            // Retrieve the reservation
            Document reservation =(Document) document.get_Reservation();

            // Update the document title
            reservation.getProperties().putValue(
                            "DocumentTitle",
                            Task3Config.UPDATED_DOCUMENT_TITLE);
            reservation.save(RefreshMode.REFRESH);
            System.out.println("Document title updated successfully.");

            // Read the updated content file
            File inputFile =new File(Task3Config.PRESCRIPTION_UPDATED);

            if (!inputFile.exists()) {
                throw new Exception("Updated prescription file not found: " +inputFile.getAbsolutePath());
            }

            // Replace the existing document content
            try (FileInputStream fileInputStream =new FileInputStream(inputFile)) {

                ContentTransfer contentTransfer =Factory.ContentTransfer.createInstance();
                contentTransfer.setCaptureSource(fileInputStream);
                contentTransfer.set_RetrievalName(inputFile.getName());
                contentTransfer.set_ContentType("text/plain");

                com.filenet.api.collection.ContentElementList contentList =Factory.ContentElement.createList();

                contentList.add(contentTransfer);
                reservation.set_ContentElements(contentList);
                reservation.save(RefreshMode.REFRESH);
            }

            System.out.println("Document content replaced successfully.");

            // Check in the updated document as a major version
            reservation.checkin(Task3Config.AUTO_CLASSIFY,
                    Task3Config.CHECKIN_TYPE);
            reservation.save(RefreshMode.REFRESH);
            System.out.println("Check-in successful.");

            // Retrieve the updated VersionSeries
            VersionSeries updatedVersionSeries =Factory.VersionSeries.fetchInstance(
                            objectStore,
                            originalDocument.get_VersionSeries().get_Id(),
                            null);

            // Retrieve the latest released version
            Document latestDocument =(Document) updatedVersionSeries.get_CurrentVersion();
            String newTitle =latestDocument.getProperties().getStringValue("DocumentTitle");

            String newVersion =latestDocument.get_MajorVersionNumber() + "." +latestDocument.get_MinorVersionNumber();

            System.out.println("\nUpdated Document");
            System.out.println("New Title: " + newTitle);
            System.out.println("New Version: " + newVersion);
            System.out.println("\nTask 3 Summary");
            System.out.println("Old Title: " + oldTitle);
            System.out.println("New Title: " + newTitle);
            System.out.println("Old Version: " + oldVersion);
            System.out.println("New Version: " + newVersion);
            System.out.println("\nTask 3 completed successfully.");

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            FileNetConnection.closeConnection();
        }
    }
}
