package com.academicerp.fee.config;

import org.springframework.security.core.AuthenticationException;

/** The role of a signed-in user could not be read, because the database is not reachable. */
public class UserLookupFailedException extends AuthenticationException {
    public UserLookupFailedException(Throwable cause) {
        super("User lookup failed", cause);
    }
}
