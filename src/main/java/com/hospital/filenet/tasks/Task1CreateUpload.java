
package com.hospital.filenet.tasks;

import com.hospital.filenet.config.FileNetConfig;
// FileNet connection class
import com.hospital.filenet.config.FileNetConnection;

// FileNet API imports
import com.filenet.api.core.ObjectStore;
import com.filenet.api.core.Document;
import com.filenet.api.core.Factory;
import com.filenet.api.constants.AutoClassify;
import com.filenet.api.constants.CheckinType;
import com.filenet.api.constants.RefreshMode;
import com.filenet.api.core.ContentTransfer;
import com.filenet.api.collection.ContentElementList;

// Java imports
import java.io.File;
import java.io.FileInputStream;
import java.util.Date;

public class Task1CreateUpload {

	public static void main(String[] args) {

		FileInputStream inputStream = null;

		try {

			// Establish FileNet connection
			FileNetConnection.connect();

			// Get Object Store
			ObjectStore objectStore =
					FileNetConnection.getObjectStore();

			// Read input file from configuration
			File file = new File(FileNetConfig.PRESCRIPTION_INPUT);

			if (!file.exists()) {
				throw new Exception("Input file not found: " + file.getPath());
			}

			inputStream = new FileInputStream(file);

			// Create Prescription document
			Document document = Factory.Document.createInstance(
					objectStore,
					FileNetConfig.PRESCRIPTION_CLASS
					);

			// Set document title
			document.getProperties().putValue(
					"DocumentTitle",FileNetConfig.DOCUMENT_TITLE);

			// Set inherited patient properties
			document.getProperties().putValue(
					"PatientID1",FileNetConfig.PATIENT_ID);

			document.getProperties().putValue(
					"PatientName1", FileNetConfig.PATIENT_NAME);

			document.getProperties().putValue(
					"MedicalRecordNumber",FileNetConfig.MEDICAL_RECORD_NUMBER);

			document.getProperties().putValue(
					"PatientStatus",FileNetConfig.PATIENT_STATUS);

			document.getProperties().putValue(
					"HospitalDepartment",FileNetConfig.HOSPITAL_DEPARTMENT);

			document.getProperties().putValue(
					"DocumentConfidentiality",FileNetConfig.DOCUMENT_CONFIDENTIALITY);

			document.getProperties().putValue(
					"AdmissionDate",new Date());

			document.getProperties().putValue(
					"TreatingDoctor",FileNetConfig.TREATING_DOCTOR);

			// Set Prescription-specific properties
			document.getProperties().putValue(
					"MedicationName",FileNetConfig.MEDICATION_NAME);

			document.getProperties().putValue(
					"Dosage",FileNetConfig.DOSAGE);

			// Create content transfer
			ContentTransfer contentTransfer =
					Factory.ContentTransfer.createInstance();

			contentTransfer.setCaptureSource(inputStream);
			contentTransfer.set_RetrievalName(file.getName());
			contentTransfer.set_ContentType("text/plain");

			// Add content to document
			ContentElementList contentList =
					Factory.ContentElement.createList();

			contentList.add(contentTransfer);
			document.set_ContentElements(contentList);

			// Check in document as major version
			document.checkin(
					FileNetConfig.AUTO_CLASSIFY,FileNetConfig.CHECKIN_TYPE);

			// Save document
			document.save(RefreshMode.REFRESH);

			// Display result
			System.out.println("Prescription created successfully.");
			System.out.println("Document ID: " + document.get_Id());
			System.out.println("Document Class: " +
					FileNetConfig.PRESCRIPTION_CLASS);
			System.out.println("Version: " + document.get_MajorVersionNumber()
			+ "." + document.get_MinorVersionNumber());

		} catch (Exception e) {

			e.printStackTrace();

		} finally {

			try {
				if (inputStream != null) {
					inputStream.close();
				}
			} catch (Exception e) {
				e.printStackTrace();
			}
			FileNetConnection.closeConnection();
		}
	}
}