package com.medapp.risk.client;

import com.medapp.risk.dto.NoteDto;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import java.nio.charset.StandardCharsets;
import java.util.Base64;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

@Component
public class NotesClient {

    private final RestTemplate rest;
    private final String gatewayBaseUrl;
    private final String gatewayUser;
    private final String gatewayPass;

    public NotesClient(RestTemplate rest,
                       @Value("${gateway.base-url}") String gatewayBaseUrl,
                       @Value("${gateway.user}") String gatewayUser,
                       @Value("${gateway.pass}") String gatewayPass) {
        this.rest = rest;
        this.gatewayBaseUrl = gatewayBaseUrl;
        this.gatewayUser = gatewayUser;
        this.gatewayPass = gatewayPass;
    }

    /** Récupère les notes d’un patient via l’API Gateway. */
    public List<NoteDto> getNotesForPatient(Long patientId) {
        HttpHeaders headers = new HttpHeaders();
        if (gatewayUser != null && !gatewayUser.isBlank()) {
            String token = Base64.getEncoder().encodeToString(
                    (gatewayUser + ":" + gatewayPass).getBytes(StandardCharsets.UTF_8)
            );
            headers.set(HttpHeaders.AUTHORIZATION, "Basic " + token);
        }
        HttpEntity<Void> entity = new HttpEntity<>(headers);

        String url = gatewayBaseUrl + "/api/notes?patientId=" + patientId + "&page=0&size=500";
        ResponseEntity<NoteDto[]> resp = rest.exchange(url, HttpMethod.GET, entity, NoteDto[].class);

        NoteDto[] body = resp.getBody();
        if (body == null || body.length == 0) return Collections.emptyList();
        return Arrays.asList(body);
    }
}
