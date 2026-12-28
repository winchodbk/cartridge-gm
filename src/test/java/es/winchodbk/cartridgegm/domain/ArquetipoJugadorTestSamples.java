package es.winchodbk.cartridgegm.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

public class ArquetipoJugadorTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + (2 * Integer.MAX_VALUE));
    private static final AtomicInteger intCount = new AtomicInteger(random.nextInt() + (2 * Short.MAX_VALUE));

    public static ArquetipoJugador getArquetipoJugadorSample1() {
        return new ArquetipoJugador()
            .id(1L)
            .codigo("codigo1")
            .nombreEs("nombreEs1")
            .nombreEn("nombreEn1")
            .pesoAparicion(1)
            .alturaMinCm(1)
            .alturaMaxCm(1)
            .pesoMinKg(1)
            .pesoMaxKg(1)
            .pesoTiroExt(1)
            .pesoTiroInt(1)
            .pesoPase(1)
            .pesoDefensa(1)
            .pesoRebote(1)
            .pesoFisico(1);
    }

    public static ArquetipoJugador getArquetipoJugadorSample2() {
        return new ArquetipoJugador()
            .id(2L)
            .codigo("codigo2")
            .nombreEs("nombreEs2")
            .nombreEn("nombreEn2")
            .pesoAparicion(2)
            .alturaMinCm(2)
            .alturaMaxCm(2)
            .pesoMinKg(2)
            .pesoMaxKg(2)
            .pesoTiroExt(2)
            .pesoTiroInt(2)
            .pesoPase(2)
            .pesoDefensa(2)
            .pesoRebote(2)
            .pesoFisico(2);
    }

    public static ArquetipoJugador getArquetipoJugadorRandomSampleGenerator() {
        return new ArquetipoJugador()
            .id(longCount.incrementAndGet())
            .codigo(UUID.randomUUID().toString())
            .nombreEs(UUID.randomUUID().toString())
            .nombreEn(UUID.randomUUID().toString())
            .pesoAparicion(intCount.incrementAndGet())
            .alturaMinCm(intCount.incrementAndGet())
            .alturaMaxCm(intCount.incrementAndGet())
            .pesoMinKg(intCount.incrementAndGet())
            .pesoMaxKg(intCount.incrementAndGet())
            .pesoTiroExt(intCount.incrementAndGet())
            .pesoTiroInt(intCount.incrementAndGet())
            .pesoPase(intCount.incrementAndGet())
            .pesoDefensa(intCount.incrementAndGet())
            .pesoRebote(intCount.incrementAndGet())
            .pesoFisico(intCount.incrementAndGet());
    }
}
