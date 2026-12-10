
package com.hospital.filenet.config;

// FileNet API imports
import com.filenet.api.constants.AutoClassify;
import com.filenet.api.constants.CheckinType;
import com.filenet.api.constants.ReservationType;

public class FileNetConfig {
	
    // 1. FILENET CONNECTION CONFIGURATION
    // Content Engine URL
    public static final String CE_URI =
            "http://10.139.166.54:9080/wsi/fncews40mtom";

    // Object Store name
    public static final String OBJECT_STORE = "TARGET";

    // JAAS authentication stanza
    public static final String JAAS_STANZA = "FileNetP8WSI";

    // Credentials are read from environment variables
    public static final String USERNAME =
            System.getenv("FILENET_USERNAME");

    public static final String PASSWORD =
            System.getenv("FILENET_PASSWORD");
    
    // 2. DOCUMENT CLASS CONFIGURATION
    // Existing FileNet custom document class
    public static final String PRESCRIPTION_CLASS = "Prescription";
    
    // 3. PATIENT SAMPLE DATA
    public static final String PATIENT_ID = "PT-10001";

    public static final String PATIENT_NAME =
            "FileNet Training Patient";

    public static final String MEDICAL_RECORD_NUMBER =
            "MRN10001";

    public static final String PATIENT_STATUS = "Registered";

    public static final String HOSPITAL_DEPARTMENT =
            "General Medicine";

    public static final String DOCUMENT_CONFIDENTIALITY =
            "Confidential";

    public static final String TREATING_DOCTOR = "Dr. Ram";

    // 4. PRESCRIPTION SAMPLE DATA
    public static final String MEDICATION_NAME = "Paracetamol";

    public static final String DOSAGE = "500 mg";

    public static final String DOCUMENT_TITLE =
            "Prescription Test Document";
    // 5. INPUT AND OUTPUT FILE PATHS
    public static final String PRESCRIPTION_INPUT =
            "input/Prescription-Test.txt";

    public static final String PRESCRIPTION_UPDATED =
            "input/Prescription-Updated.txt";

    public static final String DOWNLOAD_FOLDER =
            "output/downloads";

    // 6. CHECKOUT AND CHECK-IN CONFIGURATION
    public static final ReservationType RESERVATION_TYPE =
            ReservationType.EXCLUSIVE;

    public static final CheckinType CHECKIN_TYPE =
            CheckinType.MAJOR_VERSION;

    public static final AutoClassify AUTO_CLASSIFY =
            AutoClassify.DO_NOT_AUTO_CLASSIFY;

    // 7. TASK 3 UPDATE CONFIGURATION
    public static final String UPDATED_DOCUMENT_TITLE =
            "Prescription Test Document - Sadhana Update";

    // 8. TASK 4 FOLDER CONFIGURATION
    public static final String PATIENT_ROOT_FOLDER =
            "/Patient Records";

    public static final String PATIENT_YEAR_FOLDER =
            "2026";

    public static final String PATIENT_FOLDER =
            "PT-10001";

    // Existing folder name in ACCE (singular)
    public static final String PRESCRIPTION_FOLDER =
            "Prescription";

}
