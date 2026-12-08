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
import org.springframework.security.config.annotation.web.configurers.HeadersConfigurer.FrameOptionsConfig;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.www.BasicAuthenticationFilter;
import org.springframework.security.web.header.writers.ReferrerPolicyHeaderWriter;
import pe.jesusdelnorte.citasync.security.*;
import pe.jesusdelnorte.citasync.web.filter.SpaWebFilter;
import pe.jesusdelnorte.citasync.web.rest.clinica.RespuestaJson;
import tech.jhipster.config.JHipsterConstants;
import tech.jhipster.config.JHipsterProperties;

@Configuration
@EnableMethodSecurity(securedEnabled = true)
public class SecurityConfiguration {

    private static final String SIN_SESION = "Debe iniciar sesión: envíe el token en la cabecera Authorization: Bearer {token}.";
    private static final String SIN_PERMISO = "Su rol no tiene permiso para esta operación.";

    private final Environment env;
    private final JHipsterProperties jHipsterProperties;
    private final SesionActivaJwtConverter sesionActivaJwtConverter;
    private final RespuestaJson respuestaJson;

    public SecurityConfiguration(
        Environment env,
        JHipsterProperties jHipsterProperties,
        SesionActivaJwtConverter sesionActivaJwtConverter,
        RespuestaJson respuestaJson
    ) {
        this.env = env;
        this.jHipsterProperties = jHipsterProperties;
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
            // Las rutas de la interfaz Angular de JHipster (/, /login, /aseguradora...) se sirven con index.html.
            .addFilterAfter(new SpaWebFilter(), BasicAuthenticationFilter.class)
            .headers(headers ->
                headers
                    .contentSecurityPolicy(csp -> csp.policyDirectives(jHipsterProperties.getSecurity().getContentSecurityPolicy()))
                    .frameOptions(FrameOptionsConfig::sameOrigin)
                    .referrerPolicy(referrer -> referrer.policy(ReferrerPolicyHeaderWriter.ReferrerPolicy.STRICT_ORIGIN_WHEN_CROSS_ORIGIN))
                    .permissionsPolicyHeader(permissions ->
                        permissions.policy(
                            "camera=(), fullscreen=(self), geolocation=(), gyroscope=(), magnetometer=(), microphone=(), midi=(), payment=(), sync-xhr=()"
                        )
                    )
            )
            .authorizeHttpRequests(authz ->
                // prettier-ignore
                authz
                    .requestMatchers("/index.html", "/*.js", "/*.txt", "/*.json", "/*.map", "/*.css").permitAll()
                    .requestMatchers("/*.ico", "/*.png", "/*.svg", "/*.webapp").permitAll()
                    .requestMatchers("/content/**", "/i18n/**", "/resources/**").permitAll()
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
            // La consola H2 se abre en un frame; los frames ya están permitidos solo desde el mismo origen.
            http.authorizeHttpRequests(authz -> authz.requestMatchers("/h2-console/**").permitAll());
        }
        return http.build();
    }
}
