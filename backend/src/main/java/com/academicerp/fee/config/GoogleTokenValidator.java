package com.academicerp.fee.config;

import java.util.List;
import org.springframework.security.oauth2.core.OAuth2Error;
import org.springframework.security.oauth2.core.OAuth2TokenValidator;
import org.springframework.security.oauth2.core.OAuth2TokenValidatorResult;
import org.springframework.security.oauth2.jwt.Jwt;

/** Checks that a token was issued by Google, for our application, with a verified email. */
public class GoogleTokenValidator implements OAuth2TokenValidator<Jwt> {

    private final String clientId;

    public GoogleTokenValidator(String clientId) {
        this.clientId = clientId;
    }

    @Override
    public OAuth2TokenValidatorResult validate(Jwt token) {
        String issuer = token.getClaimAsString("iss");
        boolean fromGoogle = "https://accounts.google.com".equals(issuer)
                || "accounts.google.com".equals(issuer);
        List<String> audience = token.getAudience();
        boolean forThisApp = audience != null && audience.contains(clientId);
        boolean verified = Boolean.TRUE.equals(token.getClaimAsBoolean("email_verified"))
                && token.getClaimAsString("email") != null;

        if (fromGoogle && forThisApp && verified) {
            return OAuth2TokenValidatorResult.success();
        }
        return OAuth2TokenValidatorResult.failure(
                new OAuth2Error("invalid_token", "Not a valid Google sign-in token.", null));
    }
}
