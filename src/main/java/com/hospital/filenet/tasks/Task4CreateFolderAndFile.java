
package com.hospital.filenet.tasks;

// Java imports
import java.util.Iterator;

// FileNet imports
import com.filenet.api.core.Document;
import com.filenet.api.core.Factory;
import com.filenet.api.core.Folder;
import com.filenet.api.core.ObjectStore;

import com.filenet.api.collection.FolderSet;

import com.filenet.api.constants.AutoUniqueName;
import com.filenet.api.constants.DefineSecurityParentage;
import com.filenet.api.constants.RefreshMode;
import com.filenet.api.core.ReferentialContainmentRelationship;
import com.filenet.api.util.Id;
import com.filenet.api.core.VersionSeries;
// Configuration imports
import com.hospital.filenet.config.FileNetConfig;
import com.hospital.filenet.config.FileNetConnection;

public class Task4CreateFolderAndFile {

    // Find an existing child folder or create it if missing
    private static Folder getOrCreateFolder(
            Folder parentFolder,
            String folderName) throws Exception {

        // Retrieve direct child folders
        FolderSet childFolders = parentFolder.get_SubFolders();

        // Check whether the required folder already exists
        Iterator<?> iterator = childFolders.iterator();

        while (iterator.hasNext()) {

            Folder childFolder = (Folder) iterator.next();

            if (folderName.equals(childFolder.get_FolderName())) {

                System.out.println("Folder REUSED: " + folderName);

                return childFolder;
            }
        }

        // Create folder only when it does not exist
        Folder newFolder = parentFolder.createSubFolder(folderName);

        newFolder.save(RefreshMode.REFRESH);

        System.out.println("Folder CREATED: " + folderName);

        return newFolder;
    }

    public static void main(String[] args) {

        try {
            // Check whether Document GUID is provided
            if (args.length == 0) {
                throw new Exception("Please provide the Prescription Document GUID.");
            }

            // Establish FileNet connection
            FileNetConnection.connect();

            // Get Object Store
            ObjectStore objectStore =FileNetConnection.getObjectStore();
            
            // 1. RETRIEVE EXISTING ROOT FOLDER
            Folder currentFolder = Factory.Folder.fetchInstance(
                    objectStore,
                    FileNetConfig.PATIENT_ROOT_FOLDER,
                    null);

            System.out.println("Root folder found: " +FileNetConfig.PATIENT_ROOT_FOLDER);

            // 2. CREATE OR REUSE YEAR FOLDER
            currentFolder = getOrCreateFolder(
                    currentFolder,
                    FileNetConfig.PATIENT_YEAR_FOLDER);

            // 3. CREATE OR REUSE PATIENT FOLDER
            currentFolder = getOrCreateFolder(
                    currentFolder,
                    FileNetConfig.PATIENT_FOLDER);

            // 4. CREATE OR REUSE PRESCRIPTION FOLDER
            currentFolder = getOrCreateFolder(
		                    currentFolder,
		                    FileNetConfig.PRESCRIPTION_FOLDER);

            // 5. DISPLAY FINAL FOLDER DETAILS

            System.out.println("\n----- TARGET FOLDER DETAILS -----");

            System.out.println("Folder Path: " + currentFolder.get_PathName());

            System.out.println("Folder GUID: " + currentFolder.get_Id());
            
            // 6. RETRIEVE EXISTING PRESCRIPTION DOCUMENT
            Id documentId = new Id(args[0]);

         // Retrieve the original document
            Document originalDocument =
                    Factory.Document.fetchInstance(
                            objectStore,
                            documentId,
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

            System.out.println("\n----- DOCUMENT DETAILS -----");

            System.out.println("Document GUID: " + document.get_Id());

            System.out.println("Document Title: " +
            					document.getProperties().getStringValue("DocumentTitle"));

            // 7. CHECK EXISTING FILING RELATIONSHIP
            boolean alreadyFiled = false;

            FolderSet filedFolders = document.get_FoldersFiledIn();

            Iterator<?> filedIterator = filedFolders.iterator();

            while (filedIterator.hasNext()) {
                Folder filedFolder = (Folder) filedIterator.next();
                if (filedFolder.get_Id().toString().equals(
                        currentFolder.get_Id().toString())) {
                    alreadyFiled = true;
                    break;
                }
            }
            

         // 8. FILE DOCUMENT ONLY IF NOT ALREADY FILED
         if (alreadyFiled) {

             System.out.println("FILING SKIPPED: Document is already in target folder.");

         } else {

             // Create the filing relationship
             ReferentialContainmentRelationship relationship =
                     currentFolder.file(
                             document,
                             AutoUniqueName.AUTO_UNIQUE,
                             document.get_Name(),
                             DefineSecurityParentage.DO_NOT_DEFINE_SECURITY_PARENTAGE
                     );

             // Save the filing relationship
             relationship.save(RefreshMode.REFRESH);

             System.out.println("FILING SUCCESS: Document filing relationship saved.");
         }

            // 9. FINAL RESULT
            System.out.println("\n----- TASK 4 SUMMARY -----");

            System.out.println("Target Folder: " + currentFolder.get_PathName());

            System.out.println("Folder GUID: " + currentFolder.get_Id());

            System.out.println("Document GUID: " + document.get_Id());

            System.out.println("Filing Result: " +(alreadyFiled ? "SKIPPED - ALREADY FILED" : "SUCCESS"));

            System.out.println("\nTask 4 completed.");

        } catch (Exception e) {

            e.printStackTrace();

        } finally {

            // Close FileNet connection
            FileNetConnection.closeConnection();
        }
    }
}
