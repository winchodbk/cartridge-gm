package es.winchodbk.cartridgegm.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class ApellidoTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + (2 * Integer.MAX_VALUE));

    public static Apellido getApellidoSample1() {
        return new Apellido().id(1L).valor("valor1");
    }

    public static Apellido getApellidoSample2() {
        return new Apellido().id(2L).valor("valor2");
    }

    public static Apellido getApellidoRandomSampleGenerator() {
        return new Apellido().id(longCount.incrementAndGet()).valor(UUID.randomUUID().toString());
    }
}
