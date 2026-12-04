package pe.jesusdelnorte.citasync.config;

import static org.springframework.security.config.Customizer.withDefaults;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.env.Environment;
import org.springframework.core.env.Profiles;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import pe.jesusdelnorte.citasync.security.*;
import pe.jesusdelnorte.citasync.web.rest.clinica.RespuestaJson;
import tech.jhipster.config.JHipsterConstants;

@Configuration
@EnableMethodSecurity(securedEnabled = true)
public class SecurityConfiguration {

    private static final String SIN_SESION = "Debe iniciar sesión: envíe el token en la cabecera Authorization: Bearer {token}.";
    private static final String SIN_PERMISO = "Su rol no tiene permiso para esta operación.";

    private final Environment env;
    private final SesionActivaJwtConverter sesionActivaJwtConverter;
    private final RespuestaJson respuestaJson;

    public SecurityConfiguration(Environment env, SesionActivaJwtConverter sesionActivaJwtConverter, RespuestaJson respuestaJson) {
        this.env = env;
        this.sesionActivaJwtConverter = sesionActivaJwtConverter;
        this.respuestaJson = respuestaJson;
    }

    /** Las contraseñas de la tabla usuario se guardan con BCrypt. */
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) {
        http.cors(withDefaults())
            .csrf(csrf -> csrf.disable())
            .authorizeHttpRequests(authz ->
                // prettier-ignore
                authz
                    .requestMatchers(HttpMethod.POST, "/api/auth/login", "/api/auth/refresh").permitAll()
                    .requestMatchers(HttpMethod.POST, "/api/authenticate").permitAll()
                    .requestMatchers(HttpMethod.GET, "/api/authenticate").permitAll()
                    .requestMatchers("/api/admin/**").hasAuthority(AuthoritiesConstants.ADMIN)
                    .requestMatchers("/api/**").authenticated()
                    .requestMatchers("/v3/api-docs/**", "/swagger-ui/**", "/swagger-ui.html").permitAll()
                    .requestMatchers("/management/health").permitAll()
                    .requestMatchers("/management/health/**").permitAll()
                    .requestMatchers("/management/info").permitAll()
                    .requestMatchers("/management/prometheus").permitAll()
                    .requestMatchers("/management/**").hasAuthority(AuthoritiesConstants.ADMIN)
            )
            .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
            // Sin token, con un token inválido o de una sesión que ya no está vigente: 401 con el formato de la API.
            .exceptionHandling(exceptions ->
                exceptions
                    .authenticationEntryPoint((request, response, ex) ->
                        respuestaJson.escribir(response, HttpStatus.UNAUTHORIZED, SIN_SESION)
                    )
                    .accessDeniedHandler((request, response, ex) -> respuestaJson.escribir(response, HttpStatus.FORBIDDEN, SIN_PERMISO))
            )
            .oauth2ResourceServer(oauth2 ->
                oauth2
                    .jwt(jwt -> jwt.jwtAuthenticationConverter(sesionActivaJwtConverter))
                    .authenticationEntryPoint((request, response, ex) ->
                        respuestaJson.escribir(response, HttpStatus.UNAUTHORIZED, SIN_SESION)
                    )
            );
        if (env.acceptsProfiles(Profiles.of(JHipsterConstants.SPRING_PROFILE_DEVELOPMENT))) {
            // La consola H2 se abre en un frame: se permite solo desde el mismo origen.
            http.authorizeHttpRequests(authz -> authz.requestMatchers("/h2-console/**").permitAll()).headers(headers ->
                headers.frameOptions(frame -> frame.sameOrigin())
            );
        }
        return http.build();
    }
}
