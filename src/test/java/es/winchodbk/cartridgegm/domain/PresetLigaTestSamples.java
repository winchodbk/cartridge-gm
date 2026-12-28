package es.winchodbk.cartridgegm.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

public class PresetLigaTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + (2 * Integer.MAX_VALUE));
    private static final AtomicInteger intCount = new AtomicInteger(random.nextInt() + (2 * Short.MAX_VALUE));

    public static PresetLiga getPresetLigaSample1() {
        return new PresetLiga()
            .id(1L)
            .codigo("codigo1")
            .nombreEs("nombreEs1")
            .nombreEn("nombreEn1")
            .numEquipos(1)
            .tamanoPlantilla(1)
            .limiteEstrellas(1)
            .rondasDraft(1)
            .rookiesExtra(1)
            .minJugadoresPlantilla(1)
            .maxAnosContrato(1)
            .diasMercado(1)
            .nombreCopaEs("nombreCopaEs1")
            .nombreCopaEn("nombreCopaEn1")
            .plazasCopa(1)
            .plazasPlayoffs(1)
            .mejorDePlayoffs(1)
            .ajusteNivelJugadores(1)
            .ajusteNivelRookies(1)
            .mediaPrimeraEstrella(1)
            .mediaPorEstrella(1)
            .edadFinProgresion(1)
            .edadInicioDeclive(1)
            .edadMinRetiro(1);
    }

    public static PresetLiga getPresetLigaSample2() {
        return new PresetLiga()
            .id(2L)
            .codigo("codigo2")
            .nombreEs("nombreEs2")
            .nombreEn("nombreEn2")
            .numEquipos(2)
            .tamanoPlantilla(2)
            .limiteEstrellas(2)
            .rondasDraft(2)
            .rookiesExtra(2)
            .minJugadoresPlantilla(2)
            .maxAnosContrato(2)
            .diasMercado(2)
            .nombreCopaEs("nombreCopaEs2")
            .nombreCopaEn("nombreCopaEn2")
            .plazasCopa(2)
            .plazasPlayoffs(2)
            .mejorDePlayoffs(2)
            .ajusteNivelJugadores(2)
            .ajusteNivelRookies(2)
            .mediaPrimeraEstrella(2)
            .mediaPorEstrella(2)
            .edadFinProgresion(2)
            .edadInicioDeclive(2)
            .edadMinRetiro(2);
    }

    public static PresetLiga getPresetLigaRandomSampleGenerator() {
        return new PresetLiga()
            .id(longCount.incrementAndGet())
            .codigo(UUID.randomUUID().toString())
            .nombreEs(UUID.randomUUID().toString())
            .nombreEn(UUID.randomUUID().toString())
            .numEquipos(intCount.incrementAndGet())
            .tamanoPlantilla(intCount.incrementAndGet())
            .limiteEstrellas(intCount.incrementAndGet())
            .rondasDraft(intCount.incrementAndGet())
            .rookiesExtra(intCount.incrementAndGet())
            .minJugadoresPlantilla(intCount.incrementAndGet())
            .maxAnosContrato(intCount.incrementAndGet())
            .diasMercado(intCount.incrementAndGet())
            .nombreCopaEs(UUID.randomUUID().toString())
            .nombreCopaEn(UUID.randomUUID().toString())
            .plazasCopa(intCount.incrementAndGet())
            .plazasPlayoffs(intCount.incrementAndGet())
            .mejorDePlayoffs(intCount.incrementAndGet())
            .ajusteNivelJugadores(intCount.incrementAndGet())
            .ajusteNivelRookies(intCount.incrementAndGet())
            .mediaPrimeraEstrella(intCount.incrementAndGet())
            .mediaPorEstrella(intCount.incrementAndGet())
            .edadFinProgresion(intCount.incrementAndGet())
            .edadInicioDeclive(intCount.incrementAndGet())
            .edadMinRetiro(intCount.incrementAndGet());
    }
}
