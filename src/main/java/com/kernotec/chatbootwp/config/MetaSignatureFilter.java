package com.kernotec.chatbootwp.config;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.HexFormat;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;
import org.springframework.web.util.ContentCachingRequestWrapper;

@Component
@RequiredArgsConstructor
public class MetaSignatureFilter extends OncePerRequestFilter {

    private static final String ALGORITHM = "HmacSHA256";
    private static final String SIGNATURE_HEADER_NAME = "X-Hub-Signature-256";
    private static final int CACHE_LIMIT = 1024 * 1024; // 1 MB

    private final WpApiConfigProperties wpConfigProps;

    @Override
    protected boolean shouldNotFilter(HttpServletRequest request) {
        boolean isWebhookPath = "/api/whatsapp-webhook".equals(request.getRequestURI());
        boolean isPostMethod = "POST".equalsIgnoreCase(request.getMethod());

        return !(isWebhookPath && isPostMethod);
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response,
        FilterChain filterChain) throws ServletException, IOException
    {
        var requestWrapper = new ContentCachingRequestWrapper(request, CACHE_LIMIT);

        filterChain.doFilter(requestWrapper, response);

        String signatureHeader = requestWrapper.getHeader(SIGNATURE_HEADER_NAME);

        if (signatureHeader != null && signatureHeader.startsWith("sha256=")) {
            String signatureHash = signatureHeader.substring(7);

            byte[] bodyBytes = requestWrapper.getContentAsByteArray();

            if (!isValidSignature(bodyBytes, signatureHash)) {
                response.setStatus(HttpStatus.UNAUTHORIZED.value());
                response.getWriter()
                    .write("Invalid signature");
            }
        }

    }

    private boolean isValidSignature(byte[] bodyBytes, String signatureHash) {

        try {
            Mac hmacSha256 = Mac.getInstance(ALGORITHM);
            var secretKey = new SecretKeySpec(
                wpConfigProps.getMetaAppSecret()
                    .getBytes(StandardCharsets.UTF_8), ALGORITHM
            );

            hmacSha256.init(secretKey);

            byte[] calculatedHashBytes = hmacSha256.doFinal(bodyBytes);
            String calculatedHashHex = HexFormat.of()
                .formatHex(calculatedHashBytes);

            return MessageDigest.isEqual(
                calculatedHashHex.getBytes(StandardCharsets.UTF_8),
                signatureHash.getBytes(StandardCharsets.UTF_8)
            );

        } catch (Exception e) {
            return false;
        }
    }
}
