package no.nav.foreldrepenger.mottak.server.forvaltning;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import no.nav.foreldrepenger.kontrakter.fordel.JournalpostIdDto;
import no.nav.foreldrepenger.kontrakter.fordel.SaksnummerDto;
import no.nav.vedtak.sikkerhet.abac.AbacDataAttributter;
import no.nav.vedtak.sikkerhet.abac.AbacDto;

//@ApiModel(value = "Input til prosesstask før submit VL")
public class SubmitJfortIMDto implements AbacDto {

    @Schema // (value = "taskID")
    @NotNull
    @Valid
    @Min(0) @Max(Long.MAX_VALUE)
    private Long prosessTaskId;

    @Schema // (value = "saksnummer")
    @NotNull
    @Valid
    private SaksnummerDto saksnummerDto;

    @Schema // (value = "journalpostID")
    @NotNull
    @Valid
    private JournalpostIdDto journalpostIdDto;

    public SubmitJfortIMDto() { // NOSONAR Input-dto, ingen behov for initialisering
        // for Jackson
    }

    public SubmitJfortIMDto(Long prosessTaskId, SaksnummerDto saksnummerDto, JournalpostIdDto journalpostIdDto) {
        this.prosessTaskId = prosessTaskId;
        this.saksnummerDto = saksnummerDto;
        this.journalpostIdDto = journalpostIdDto;
    }

    public Long getProsessTaskId() {
        return prosessTaskId;
    }

    public void setProsessTaskId(Long prosessTaskId) {
        this.prosessTaskId = prosessTaskId;
    }

    public SaksnummerDto getSaksnummerDto() {
        return saksnummerDto;
    }

    public void setSaksnummerDto(SaksnummerDto saksnummerDto) {
        this.saksnummerDto = saksnummerDto;
    }

    public JournalpostIdDto getJournalpostIdDto() {
        return journalpostIdDto;
    }

    public void setJournalpostIdDto(JournalpostIdDto journalpostIdDto) {
        this.journalpostIdDto = journalpostIdDto;
    }

    @Override
    public AbacDataAttributter abacAttributter() {
        return AbacDataAttributter.opprett();

    }

}
