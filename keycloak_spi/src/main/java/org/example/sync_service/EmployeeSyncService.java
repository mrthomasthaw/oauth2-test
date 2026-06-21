package org.example.sync_service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonNode;
import org.apache.http.client.HttpResponseException;
import org.example.util.CommonUtils;
import org.keycloak.events.admin.AdminEvent;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.channels.ClosedChannelException;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ExecutionException;


public class EmployeeSyncService {

    public static void syncEmployeeOnCreateEvent(AdminEvent adminEvent) {

        try {
            String token = getAccessToken();

            System.out.println("Syncing Employee On Create");

            HttpClient httpClient = HttpClient.newHttpClient();

            Map<String, Object> fields = extractUserDataFromEvent(adminEvent);

            HttpRequest httpRequest = HttpRequest.newBuilder()
                    .uri(URI.create(CommonUtils.getOauth2ApiAddress() + "/create-employee"))
                    .header("Content-Type", "application/json")
                    .header("Authorization", "Bearer " + token)
                    .POST(HttpRequest.BodyPublishers.ofString(CommonUtils.OBJECTMAPPER.writeValueAsString(fields)))
                    .build();


            HttpResponse<String> response = httpClient
                    .send(httpRequest, HttpResponse.BodyHandlers.ofString());

            System.out.println("response : " + response.body());
        }
        catch (ClosedChannelException e) {
            e.printStackTrace();
            System.out.println("ClosedChannelException " + e.getLocalizedMessage());
            System.out.println("Closed channel : " + e.getMessage());
        }
        catch (IOException | InterruptedException e) {
            e.printStackTrace();
        }
        catch (Exception e) {
            e.printStackTrace();

            System.out.println("Exception : " + e.getMessage());
        }
    }

    private static Map<String, Object> extractUserDataFromEvent(AdminEvent adminEvent) throws JsonProcessingException {
        Map<String, Object> fields = new HashMap<>();

        JsonNode node = CommonUtils.OBJECTMAPPER.readTree(adminEvent.getRepresentation());

        String kId = adminEvent.getResourcePath().split("/")[1];
        System.out.println("Kid " + kId);
        fields.put("keycloakId", adminEvent.getResourcePath().split("/")[1]);
        fields.put("username", node.get("username").asText());
        fields.put("email", node.get("email").asText());
        fields.put("enabled", node.get("enabled").asBoolean());

        if(node.get("firstName") != null) {
            fields.put("firstName", node.get("firstName").asText());
        }

        if(node.get("lastName") != null) {
            fields.put("lastName", node.get("lastName").asText());
        }

        return fields;
    }

    public static String getAccessToken() throws IOException, InterruptedException {
        HttpClient httpClient = HttpClient.newHttpClient();

        HttpRequest httpRequest = HttpRequest.newBuilder()
                .uri(URI.create(CommonUtils.getKeyCloakAddress() + "/realms/demo-realm/protocol/openid-connect/token"))
                .header("Content-Type", "application/x-www-form-urlencoded")
                .POST(HttpRequest.BodyPublishers.ofString(
                        "grant_type=client_credentials" +
                                "&client_id=" + CommonUtils.getClientId() +
                                "&client_secret=" + CommonUtils.getClientSecret()
                ))
                .build();

        HttpResponse<String> response = httpClient.send(httpRequest, HttpResponse.BodyHandlers.ofString());

        System.out.println("response : " + response.toString());
//        if(response.statusCode() != 200) {
//            throw new HttpResponseException(response.statusCode(), response.body());
//        }

        return CommonUtils.OBJECTMAPPER.readTree(response.body()).get("access_token").asText();
    }
}
