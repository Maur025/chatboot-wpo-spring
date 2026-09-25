package com.kernotec.chatbootwp.web.client;

import com.kernotec.chatbootwp.config.WpApiConfigProperties;
import java.net.http.HttpClient;
import java.time.Duration;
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
    return builder.requestFactory(getRequestFactory())
      .baseUrl(wpConfigProps.getWpApiUrl())
      .defaultHeader(HttpHeaders.AUTHORIZATION, "Bearer " + wpConfigProps.getWpAccessToken())
      .defaultHeader(HttpHeaders.CONTENT_TYPE, MediaType.APPLICATION_JSON_VALUE)
      .build();
  }

  private JdkClientHttpRequestFactory getRequestFactory() {
    var httpClient = HttpClient.newBuilder()
      .connectTimeout(Duration.ofSeconds(wpConfigProps.getConnectTimeout()))
      .build();

    var requestFactory = new JdkClientHttpRequestFactory(httpClient);
    requestFactory.setReadTimeout(Duration.ofSeconds(wpConfigProps.getReadTimeout()));

    return requestFactory;
  }

}
