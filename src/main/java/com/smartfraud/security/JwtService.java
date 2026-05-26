package com.smartfraud.security;

import com.smartfraud.model.Role;
import com.smartfraud.model.Usuario;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import java.nio.charset.StandardCharsets;
import java.util.Date;
import javax.crypto.SecretKey;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class JwtService {
    @Value("${jwt.secret}")
    private String secret;

    @Value("${jwt.expiration-ms}")
    private long accessExpirationMs;

    @Value("${jwt.refresh-expiration-ms}")
    private long refreshExpirationMs;

    private SecretKey getKey() {
        return Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8));
    }

    public String generarAccessToken(Usuario usuario) {
        return Jwts.builder()
                .setSubject(usuario.getUsername())
                .claim("rol", usuario.getRole().name())
                .claim("tipo", "access")
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + accessExpirationMs))
                .signWith(getKey(), SignatureAlgorithm.HS256)
                .compact();
    }

    public String generarRefreshToken(Usuario usuario) {
        return Jwts.builder()
                .setSubject(usuario.getUsername())
                .claim("tipo", "refresh")
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + refreshExpirationMs))
                .signWith(getKey(), SignatureAlgorithm.HS256)
                .compact();
    }

    public boolean esAccessTokenValido(String token) {
        Claims claims = obtenerClaims(token);
        if (claims == null) {
            return false;
        }
        return "access".equals(claims.get("tipo"));
    }

    public boolean esRefreshTokenValido(String token) {
        Claims claims = obtenerClaims(token);
        if (claims == null) {
            return false;
        }
        return "refresh".equals(claims.get("tipo"));
    }

    public String obtenerUsuario(String token) {
        Claims claims = obtenerClaims(token);
        return claims == null ? null : claims.getSubject();
    }

    public Role obtenerRol(String token) {
        Claims claims = obtenerClaims(token);
        if (claims == null) {
            return null;
        }
        Object rol = claims.get("rol");
        return rol == null ? null : Role.valueOf(rol.toString());
    }

    private Claims obtenerClaims(String token) {
        try {
            return Jwts.parserBuilder()
                    .setSigningKey(getKey())
                    .build()
                    .parseClaimsJws(token)
                    .getBody();
        } catch (JwtException | IllegalArgumentException e) {
            return null;
        }
    }
}
