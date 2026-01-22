package fr.rourou.tierlistcleanarchi.infrastructure.security;

import fr.rourou.tierlistcleanarchi.domain.auth.User;
import fr.rourou.tierlistcleanarchi.domain.auth.port.spi.TokenProvider;
import io.jsonwebtoken.Claims;
import org.springframework.stereotype.Component;

import io.jsonwebtoken.Jwts;

import javax.crypto.SecretKey;
import java.security.Key;
import java.util.Date;
import java.util.Map;
import java.util.stream.Collectors;

@Component
public class JwtProviderAdapter implements TokenProvider {
    private final Key key = Jwts.SIG.HS256.key().build();

    public String generateToken(User user) {
        return Jwts.builder()
                .subject(user.getUsername())
                .issuer("tierlist")
                .issuedAt(new Date())
                .expiration(new Date(System.currentTimeMillis() + 3600000)) // 1h
                .claim("role", user.getRole().toString())
                .claim("id", user.getId())
                .signWith(key)
                .compact();
    }

    public Map<String, String> getValues(String jwt) {
        return Jwts.parser()
                .verifyWith((SecretKey) key)
                .build()
                .parseSignedClaims(jwt)
                .getPayload()
                .entrySet()
                .stream()
                .collect(Collectors.toMap(
                        Map.Entry::getKey,
                        entry -> entry.getValue().toString()
                ));
    }
}
