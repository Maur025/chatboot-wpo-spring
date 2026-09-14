package com.kernotec.chatbootwp.config;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

@Configuration
@ConfigurationProperties(prefix = "wp-api-config")
@Getter
@Setter
public class WpApiConfigProperties {

    private String metaAppSecret;
    private String wpVerifyToken;
    private String wpAccessToken;
    private String wpAppId;
}
