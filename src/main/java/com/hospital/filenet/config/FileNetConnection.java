
package com.hospital.filenet.config;

// FileNet API imports
import com.filenet.api.core.Connection;
import com.filenet.api.core.Domain;
import com.filenet.api.core.Factory;
import com.filenet.api.core.ObjectStore;

// Authentication imports
import com.filenet.api.util.UserContext;
import javax.security.auth.Subject;

public class FileNetConnection {

    // FileNet connection objects
    private static Connection connection;
    private static Domain domain;
    private static ObjectStore objectStore;

    // Store the authenticated user context
    private static Subject subject;

    // 1. ESTABLISH FILENET CONNECTION
    public static void connect() throws Exception {

        // Read credentials from configuration
        if (FileNetConfig.USERNAME == null ||
                FileNetConfig.PASSWORD == null) {

            throw new Exception(
                    "FileNet credentials not found. " +
                    "Set FILENET_USERNAME and FILENET_PASSWORD."
            );
        }

        // Create connection using configured CE URL
        connection = Factory.Connection.getConnection(
                FileNetConfig.CE_URI
        );

        // Create authenticated subject
        subject = UserContext.createSubject(
                connection,
                FileNetConfig.USERNAME,
                FileNetConfig.PASSWORD,
                FileNetConfig.JAAS_STANZA
        );

        // Apply authentication context
        UserContext.get().pushSubject(subject);

        // Fetch FileNet Domain
        domain = Factory.Domain.fetchInstance(
                connection,
                null,
                null
        );

        // Fetch configured Object Store
        objectStore = Factory.ObjectStore.fetchInstance(
                domain,
                FileNetConfig.OBJECT_STORE,
                null
        );

        System.out.println("FileNet connection successful.");
        System.out.println(
                "Connected Object Store: " +
                FileNetConfig.OBJECT_STORE
        );
    }

    // 2. GET OBJECT STORE
    public static ObjectStore getObjectStore() {

        return objectStore;
    }

    // 3. GET DOMAIN
    public static Domain getDomain() {

        return domain;
    }

    // 4. CLOSE FILENET CONNECTION
    public static void closeConnection() {

        // Remove authenticated subject
        if (subject != null) {

            UserContext.get().popSubject();
            subject = null;
        }

        // Clear connection references
        connection = null;
        domain = null;
        objectStore = null;

        System.out.println("FileNet connection closed.");
    }
}
