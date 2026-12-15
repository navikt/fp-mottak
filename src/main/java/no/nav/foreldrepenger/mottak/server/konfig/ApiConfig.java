package no.nav.foreldrepenger.mottak.server.konfig;

import java.util.HashSet;
import java.util.Set;

import jakarta.ws.rs.ApplicationPath;
import jakarta.ws.rs.core.Application;
import no.nav.foreldrepenger.mottak.journalføring.api.FerdigstillJournalføringRestTjeneste;
import no.nav.foreldrepenger.mottak.journalføring.api.JournalføringRestTjeneste;
import no.nav.vedtak.server.rest.AuthenticationFilter;
import no.nav.vedtak.server.rest.FpRestJacksonFeature;

@ApplicationPath(ApiConfig.API_URI)
public class ApiConfig extends Application {

    public static final String API_URI = "/api";

    @Override
    public Set<Class<?>> getClasses() {
        var classes = new HashSet<>(getApplicationClasses());
        classes.add(AuthenticationFilter.class);
        classes.add(FpRestJacksonFeature.class);
        return Set.copyOf(classes);
    }

    static Set<Class<?>> getApplicationClasses() {
        return Set.of(
            FerdigstillJournalføringRestTjeneste.class,
            JournalføringRestTjeneste.class
        );
    }
}
