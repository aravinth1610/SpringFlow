package com.springflow.security.util;

import com.springflow.security.constant.SecurityConstant;
import com.springflow.security.entity.User;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import lombok.AllArgsConstructor;
import org.springframework.core.env.Environment;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Date;
import java.util.concurrent.TimeUnit;
import java.util.stream.Collectors;

@Component
@AllArgsConstructor
public class JWTUtil {

    private final Environment env;

    public String generateJwtToken(Authentication authentication, long expTime, String unit) {

        User user = (User) authentication.getPrincipal();

        Date issuedAt = new Date();
        Date expiration = calculateLifeSpan(expTime, unit);

        return Jwts.builder().issuer("Job Portal").subject(user.getId().toString())
                .claim("name", user.getName()).claim("email", user.getEmail())
                .claim("mobileNumber", user.getMobileNumber())
                .claim("roles", authentication.getAuthorities().stream().map(GrantedAuthority::getAuthority).collect(Collectors.joining(","))).issuedAt(issuedAt).expiration(expiration).signWith(getSigningKey()).compact();
    }

    // Generate access token
    public String generateJwtToken(String userName, long expTime, String unit) {
        return createToken(userName, "spring flow co", expTime, unit);
    }

    // Generate refresh token
    public String generateRefreshToken(String userName, long expTime, String unit) {
        return createToken(userName, "spring flow co", expTime, unit);
    }

    // Extract username from token subject
    public String getSubjectNameToken(String token) {
        return getClaimFromToken(token, Claims::getSubject);
    }

    // Extract expiration date
    public Date getExpirationDate(String token) {
        return getClaimFromToken(token, Claims::getExpiration);
    }

    private SecretKey getSigningKey() {
        String secret = env.getProperty(SecurityConstant.JWT_SECRET_KEY, SecurityConstant.JWT_SECRET_DEFAULT_VALUE);
        return Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8));
    }

    // Extract claims internally for standard JWT fields only
    private <T> T getClaimFromToken(String token, java.util.function.Function<Claims, T> claimsResolver) {
        Claims claims = getAllClaimsFromToken(token);
        return claimsResolver.apply(claims);
    }

    // Parse and verify JWT
    private Claims getAllClaimsFromToken(String token) {
        return Jwts.parser().verifyWith(getSigningKey()).build().parseSignedClaims(token).getPayload();
    }

    // Validate token against username
    public boolean isTokenValid(String token, String userName) {
        try {
            String username = getSubjectNameToken(token);

            return username.equals(userName) && !isTokenExpiredWithToken(token);

        } catch (Exception e) {
            return false;
        }
    }

    // Check token expiration using date
    public boolean isTokenExpiredWithDate(Date expirationDate) {
        return expirationDate == null || expirationDate.before(new Date());
    }

    // Check token expiration using token
    public boolean isTokenExpiredWithToken(String token) {
        try {
            return isTokenExpiredWithDate(getExpirationDate(token));
        } catch (Exception e) {
            return true;
        }
    }

    // Calculate token expiration
    public Date calculateLifeSpan(long time, String unit) {

        long timeInMillis;

        switch (unit.toLowerCase()) {

            case "days":
                timeInMillis = TimeUnit.DAYS.toMillis(time);
                break;

            case "hours":
                timeInMillis = TimeUnit.HOURS.toMillis(time);
                break;

            case "minutes":
                timeInMillis = TimeUnit.MINUTES.toMillis(time);
                break;

            case "seconds":
                timeInMillis = TimeUnit.SECONDS.toMillis(time);
                break;

            default:
                throw new IllegalArgumentException("Invalid time unit: " + unit);
        }

        return new Date(System.currentTimeMillis() + timeInMillis);
    }


    private String createToken(String subject, String issuer, long expTime, String unit) {

        var builder = Jwts.builder().issuer(issuer).subject(subject).issuedAt(new Date());

        if (expTime > 0 && unit != null && !unit.isBlank()) {
            builder.expiration(calculateLifeSpan(expTime, unit));
        }

        return builder.signWith(getSigningKey()).compact();
    }

    // Get JWT signing key
    private SecretKey getJwtVerifier() {
        return getSigningKey();
    }
}
