
package com.hospital.filenet.tasks;

import java.io.File;
import java.io.FileInputStream;

import com.filenet.api.constants.RefreshMode;
import com.filenet.api.core.ContentTransfer;
import com.filenet.api.core.Document;
import com.filenet.api.core.Factory;
import com.filenet.api.core.ObjectStore;
import com.filenet.api.core.VersionSeries;
import com.filenet.api.util.Id;

import com.hospital.filenet.config.FileNetConfig;
import com.hospital.filenet.config.FileNetConnection;

public class Task3UpdatePrescription {

    public static void main(String[] args) {

        try {

            if (args.length == 0) {
                System.out.println("Please provide the document GUID.");
                return;
            }

            String documentId = args[0];

            // Connect to FileNet
            FileNetConnection.connect();

            ObjectStore objectStore =
                    FileNetConnection.getObjectStore();

            // Retrieve the original document
            Document originalDocument =
                    Factory.Document.fetchInstance(
                            objectStore,
                            new Id(documentId),
                            null
                    );

            // Retrieve the document's VersionSeries
            VersionSeries versionSeries =
                    Factory.VersionSeries.fetchInstance(
                            objectStore,
                            originalDocument.get_VersionSeries().get_Id(),
                            null
                    );

            // Retrieve the latest released version
            Document document =
                    (Document) versionSeries.get_CurrentVersion();

            String oldTitle =
                    document.getProperties()
                            .getStringValue("DocumentTitle");

            String oldVersion =
                    document.get_MajorVersionNumber() + "." +
                    document.get_MinorVersionNumber();

            System.out.println("----- ORIGINAL DOCUMENT -----");
            System.out.println("Document ID: " + document.get_Id());
            System.out.println("Old Title: " + oldTitle);
            System.out.println("Old Version: " + oldVersion);

            // Check whether the document is already reserved
            boolean isReserved =
                    document.getProperties()
                            .getBooleanValue("IsReserved");

            if (isReserved) {
                System.out.println("Document is already reserved.");
                return;
            }

            // Check out the current document
            System.out.println("Checkout started...");

            document.checkout(
                    FileNetConfig.RESERVATION_TYPE,
                    null,
                    null,
                    null
            );

            document.save(RefreshMode.REFRESH);

            System.out.println("Checkout successful.");

            // Retrieve the reservation
            Document reservation =
                    (Document) document.get_Reservation();

            // Update the document title
            reservation.getProperties()
                    .putValue(
                            "DocumentTitle",
                            FileNetConfig.UPDATED_DOCUMENT_TITLE
                    );

            reservation.save(RefreshMode.REFRESH);

            System.out.println("Document title updated successfully.");

            // Read the updated content file
            File inputFile =
                    new File(FileNetConfig.PRESCRIPTION_UPDATED);

            FileInputStream fileInputStream =
                    new FileInputStream(inputFile);

            ContentTransfer contentTransfer =
                    Factory.ContentTransfer.createInstance();

            contentTransfer.setCaptureSource(fileInputStream);
            contentTransfer.set_RetrievalName(inputFile.getName());
            contentTransfer.set_ContentType("text/plain");

            // Replace the existing document content
            com.filenet.api.collection.ContentElementList contentList =
                    Factory.ContentElement.createList();

            contentList.add(contentTransfer);

            reservation.set_ContentElements(contentList);
            reservation.save(RefreshMode.REFRESH);

            fileInputStream.close();

            System.out.println("Document content replaced successfully.");

            // Check in the updated document as a major version
            reservation.checkin(
                    FileNetConfig.AUTO_CLASSIFY,
                    FileNetConfig.CHECKIN_TYPE
            );

            reservation.save(RefreshMode.REFRESH);

            System.out.println("Check-in successful.");

            // Retrieve the updated VersionSeries
            VersionSeries updatedVersionSeries =
                    Factory.VersionSeries.fetchInstance(
                            objectStore,
                            document.get_VersionSeries().get_Id(),
                            null
                    );

            // Retrieve the latest released version
            Document latestDocument =
                    (Document) updatedVersionSeries.get_CurrentVersion();

            String newTitle =
                    latestDocument.getProperties()
                            .getStringValue("DocumentTitle");

            String newVersion =
                    latestDocument.get_MajorVersionNumber() + "." +
                    latestDocument.get_MinorVersionNumber();

            System.out.println("\n----- UPDATED DOCUMENT -----");
            System.out.println("New Title: " + newTitle);
            System.out.println("New Version: " + newVersion);

            System.out.println("\n----- TASK 3 SUMMARY -----");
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
