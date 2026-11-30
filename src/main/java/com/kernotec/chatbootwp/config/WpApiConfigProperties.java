package com.kernotec.chatbootwp.config;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;
import org.springframework.validation.annotation.Validated;

@Configuration
@Validated
@ConfigurationProperties(prefix = "wp-api-config")
@Getter
@Setter
public class WpApiConfigProperties {

  @NotBlank
  private String metaAppSecret;

  @NotBlank
  private String wpVerifyToken;

  private String wpAccessToken;
  private String wpAppId;

  private String wpApiUrl;
  private String wpPhoneNumberId;

  private Long connectTimeout;
  private Long readTimeout;
}