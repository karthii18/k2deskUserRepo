package com.ideaux.kdesk.user_service.configuration;

import feign.FeignException;
import feign.Response;
import feign.codec.ErrorDecoder;
import io.micrometer.core.instrument.util.IOUtils;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.io.IOException;
import java.nio.charset.StandardCharsets;

@Slf4j
@Configuration
public class FeignConfig {
    @Bean
    public ErrorDecoder errorDecoder() {
        return new ErrorDecoder() {
            @Override
            public Exception decode(String methodKey, Response response) {
                try {
                    // Read response body
                    String responseBody = IOUtils.toString(response.body().asInputStream(), StandardCharsets.UTF_8);
                    log.error("Error Response: {}", responseBody);

                    // Return the original error
                    return new FeignException.BadRequest(response.reason(), response.request(),
                            response.body() != null ? response.body().asInputStream().readAllBytes() : null, null);
                } catch (IOException e) {
                    return new Exception("Failed to process error response", e);
                }
            }
        };
    }
}
