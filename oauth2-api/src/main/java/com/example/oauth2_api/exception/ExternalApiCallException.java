package com.example.oauth2_api.exception;

import org.springframework.http.HttpStatusCode;
import org.springframework.web.client.HttpClientErrorException;

public class ExternalApiCallException extends HttpClientErrorException {

    public ExternalApiCallException(HttpStatusCode statusCode, String msg) {
        super(statusCode, msg);
    }
}
