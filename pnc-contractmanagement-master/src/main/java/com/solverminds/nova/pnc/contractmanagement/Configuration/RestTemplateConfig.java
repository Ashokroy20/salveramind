package com.solverminds.nova.pnc.contractmanagement.Configuration;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestTemplate;

@Configuration
public class RestTemplateConfig {
	
	  @Value("${resttemplate.connection.timeout}")
	    private int connectionTimeout;

	    @Value("${resttemplate.read.timeout}")
	    private int readTimeout;


    @Bean
    public RestTemplate restTemplate() {
        return new RestTemplate();
    }
}
