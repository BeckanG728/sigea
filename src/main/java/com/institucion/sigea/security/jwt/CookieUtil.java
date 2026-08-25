package com.institucion.sigea.security.jwt;

import com.institucion.sigea.config.properties.CookieProperties;
import com.institucion.sigea.config.properties.JwtProperties;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseCookie;
import org.springframework.stereotype.Component;

import java.time.Duration;

/**
 * Construye las cookies HttpOnly de access/refresh token. El path del refresh
 * token se restringe a /auth/refresh para que el navegador no lo envíe en
 * cada petición (reduce superficie de exposición del token de larga duración).
 */
@Component
@RequiredArgsConstructor
public class CookieUtil {

    public static final String ACCESS_TOKEN_COOKIE = "access_token";
    public static final String REFRESH_TOKEN_COOKIE = "refresh_token";

    private static final String ACCESS_TOKEN_PATH = "/api";
    private static final String REFRESH_TOKEN_PATH = "/api/auth/refresh";

    private final JwtProperties jwtProperties;
    private final CookieProperties cookieProperties;

    public ResponseCookie buildAccessTokenCookie(String token) {
        return baseCookie(ACCESS_TOKEN_COOKIE, token, ACCESS_TOKEN_PATH)
                .maxAge(Duration.ofMillis(jwtProperties.expiration()))
                .build();
    }

    public ResponseCookie buildRefreshTokenCookie(String token) {
        return baseCookie(REFRESH_TOKEN_COOKIE, token, REFRESH_TOKEN_PATH)
                .maxAge(Duration.ofMillis(jwtProperties.refreshExpiration()))
                .build();
    }

    public ResponseCookie clearAccessTokenCookie() {
        return baseCookie(ACCESS_TOKEN_COOKIE, "", ACCESS_TOKEN_PATH)
                .maxAge(0)
                .build();
    }

    public ResponseCookie clearRefreshTokenCookie() {
        return baseCookie(REFRESH_TOKEN_COOKIE, "", REFRESH_TOKEN_PATH)
                .maxAge(0)
                .build();
    }

    private ResponseCookie.ResponseCookieBuilder baseCookie(String name, String value, String path) {
        return ResponseCookie.from(name, value)
                .httpOnly(true)
                .secure(cookieProperties.secure())
                .sameSite("Strict")
                .path(path);
    }
}
