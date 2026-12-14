
package com.hospital.filenet.connection;

// FileNet API imports
import com.filenet.api.core.Connection;
import com.filenet.api.core.Domain;
import com.filenet.api.core.Factory;
import com.filenet.api.core.ObjectStore;

// Authentication imports
import com.filenet.api.util.UserContext;
import javax.security.auth.Subject;

public class FileNetConnection {

    // 1. COMMON FILENET CONNECTION CONFIGURATION
	
    // Content Engine URL
    private static final String CE_URI ="http://10.139.166.54:9080/wsi/fncews40mtom";

    // Object Store name
    private static final String OBJECT_STORE = "TARGET";

    // JAAS authentication stanza
    private static final String JAAS_STANZA = "FileNetP8WSI";

    // Credentials from environment variables
    private static final String USERNAME = System.getenv("FILENET_USERNAME");

    private static final String PASSWORD = System.getenv("FILENET_PASSWORD");

    // 2. FILENET CONNECTION OBJECTS
    private static Connection connection;
    private static Domain domain;
    private static ObjectStore objectStore;
    private static Subject subject;

    // 3. ESTABLISH FILENET CONNECTION
    public static void connect() throws Exception {

        // Check credentials
        if (USERNAME == null || PASSWORD == null) {

            throw new Exception("FileNet credentials not found. " +"Set FILENET_USERNAME and FILENET_PASSWORD.");
        }

        // Create connection
        connection = Factory.Connection.getConnection(CE_URI);

        // Create authenticated subject
        subject = UserContext.createSubject(
                connection,
                USERNAME,
                PASSWORD,
                JAAS_STANZA);

        // Apply authentication
        UserContext.get().pushSubject(subject);

        // Fetch Domain
        domain = Factory.Domain.fetchInstance(
                connection,
                null,
                null);

        // Fetch Object Store
        objectStore = Factory.ObjectStore.fetchInstance(
                domain,
                OBJECT_STORE,
                null);

        System.out.println("FileNet connection successful.");
        System.out.println("Connected Object Store: " + OBJECT_STORE);
    }
    // 4. GET OBJECT STORE
    public static ObjectStore getObjectStore() {
        if (objectStore == null) {
            throw new IllegalStateException("FileNet connection is not established.");
        }
        return objectStore;
    }
    
    // 5. GET DOMAIN
    public static Domain getDomain() {
        return domain;
    }

    // 6. CLOSE FILENET CONNECTION
    public static void closeConnection() {
        if (subject != null) {
            UserContext.get().popSubject();
            subject = null;
        }
        connection = null;
        domain = null;
        objectStore = null;
        System.out.println("FileNet connection closed.");
    }
}
