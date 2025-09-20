package com.medapp.risk.config;

import java.time.Duration;
import java.util.List;

import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.MediaType;
import org.springframework.http.client.ClientHttpRequestInterceptor;
import org.springframework.http.client.SimpleClientHttpRequestFactory;
import org.springframework.web.client.RestTemplate;

/**
 * Configuration des clients HTTP sortants.
 *
 * - Expose un @link RestTemplate
 * - Injecte (si fournis) les identifiants Basic Auth vers les services cibles.
 * - Déclare "Accept: application/json" par défaut.
 */
@Configuration
@EnableConfigurationProperties(AppProperties.class)
public class ClientsConfig {

    @Bean
    public RestTemplate restTemplate(AppProperties props) {
        // Timeouts réseau (à ajuster selon les contraintes)
        SimpleClientHttpRequestFactory factory = new SimpleClientHttpRequestFactory();
        factory.setConnectTimeout((int) Duration.ofSeconds(5).toMillis());
        factory.setReadTimeout((int) Duration.ofSeconds(15).toMillis());

        RestTemplate rt = new RestTemplate(factory);

        // Intercepteur pour:
        //  - forcer "Accept: application/json"
        //  - ajouter Basic Auth si external.basic-user / basic-pass sont définis
        ClientHttpRequestInterceptor common = (request, body, execution) -> {
            // En-têtes communs
            request.getHeaders().setAccept(List.of(MediaType.APPLICATION_JSON));

            // Basic Auth optionnelle
            String user = props.getBasicUser();
            String pass = props.getBasicPass();
            if (user != null && !user.isBlank() && pass != null) {
                request.getHeaders().setBasicAuth(user, pass);
            }
            return execution.execute(request, body);
        };

        rt.getInterceptors().add(common);
        return rt;
    }
}
