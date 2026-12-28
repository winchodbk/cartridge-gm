package es.winchodbk.cartridgegm.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class NombreTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + (2 * Integer.MAX_VALUE));

    public static Nombre getNombreSample1() {
        return new Nombre().id(1L).valor("valor1");
    }

    public static Nombre getNombreSample2() {
        return new Nombre().id(2L).valor("valor2");
    }

    public static Nombre getNombreRandomSampleGenerator() {
        return new Nombre().id(longCount.incrementAndGet()).valor(UUID.randomUUID().toString());
    }
}
