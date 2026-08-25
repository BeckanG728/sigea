package com.institucion.sigea.config.properties;

import org.springframework.boot.context.properties.ConfigurationProperties;

/**
 * secure debe ser {@code true} en producción (HTTPS). En desarrollo local sobre
 * http puede dejarse en {@code false}, de lo contrario el navegador descarta las
 * cookies.
 */
@ConfigurationProperties(prefix = "app.cookie")
public record CookieProperties(boolean secure) {
}
