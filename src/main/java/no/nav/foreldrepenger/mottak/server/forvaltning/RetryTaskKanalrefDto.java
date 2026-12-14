package no.nav.foreldrepenger.mottak.server.forvaltning;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import no.nav.vedtak.sikkerhet.abac.AbacDataAttributter;
import no.nav.vedtak.sikkerhet.abac.AbacDto;

//@ApiModel(value = "Input til prosesstask før restart")
public class RetryTaskKanalrefDto implements AbacDto {

    @Schema // (value = "taskID")
    @NotNull
    @Valid
    @Min(0)
    @Max(Long.MAX_VALUE)
    private Long prosessTaskId;
    @Schema // (value = "suffix")
    @NotNull
    @Size(max = 8)
    @Pattern(regexp = "^[a-zA-ZæøåÆØÅ_\\-0-9]*$")
    private String retrySuffix;

    public RetryTaskKanalrefDto() { // NOSONAR Input-dto, ingen behov for initialisering
    }

    public RetryTaskKanalrefDto(Long prosessTaskId, String retrySuffix) {
        this.prosessTaskId = prosessTaskId;
        this.retrySuffix = retrySuffix;
    }

    public Long getProsessTaskId() {
        return prosessTaskId;
    }

    public void setProsessTaskId(Long prosessTaskId) {
        this.prosessTaskId = prosessTaskId;
    }

    public String getRetrySuffix() {
        return retrySuffix;
    }

    public void setRetrySuffix(String retrySuffix) {
        this.retrySuffix = retrySuffix;
    }

    @Override
    public AbacDataAttributter abacAttributter() {
        return AbacDataAttributter.opprett();
    }

}
