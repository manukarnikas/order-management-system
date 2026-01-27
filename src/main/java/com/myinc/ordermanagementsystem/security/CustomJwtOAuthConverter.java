package com.myinc.ordermanagementsystem.security;

import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.core.convert.converter.Converter;
import org.springframework.security.authentication.AbstractAuthenticationToken;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class CustomJwtOAuthConverter implements Converter<Jwt, AbstractAuthenticationToken> {

    // add google client id
    private static final String GOOGLE_CLIENT_ID = "ADD_GOOGLE_CLIENT_ID";

    @Override
    public AbstractAuthenticationToken convert(Jwt jwt) {

        // 1. Validate issuer (extra safety)
        String issuer = jwt.getIssuer().toString();
        if (!"https://accounts.google.com".equals(issuer)) {
            throw new RuntimeException("Invalid token issuer: " + issuer);
        }

        // 2. Validate audience (client ID)
        if (jwt.getAudience() == null || jwt.getAudience().isEmpty()
                || !jwt.getAudience().contains(GOOGLE_CLIENT_ID)) {
            throw new RuntimeException("Invalid token audience");
        }

        // 3. Extract user email
        String email = jwt.getClaim("email");

        if (email == null || email.isBlank()) {
            throw new RuntimeException("Email not found in token");
        }

        // 4. Assign default role
        List<GrantedAuthority> authorities =
                List.of(new SimpleGrantedAuthority("ROLE_USER"));

        // 5. Build Authentication object
        return new UsernamePasswordAuthenticationToken(email, null, authorities);
    }
}


