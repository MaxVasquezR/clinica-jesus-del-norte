package pe.jesusdelnorte.citasync.security;

import static pe.jesusdelnorte.citasync.security.SecurityUtils.AUTHORITIES_CLAIM;
import static pe.jesusdelnorte.citasync.security.SecurityUtils.JWT_ALGORITHM;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.Base64;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.oauth2.jwt.JwsHeader;
import org.springframework.security.oauth2.jwt.JwtClaimsSet;
import org.springframework.security.oauth2.jwt.JwtEncoder;
import org.springframework.security.oauth2.jwt.JwtEncoderParameters;
import org.springframework.stereotype.Component;
import pe.jesusdelnorte.citasync.domain.Usuario;

/**
 * Emite el access token (JWT firmado con la clave de JHipster) y los refresh tokens.
 * Del refresh token solo se guarda su hash SHA-256 en Usuario.refreshTokenHash.
 */
@Component
public class GeneradorTokens {

    public static final int DIAS_REFRESH = 7;

    private final SecureRandom aleatorio = new SecureRandom();
    private final JwtEncoder jwtEncoder;

    @Value("${jhipster.security.authentication.jwt.token-validity-in-seconds:1800}")
    private long segundosValidez;

    public GeneradorTokens(JwtEncoder jwtEncoder) {
        this.jwtEncoder = jwtEncoder;
    }

    public record TokenEmitido(String token, Instant expira) {}

    public TokenEmitido accessToken(Usuario usuario) {
        Instant ahora = Instant.now();
        Instant expira = ahora.plus(segundosValidez, ChronoUnit.SECONDS);
        JwtClaimsSet claims = JwtClaimsSet.builder()
            .issuedAt(ahora)
            .expiresAt(expira)
            .subject(usuario.getUsername())
            .claim(AUTHORITIES_CLAIM, AuthoritiesConstants.PREFIJO_ROL + usuario.getRol().getNombre().name())
            .claim("uid", usuario.getId())
            .build();
        String token = jwtEncoder.encode(JwtEncoderParameters.from(JwsHeader.with(JWT_ALGORITHM).build(), claims)).getTokenValue();
        return new TokenEmitido(token, expira);
    }

    public String refreshToken() {
        byte[] bytes = new byte[32];
        aleatorio.nextBytes(bytes);
        return Base64.getEncoder().encodeToString(bytes);
    }

    public String hash(String refreshToken) {
        try {
            byte[] digest = MessageDigest.getInstance("SHA-256").digest(refreshToken.getBytes(StandardCharsets.UTF_8));
            return Base64.getEncoder().encodeToString(digest);
        } catch (NoSuchAlgorithmException e) {
            throw new IllegalStateException("SHA-256 no está disponible", e);
        }
    }
}
