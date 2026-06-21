package org.example;

import org.example.util.CommonUtils;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class App {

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
        if(response.statusCode() == 200)
            return CommonUtils.OBJECTMAPPER.readTree(response.body()).get("access_token").asText();

        return CommonUtils.OBJECTMAPPER.readTree(response.body()).get("error").asText();
    }

    public static void main(String[] args) throws IOException, InterruptedException {
        String res = getAccessToken();
        System.out.println(res);
    }
}
