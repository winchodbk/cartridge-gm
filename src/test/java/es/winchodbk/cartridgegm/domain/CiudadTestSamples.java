package es.winchodbk.cartridgegm.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class CiudadTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + (2 * Integer.MAX_VALUE));

    public static Ciudad getCiudadSample1() {
        return new Ciudad().id(1L).nombre("nombre1").abreviatura("abreviatura1");
    }

    public static Ciudad getCiudadSample2() {
        return new Ciudad().id(2L).nombre("nombre2").abreviatura("abreviatura2");
    }

    public static Ciudad getCiudadRandomSampleGenerator() {
        return new Ciudad().id(longCount.incrementAndGet()).nombre(UUID.randomUUID().toString()).abreviatura(UUID.randomUUID().toString());
    }
}
