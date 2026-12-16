package com.springflow.security.Config;


import com.springflow.security.filter.ClientAuthenticationFilter;
import com.springflow.security.filter.JwtTokenValidatorFilter;
import com.springflow.security.repo.UserRepo;
import com.springflow.security.util.JWTUtil;
import com.springflow.unicore.exceptionHandler.customeException.ForbiddenAccessDeniedHandler;
import com.springflow.unicore.exceptionHandler.customeException.UnauthorizedAuthenticationException;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.ProviderManager;
import org.springframework.security.authentication.password.CompromisedPasswordChecker;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.password.HaveIBeenPwnedRestApiPasswordChecker;
import org.springframework.security.web.authentication.www.BasicAuthenticationFilter;
import org.springframework.security.web.csrf.CookieCsrfTokenRepository;
import org.springframework.security.web.csrf.CsrfTokenRequestAttributeHandler;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;
import tools.jackson.databind.ObjectMapper;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;


@Configuration
@AllArgsConstructor
public class SecurityConfig {

    @Qualifier("publicPaths")
    private final List<String> PathConfig;

    private final JWTUtil jwtUtil;

    private final ObjectMapper objectMapper;

    private final UserRepo userRepo;

    private final DynamicAuthorizationManager dynamicAuthorizationManager;

    @Bean
    SecurityFilterChain defaultSecurityFilterChain(HttpSecurity http, AuthenticationManager authenticationManager) throws Exception {
        http.sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .csrf(csrfConfig -> csrfConfig.csrfTokenRepository(CookieCsrfTokenRepository.withHttpOnlyFalse()).csrfTokenRequestHandler(new CsrfTokenRequestAttributeHandler()))

                .cors(corsCustomizer -> corsCustomizer.configurationSource(corsConfig()))
                .authorizeHttpRequests(requests -> {
                    PathConfig.forEach(path -> requests.requestMatchers(path).permitAll());
                    requests.anyRequest().access(dynamicAuthorizationManager);
                })
                .addFilterBefore(new ClientAuthenticationFilter(authenticationManager, PathConfig, jwtUtil), BasicAuthenticationFilter.class)
                .addFilterBefore(new JwtTokenValidatorFilter(PathConfig, jwtUtil, userRepo), BasicAuthenticationFilter.class).formLogin(AbstractHttpConfigurer::disable).httpBasic(AbstractHttpConfigurer::disable)
				.exceptionHandling(exception -> exception.accessDeniedHandler(new ForbiddenAccessDeniedHandler(objectMapper))
                .authenticationEntryPoint(new UnauthorizedAuthenticationException(objectMapper)));
        return http.build();
    }

    @Bean
    public AuthenticationManager authenticationManager(List<AuthenticationProvider> authenticationProviders) {
        return new ProviderManager(authenticationProviders);
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public CompromisedPasswordChecker compromisedPasswordChecker() {
        return new HaveIBeenPwnedRestApiPasswordChecker();
    }

    @Bean
    public CorsConfigurationSource corsConfig() {

        //        config.setAllowedHeaders(Arrays.asList(
//                "Authorization",         // for JWT or Basic Auth
//                "Content-Type",          // for POST, PUT, PATCH body format
//                "Accept",                // to define accepted response types
//                "X-Requested-With",      // often used in AJAX requests
//                "Origin",                // indicates origin of the request
//                "X-CSRF-Token"           // if CSRF tokens are in use
//        ));
//		  config.setExposedHeaders(Arrays.asList("Authorization"));
//        config.setExposedHeaders(Arrays.asList(
//                "Authorization",         // if you send JWT in response
//                "Content-Disposition",   // for file downloads (PDF, audio, video, etc.)
//                "Content-Type",          // e.g., application/json, video/mp4
//                "X-Request-ID"           // if you use trace IDs or correlation IDs
//        ));


        CorsConfiguration config = new CorsConfiguration();
        config.setAllowedOrigins(Arrays.asList("http://localhost:4200")); // Allow only your frontend
        config.setAllowedMethods(Collections.singletonList("GET , POST, PUT, DELETE, OPTIONS"));
        config.setAllowedHeaders(List.of("*")); // Allow all headers
        config.setExposedHeaders(Collections.singletonList("*")); // Expose headers if using JWT/Auth tokens
        config.setAllowCredentials(true); // Allow cookies or authentication headers
        config.setMaxAge(3600L);  // Cache CORS preflight response for 1 hour

        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/**", config);
        return source;
    }

}
