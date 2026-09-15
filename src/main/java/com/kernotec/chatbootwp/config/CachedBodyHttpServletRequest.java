package com.kernotec.chatbootwp.config;

import jakarta.servlet.ReadListener;
import jakarta.servlet.ServletInputStream;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletRequestWrapper;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import lombok.Getter;
import org.springframework.web.server.ContentTooLargeException;

@Getter
public class CachedBodyHttpServletRequest extends HttpServletRequestWrapper {

    private final byte[] cachedBody;

    /**
     * Constructs a request object wrapping the given request.
     *
     * @param request The request to wrap
     * @throws IllegalArgumentException if the request is null
     */
    public CachedBodyHttpServletRequest(HttpServletRequest request, int maxBytes)
        throws IOException, ContentTooLargeException
    {
        super(request);

        int contentLength = request.getContentLength();

        if (contentLength > maxBytes) {
            throw new ContentTooLargeException(new Exception("Request payload is too large"));
        }

        ByteArrayOutputStream buffer = new ByteArrayOutputStream();
        InputStream inputStream = request.getInputStream();
        byte[] bufferData = new byte[4096];

        int bytesRead;
        int totalBytesRead = 0;

        while ((bytesRead = inputStream.read(bufferData, 0, bufferData.length)) != -1) {
            totalBytesRead += bytesRead;

            if (totalBytesRead > maxBytes) {
                throw new ContentTooLargeException(new Exception("Request payload is too large"));
            }

            buffer.write(bufferData, 0, bytesRead);
        }

        this.cachedBody = buffer.toByteArray();
    }

    @Override
    public ServletInputStream getInputStream() {
        return new CachedBodyInputStream(this.cachedBody);
    }

    @Override
    public BufferedReader getReader() {
        return new BufferedReader(new InputStreamReader(
            new ByteArrayInputStream(this.cachedBody),
            StandardCharsets.UTF_8
        ));
    }

    private static class CachedBodyInputStream extends ServletInputStream {

        private final ByteArrayInputStream buffer;

        public CachedBodyInputStream(byte[] contents) {
            this.buffer = new ByteArrayInputStream(contents);
        }

        @Override
        public boolean isFinished() {
            return buffer.available() == 0;
        }

        @Override
        public boolean isReady() {
            return true;
        }

        @Override
        public void setReadListener(ReadListener readListener) {
            throw new UnsupportedOperationException();
        }

        @Override
        public int read() {
            return buffer.read();
        }

        @Override
        public int read(byte[] b, int off, int len) {
            return buffer.read(b, off, len);
        }
    }
}
