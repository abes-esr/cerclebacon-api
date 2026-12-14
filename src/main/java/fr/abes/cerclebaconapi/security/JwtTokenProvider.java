package fr.abes.cerclebaconapi.security;

import fr.abes.cerclebaconapi.config.JwtProperties;
import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;
import jakarta.annotation.PostConstruct;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Calendar;
import java.util.Collections;
import java.util.Date;

@Component
@Slf4j
@RequiredArgsConstructor
public class JwtTokenProvider {
    private final JwtProperties jwtProperties;
    private SecretKey key;

    @PostConstruct
    public void init() {
        this.key = Keys.hmacShaKeyFor(jwtProperties.secret().getBytes(StandardCharsets.UTF_8));
    }

    public String generateToken(User u) {

        Date now = Calendar.getInstance().getTime();
        Date expiryDate = new Date(now.getTime() + jwtProperties.expirationInMs());

        return Jwts.builder()
                .subject(u.getUserKey())// USER_KEY de la base
                .issuedAt(new Date())
                .expiration(expiryDate)
                .claim("userNum", u.getUserNum())
                .claim("iln", u.getIln())
                .claim("library", u.getLibrary())
                .claim("rcr", u.getLibRcr())
                .claim("loginAllowed", u.getLoginAllowed())
                .claim("role", u.getRole())
                .claim("shortName", u.getShortName())
                .claim("userGroup", u.getUserGroup())
                .signWith(key)
                .compact();
    }

    public boolean validateToken(String authToken) {
        try {
            Jwts.parser().verifyWith(key).build().parseSignedClaims(authToken);
            return true;
        } catch (JwtException | IllegalArgumentException ex) {
            log.error("JWT validation error: {}", ex.getMessage());
        }
        return false;
    }

    public String getJwtFromRequest(HttpServletRequest request) {
        String bearerToken = request.getHeader("Authorization");
        if (StringUtils.hasText(bearerToken) && bearerToken.startsWith("Bearer ")) {
            return bearerToken.substring(7);
        }
        return null;
    }

    public User getUtilisateurFromJwt(String token) {
        Claims claims = Jwts.parser()
                .verifyWith(key)
                .build()
                .parseSignedClaims(token)
                .getPayload();

        User u = new User();
        u.setUserNum(claims.get("userNum").toString());
        u.setIln(claims.get("iln").toString());
        u.setLibrary(claims.get("library").toString());
        u.setLibRcr(claims.get("rcr").toString());
        u.setLoginAllowed(claims.get("loginAllowed").toString());
        u.setRole(claims.get("role").toString());
        u.setShortName(claims.get("shortName").toString());
        u.setUserGroup(claims.get("userGroup").toString());
        u.setAuthorities(Collections.singleton(new SimpleGrantedAuthority(u.getRole())));
        return u;
    }
}
