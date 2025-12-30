package com.example.fileupload.config;

import org.apache.coyote.http11.AbstractHttp11Protocol;
import org.springframework.boot.web.embedded.tomcat.TomcatServletWebServerFactory;
import org.springframework.boot.web.server.WebServerFactoryCustomizer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Tomcat configuration to prevent connection reset on large file uploads.
 *
 * By default, when a file exceeds the maximum size, Tomcat resets the connection
 * before Spring can handle the exception. This configuration prevents that behavior
 * by setting maxSwallowSize to -1 (unlimited).
 */
@Configuration
public class TomcatConfig {

    /**
     * Customize Tomcat to handle large file uploads gracefully.
     *
     * This prevents the "connection reset" error when uploading files
     * that exceed the configured maximum size, allowing the exception
     * handler to display a proper error message.
     */
    @Bean
    public WebServerFactoryCustomizer<TomcatServletWebServerFactory> tomcatCustomizer() {
        return factory -> factory.addConnectorCustomizers(connector -> {
            if (connector.getProtocolHandler() instanceof AbstractHttp11Protocol<?> protocol) {
                // Set to -1 to disable the size limit for swallowing request body
                // This allows Spring to handle the exception properly
                protocol.setMaxSwallowSize(-1);
            }
        });
    }
}
