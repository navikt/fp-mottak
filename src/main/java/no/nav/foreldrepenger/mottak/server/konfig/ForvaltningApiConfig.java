package no.nav.foreldrepenger.mottak.server.konfig;

import java.util.HashSet;
import java.util.Set;

import io.swagger.v3.rest.integration.resources.OpenApiResource;
import jakarta.ws.rs.ApplicationPath;
import jakarta.ws.rs.core.Application;
import no.nav.foreldrepenger.konfig.Environment;
import no.nav.foreldrepenger.mottak.server.forvaltning.ForvaltningRestTjeneste;
import no.nav.vedtak.felles.prosesstask.rest.ProsessTaskRestTjeneste;
import no.nav.vedtak.openapi.OpenApiUtils;
import no.nav.vedtak.server.rest.AuthenticationFilter;
import no.nav.vedtak.server.rest.ForvaltningAuthorizationFilter;
import no.nav.vedtak.server.rest.FpRestJacksonFeature;

@ApplicationPath(ForvaltningApiConfig.API_URI)
public class ForvaltningApiConfig extends Application {
    public static final String API_URI = "/forvaltning/api";

    private static final Environment ENV = Environment.current();

    public ForvaltningApiConfig() {
        registerOpenApi();
    }

    @Override
    public Set<Class<?>> getClasses() {
        var classes = new HashSet<Class<?>>(getForvaltningKlasser());
        classes.add(AuthenticationFilter.class);
        classes.add(FpRestJacksonFeature.class);
        classes.add(ForvaltningAuthorizationFilter.class); // Autorisering – drift
        classes.add(OpenApiResource.class);
        return Set.copyOf(classes);
    }

    public static Set<Class<?>> getForvaltningKlasser() {
        return Set.of(ProsessTaskRestTjeneste.class, ForvaltningRestTjeneste.class);
    }

    private void registerOpenApi() {
        OpenApiUtils.setupOpenApi("Fpmottak - mottak av dokumenter via kafka og journalføringsoppgaver",
            ENV.getProperty("context.path", "/fpmottak"), getForvaltningKlasser(), this);
    }
}
