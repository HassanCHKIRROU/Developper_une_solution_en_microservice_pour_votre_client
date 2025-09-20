package com.medapp.risk.client;

import com.medapp.risk.dto.PatientDto;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import java.nio.charset.StandardCharsets;
import java.util.Base64;

@Component
public class PatientClient {

    private final RestTemplate rest;
    private final String gatewayBaseUrl;
    private final String gatewayUser;
    private final String gatewayPass;

    public PatientClient(RestTemplate rest,
                         @Value("${gateway.base-url}") String gatewayBaseUrl,
                         @Value("${gateway.user}") String gatewayUser,
                         @Value("${gateway.pass}") String gatewayPass) {
        this.rest = rest;
        this.gatewayBaseUrl = gatewayBaseUrl;
        this.gatewayUser = gatewayUser;
        this.gatewayPass = gatewayPass;
    }

    /** Récupère un patient par son id via l’API Gateway. */
    public PatientDto getPatient(Long patientId) {
        HttpHeaders headers = new HttpHeaders();
        if (gatewayUser != null && !gatewayUser.isBlank()) {
            String token = Base64.getEncoder().encodeToString(
                    (gatewayUser + ":" + gatewayPass).getBytes(StandardCharsets.UTF_8)
            );
            headers.set(HttpHeaders.AUTHORIZATION, "Basic " + token);
        }
        HttpEntity<Void> entity = new HttpEntity<>(headers);

        String url = gatewayBaseUrl + "/api/patients/" + patientId;
        ResponseEntity<PatientDto> resp = rest.exchange(url, HttpMethod.GET, entity, PatientDto.class);

        PatientDto body = resp.getBody();
        if (body == null) {
            throw new IllegalStateException("Réponse vide de l’API patient pour id=" + patientId);
        }
        return body;
    }
}
