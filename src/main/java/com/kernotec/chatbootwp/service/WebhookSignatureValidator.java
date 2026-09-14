package com.kernotec.chatbootwp.service;

import com.kernotec.chatbootwp.config.WpApiConfigProperties;
import java.nio.charset.StandardCharsets;
import java.security.InvalidKeyException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HexFormat;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
@RequiredArgsConstructor
public class WebhookSignatureValidator {

    private static final String SHA256_PREFIX = "sha256=";

    private final WpApiConfigProperties wpApiConfigProperties;

    public void validate(String signatureHeader, String rawPayload) {
        String expected = computeSignature(rawPayload);
        String provided = stripPrefix(signatureHeader);

        if (provided == null || !MessageDigest.isEqual(
                provided.getBytes(StandardCharsets.UTF_8),
                expected.getBytes(StandardCharsets.UTF_8))) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Invalid signature");
        }
    }

    private String stripPrefix(String header) {
        if (header == null || !header.startsWith(SHA256_PREFIX)) {
            return null;
        }
        return header.substring(SHA256_PREFIX.length());
    }

    private String computeSignature(String payload) {
        try {
            Mac mac = Mac.getInstance("HmacSHA256");
            SecretKeySpec key = new SecretKeySpec(
                    wpApiConfigProperties.getMetaAppSecret().getBytes(StandardCharsets.UTF_8),
                    "HmacSHA256");
            mac.init(key);
            return HexFormat.of().formatHex(mac.doFinal(payload.getBytes(StandardCharsets.UTF_8)));
        } catch (NoSuchAlgorithmException | InvalidKeyException e) {
            throw new IllegalStateException("Unable to compute webhook signature", e);
        }
    }
}