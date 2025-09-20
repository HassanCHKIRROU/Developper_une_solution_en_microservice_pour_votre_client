package com.medapp.front.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.web.client.RestTemplateBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.client.support.BasicAuthenticationInterceptor;
import org.springframework.web.client.RestTemplate;

/**
 * Provides a RestTemplate preconfigured with HTTP Basic auth to call the API Gateway.
 * Credentials come from properties: gateway.user / gateway.pass (defaults admin/admin123).
 */
@Configuration
public class RestConfig {

	
	
	@Bean
	public RestTemplate restTemplate(
	    RestTemplateBuilder builder,
	    @Value("${gateway.user:admin}") String user,
	    @Value("${gateway.pass:admin123}") String pass
	) {
	  return builder
	      .basicAuthentication(user, pass)  
	      .build();                          
	}
}