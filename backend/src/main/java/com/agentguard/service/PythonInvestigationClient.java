
package com.agentguard.service;

import com.agentguard.dto.analysis.InvestigationAnalysisRequest;
import com.agentguard.dto.analysis.InvestigationAnalysisResponse;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ResponseStatusException;

import tools.jackson.databind.ObjectMapper;

@Component
public class PythonInvestigationClient {

    private final HttpClient httpClient;
    private final ObjectMapper objectMapper;
    private final String baseUrl;

    public PythonInvestigationClient(
            ObjectMapper objectMapper,
            @Value("${agentguard.ai-service.base-url}") String baseUrl) {

        this.httpClient = HttpClient.newBuilder()
                .version(HttpClient.Version.HTTP_1_1)
                .build();

        this.objectMapper = objectMapper;
        this.baseUrl = baseUrl;
    }

    public InvestigationAnalysisResponse investigate(
            InvestigationAnalysisRequest request) {

        try {
            String jsonBody = objectMapper.writeValueAsString(request);

            if (jsonBody == null || jsonBody.isBlank()) {
                throw new ResponseStatusException(
                        HttpStatus.BAD_GATEWAY,
                        "Unable to serialize investigation request");
            }

            HttpRequest httpRequest = HttpRequest.newBuilder()
                    .uri(URI.create(
                            baseUrl + "/api/v1/analysis/investigate"))
                    .header("Content-Type", "application/json")
                    .header("Accept", "application/json")
                    .POST(HttpRequest.BodyPublishers.ofString(
                            jsonBody, StandardCharsets.UTF_8))
                    .build();

            HttpResponse<String> httpResponse = httpClient.send(
                    httpRequest,
                    HttpResponse.BodyHandlers.ofString(
                            StandardCharsets.UTF_8));

            if (httpResponse.statusCode() < 200
                    || httpResponse.statusCode() >= 300) {

                throw new ResponseStatusException(
                        HttpStatus.BAD_GATEWAY,
                        "Python AI service returned HTTP "
                                + httpResponse.statusCode()
                                + ". Details: " + httpResponse.body());
            }

            InvestigationAnalysisResponse response =
                    objectMapper.readValue(
                            httpResponse.body(),
                            InvestigationAnalysisResponse.class);

            if (response == null) {
                throw new ResponseStatusException(
                        HttpStatus.BAD_GATEWAY,
                        "Python AI service returned an empty response");
            }

            return response;

        } catch (InterruptedException exception) {

            Thread.currentThread().interrupt();

            throw new ResponseStatusException(
                    HttpStatus.SERVICE_UNAVAILABLE,
                    "Python AI service request was interrupted",
                    exception);

        } catch (IOException exception) {

            throw new ResponseStatusException(
                    HttpStatus.SERVICE_UNAVAILABLE,
                    "Unable to communicate with Python AI service",
                    exception);

        } catch (ResponseStatusException exception) {

            throw exception;

        } catch (Exception exception) {

            throw new ResponseStatusException(
                    HttpStatus.INTERNAL_SERVER_ERROR,
                    "Failed to process investigation request: "
                            + exception.getMessage(),
                    exception);
        }
    }
}
