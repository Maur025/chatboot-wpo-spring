package com.kernotec.chatbootwp.web.client;

import com.kernotec.chatbootwp.config.WpApiConfigProperties;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.client.JdkClientHttpRequestFactory;
import org.springframework.web.client.RestClient;

@Configuration
@RequiredArgsConstructor
public class WhatsappClientConfig {

    private final WpApiConfigProperties wpConfigProps;

    @Bean
    public RestClient whatsappRestClient(RestClient.Builder builder) {
        return builder.requestFactory(new JdkClientHttpRequestFactory())
            .baseUrl(wpConfigProps.getWpApiUrl())
            .defaultHeader(HttpHeaders.AUTHORIZATION, "Bearer " + wpConfigProps.getWpAccessToken())
            .defaultHeader(HttpHeaders.CONTENT_TYPE, MediaType.APPLICATION_JSON_VALUE)
            .build();
    }

}
