
package com.hospital.filenet.task3;

// FileNet constants
import com.filenet.api.constants.CheckinType;
import com.filenet.api.constants.ReservationType;
import com.filenet.api.constants.AutoClassify;

public class Task3Config {
	
    // 1. DOCUMENT IDENTIFICATION
    // Existing Prescription document GUID
    public static final String DOCUMENT_GUID ="{ENTER_YOUR_EXISTING_DOCUMENT_GUID}";

    // 2. DOCUMENT UPDATE CONFIGURATION
    // Updated document title
    public static final String UPDATED_DOCUMENT_TITLE ="Prescription Test Document - Sadhana Update";

    // 3. UPDATED CONTENT FILE
    // Local file containing updated prescription content
    public static final String PRESCRIPTION_UPDATED ="input/Prescription-Updated.txt";

    // 4. CHECKOUT CONFIGURATION
    public static final ReservationType RESERVATION_TYPE =ReservationType.EXCLUSIVE;

    // 5. CHECK-IN CONFIGURATION
    // Create a new major version after updating
    public static final CheckinType CHECKIN_TYPE =CheckinType.MAJOR_VERSION;

    // Do not automatically classify the document
    public static final AutoClassify AUTO_CLASSIFY =AutoClassify.DO_NOT_AUTO_CLASSIFY;

}
