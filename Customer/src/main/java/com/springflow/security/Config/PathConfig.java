package com.springflow.security.Config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Configuration
public class PathConfig {

    @Bean
    public List<String> publicPaths() {
        List<String> paths = new ArrayList<>();

        paths.addAll(Arrays.asList(swaggerPublicPath()));
        paths.addAll(Arrays.asList(apiPublicPath()));

        return paths;
    }

    private String[] swaggerPublicPath() {
        return new String[]{
                "/swagger-ui/**",
                "/swagger-ui.html",
                "/v3/api-docs/**",
                "/v3/api-docs",
                "/api/swagger",
                "/webjars/**"
        };
    }

    private String[] apiPublicPath() {
        return new String[]{
                "/auth/**",
                "/security",
                "/security/csrf-token",
                "/security/encpy",
                "/security/register",
                "/springflow/actuator/**"
        };
    }
}
