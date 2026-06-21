package org.example.listener;


import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonNode;
import org.apache.http.client.HttpResponseException;
import org.example.sync_service.EmployeeSyncService;
import org.keycloak.events.Event;
import org.keycloak.events.EventListenerProvider;
import org.keycloak.events.admin.AdminEvent;
import org.keycloak.events.admin.OperationType;
import org.keycloak.events.admin.ResourceType;
import org.example.util.CommonUtils;


import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.HashMap;
import java.util.Map;


public class CustomEventListenerProvider implements EventListenerProvider {


    @Override
    public void onEvent(Event event) {
        System.out.println("Event received: " + event.toString());
    }

    @Override
    public void onEvent(AdminEvent adminEvent, boolean b) {
        System.out.println("EV");
        System.out.println("Admin Event received: " + adminEvent.toString());

        System.out.println("Resource Path: "
                + adminEvent.getResourcePath());

        if(adminEvent.getOperationType() == OperationType.CREATE &&
            adminEvent.getResourceType() == ResourceType.USER) {

            EmployeeSyncService.syncEmployeeOnCreateEvent(adminEvent);
        }
    }



    @Override
    public void close() {

    }
}
