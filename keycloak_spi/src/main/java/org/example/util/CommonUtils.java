package org.example.util;

import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Properties;

public class CommonUtils {
    public static ObjectMapper OBJECTMAPPER = new ObjectMapper();

    public static Properties PROPERTIES = new Properties();

    public static String getClientSecret() {
        return PROPERTIES.getProperty("client.secret");
    }

    public static String getClientId() {
        return PROPERTIES.getProperty("client.id");
    }

    public static String getKeyCloakAddress() {
        return PROPERTIES.getProperty("keycloak.address");
    }

    public static String getOauth2ApiAddress() {
        return PROPERTIES.getProperty("oauth2_api.address");
    }

    static {
        try(InputStream in = Files.newInputStream(Paths.get("/opt/keycloak/providers/listener.properties"))) {

            PROPERTIES.load(in);

            System.out.println("Properties loaded");

            System.out.println("SOmething strange is happening here");

        }
        catch (Exception e) {
            e.printStackTrace();
        }
    }
}
