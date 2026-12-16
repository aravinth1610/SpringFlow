package com.springflow.security.Config.provider;

import com.springflow.security.clientAuthenticator.ClientAuthenticationToken;
import com.springflow.security.entity.ApiClient;
import com.springflow.security.repo.ApiClientRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class ClientAuthenticationProvider implements AuthenticationProvider {

    private final ApiClientRepo apiClientRepo;
    private final PasswordEncoder passwordEncoder;

    @Override
    public Authentication authenticate(Authentication authentication) throws AuthenticationException {

        String clientId = authentication.getName();

        String clientSecret = (String) authentication.getCredentials();

        // 1. Find API client
        ApiClient client = apiClientRepo.findByClientIdAndEnabledTrue(clientId).orElseThrow(() -> new BadCredentialsException("Invalid client credentials"));

        // 2. Validate client secret
        if (!passwordEncoder.matches(clientSecret, client.getClientSecret())) {

            throw new BadCredentialsException("Invalid client credentials");
        }

        // 3. Extract role from Role entity
        String roleName = client.getRole().getName();

        // 4. Create authorities
        List<SimpleGrantedAuthority> authorities = List.of(new SimpleGrantedAuthority(roleName));

        // 5. Create authenticated token
        ClientAuthenticationToken authenticated = new ClientAuthenticationToken(clientId, authorities);

        authenticated.setDetails(authentication.getDetails());

        return authenticated;
    }

    @Override
    public boolean supports(Class<?> authentication) {

        return ClientAuthenticationToken.class.isAssignableFrom(authentication);
    }
}
