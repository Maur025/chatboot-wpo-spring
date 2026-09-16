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
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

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
        CachedBodyHttpServletRequest cachedRequest = getCachedRequest(request, response);

        if (cachedRequest == null) {
            return;
        }

        String signatureHeader = cachedRequest.getHeader(SIGNATURE_HEADER_NAME);

        if (signatureHeader == null || !signatureHeader.startsWith("sha256=")) {
            rejectRequest(response, HttpStatus.BAD_REQUEST, "Missing or invalid signature header");
            return;
        }

        byte[] bodyBytes = cachedRequest.getCachedBody();

        String signatureHash = signatureHeader.substring(7);

        if (!isValidSignature(bodyBytes, signatureHash)) {
            rejectRequest(response, HttpStatus.UNAUTHORIZED, "Invalid signature");
            return;
        }

        filterChain.doFilter(cachedRequest, response);
    }

    private CachedBodyHttpServletRequest getCachedRequest(HttpServletRequest request,
        HttpServletResponse response) throws IOException
    {
        try {
            return new CachedBodyHttpServletRequest(request, CACHE_LIMIT);
        } catch (IOException e) {
            rejectRequest(
                response, HttpStatus.CONTENT_TOO_LARGE, "Content exceeds maximun allowed size");
            return null;
        }
    }

    private void rejectRequest(HttpServletResponse response, HttpStatus status, String message)
        throws IOException
    {
        response.setStatus(status.value());
        response.setContentType(MediaType.APPLICATION_JSON_VALUE);
        response.getWriter()
            .write("{\"error\": \"" + message + "\"}");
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
