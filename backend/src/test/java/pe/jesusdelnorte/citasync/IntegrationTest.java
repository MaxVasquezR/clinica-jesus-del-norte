package pe.jesusdelnorte.citasync;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import org.springframework.boot.test.context.SpringBootTest;
import pe.jesusdelnorte.citasync.config.AsyncSyncConfiguration;
import pe.jesusdelnorte.citasync.config.EmbeddedSQL;

/**
 * Base composite annotation for integration tests.
 */
@Target(ElementType.TYPE)
@Retention(RetentionPolicy.RUNTIME)
@SpringBootTest(
    classes = { CitasyncApp.class, AsyncSyncConfiguration.class, pe.jesusdelnorte.citasync.config.JacksonHibernateConfiguration.class }
)
@EmbeddedSQL
public @interface IntegrationTest {}
