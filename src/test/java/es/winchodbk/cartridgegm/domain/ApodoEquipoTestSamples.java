package es.winchodbk.cartridgegm.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class ApodoEquipoTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + (2 * Integer.MAX_VALUE));

    public static ApodoEquipo getApodoEquipoSample1() {
        return new ApodoEquipo().id(1L).nombre("nombre1");
    }

    public static ApodoEquipo getApodoEquipoSample2() {
        return new ApodoEquipo().id(2L).nombre("nombre2");
    }

    public static ApodoEquipo getApodoEquipoRandomSampleGenerator() {
        return new ApodoEquipo().id(longCount.incrementAndGet()).nombre(UUID.randomUUID().toString());
    }
}
