package es.winchodbk.cartridgegm.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

public class EstiloJuegoTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + (2 * Integer.MAX_VALUE));
    private static final AtomicInteger intCount = new AtomicInteger(random.nextInt() + (2 * Short.MAX_VALUE));

    public static EstiloJuego getEstiloJuegoSample1() {
        return new EstiloJuego()
            .id(1L)
            .codigo("codigo1")
            .nombreEs("nombreEs1")
            .nombreEn("nombreEn1")
            .descripcionEs("descripcionEs1")
            .descripcionEn("descripcionEn1")
            .pesoAtaqueTiroExt(1)
            .pesoAtaqueTiroInt(1)
            .pesoAtaquePase(1)
            .pesoAtaqueRebote(1)
            .pesoPuntosTiroExt(1)
            .pesoPuntosTiroInt(1);
    }

    public static EstiloJuego getEstiloJuegoSample2() {
        return new EstiloJuego()
            .id(2L)
            .codigo("codigo2")
            .nombreEs("nombreEs2")
            .nombreEn("nombreEn2")
            .descripcionEs("descripcionEs2")
            .descripcionEn("descripcionEn2")
            .pesoAtaqueTiroExt(2)
            .pesoAtaqueTiroInt(2)
            .pesoAtaquePase(2)
            .pesoAtaqueRebote(2)
            .pesoPuntosTiroExt(2)
            .pesoPuntosTiroInt(2);
    }

    public static EstiloJuego getEstiloJuegoRandomSampleGenerator() {
        return new EstiloJuego()
            .id(longCount.incrementAndGet())
            .codigo(UUID.randomUUID().toString())
            .nombreEs(UUID.randomUUID().toString())
            .nombreEn(UUID.randomUUID().toString())
            .descripcionEs(UUID.randomUUID().toString())
            .descripcionEn(UUID.randomUUID().toString())
            .pesoAtaqueTiroExt(intCount.incrementAndGet())
            .pesoAtaqueTiroInt(intCount.incrementAndGet())
            .pesoAtaquePase(intCount.incrementAndGet())
            .pesoAtaqueRebote(intCount.incrementAndGet())
            .pesoPuntosTiroExt(intCount.incrementAndGet())
            .pesoPuntosTiroInt(intCount.incrementAndGet());
    }
}
