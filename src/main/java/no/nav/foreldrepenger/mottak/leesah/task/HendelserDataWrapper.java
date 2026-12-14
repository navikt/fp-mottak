package no.nav.foreldrepenger.mottak.leesah.task;

import java.time.LocalDateTime;
import java.util.Optional;
import java.util.Properties;

import no.nav.vedtak.felles.prosesstask.api.ProsessTaskData;
import no.nav.vedtak.felles.prosesstask.api.TaskType;

public class HendelserDataWrapper {

    public static final String HENDELSE_ID = "hendelse.id";
    public static final String HENDELSE_TYPE = "hendelse.type";

    private final ProsessTaskData prosessTaskData;

    public HendelserDataWrapper(ProsessTaskData prosessTaskData) {
        this.prosessTaskData = prosessTaskData;
    }

    public ProsessTaskData getProsessTaskData() {
        return prosessTaskData;
    }

    public HendelserDataWrapper nesteSteg(TaskType steg) {
        ProsessTaskData nesteStegProsessTaskData = ProsessTaskData.forTaskType(steg);
        nesteStegProsessTaskData.setSammeGruppeNesteSekvens(this.getProsessTaskData());

        HendelserDataWrapper neste = new HendelserDataWrapper(nesteStegProsessTaskData);
        neste.addProperties(this.getProsessTaskData().getProperties());
        neste.setPayload(this.getProsessTaskData().getPayloadAsString());
        return neste;
    }

    private void addProperties(Properties newProps) {
        prosessTaskData.getProperties().putAll(newProps);
    }

    public void setPayload(String payload) {
        prosessTaskData.setPayload(payload);
    }

    public Properties hentAlleProsessTaskVerdier() {
        return prosessTaskData.getProperties();
    }

    public Long getId() {
        return prosessTaskData.getId();
    }

    public Optional<String> getHendelseId() {
        return Optional.ofNullable(prosessTaskData.getPropertyValue(HENDELSE_ID));
    }

    public void setHendelseId(String hendelseId) {
        prosessTaskData.setProperty(HENDELSE_ID, hendelseId);
    }

    public Optional<String> getHendelseType() {
        return Optional.ofNullable(prosessTaskData.getPropertyValue(HENDELSE_TYPE));
    }

    public void setHendelseType(String type) {
        prosessTaskData.setProperty(HENDELSE_TYPE, type);
    }

    public void setNesteKjøringEtter(LocalDateTime nesteKjøringEtter) {
        prosessTaskData.setNesteKjøringEtter(nesteKjøringEtter);
    }
}
