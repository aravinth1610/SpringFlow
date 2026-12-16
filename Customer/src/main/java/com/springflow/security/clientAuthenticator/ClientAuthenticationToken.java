package com.springflow.security.clientAuthenticator;

import org.springframework.security.authentication.AbstractAuthenticationToken;
import org.springframework.security.core.GrantedAuthority;

import java.util.Collection;
import java.util.List;

public class ClientAuthenticationToken extends AbstractAuthenticationToken {

    private final String clientId;
    private String clientSecret;

    // Before authentication
    public ClientAuthenticationToken(String clientId, String clientSecret) {
        super(List.of());
        this.clientId = clientId;
        this.clientSecret = clientSecret;
        setAuthenticated(false);
    }

    // After successful authentication
    public ClientAuthenticationToken(String clientId, Collection<? extends GrantedAuthority> authorities) {

        super(authorities);
        this.clientId = clientId;
        this.clientSecret = null;
        super.setAuthenticated(true);
    }

    @Override
    public Object getCredentials() {
        return clientSecret;
    }

    @Override
    public Object getPrincipal() {
        return clientId;
    }

    @Override
    public void eraseCredentials() {
        super.eraseCredentials();
        this.clientSecret = null;
    }
}
