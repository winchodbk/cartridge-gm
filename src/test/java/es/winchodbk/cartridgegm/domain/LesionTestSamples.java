package es.winchodbk.cartridgegm.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

public class LesionTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + (2 * Integer.MAX_VALUE));
    private static final AtomicInteger intCount = new AtomicInteger(random.nextInt() + (2 * Short.MAX_VALUE));

    public static Lesion getLesionSample1() {
        return new Lesion()
            .id(1L)
            .codigo("codigo1")
            .nombreEs("nombreEs1")
            .nombreEn("nombreEn1")
            .duracionMinJornadas(1)
            .duracionMaxJornadas(1)
            .penalizacionRating(1);
    }

    public static Lesion getLesionSample2() {
        return new Lesion()
            .id(2L)
            .codigo("codigo2")
            .nombreEs("nombreEs2")
            .nombreEn("nombreEn2")
            .duracionMinJornadas(2)
            .duracionMaxJornadas(2)
            .penalizacionRating(2);
    }

    public static Lesion getLesionRandomSampleGenerator() {
        return new Lesion()
            .id(longCount.incrementAndGet())
            .codigo(UUID.randomUUID().toString())
            .nombreEs(UUID.randomUUID().toString())
            .nombreEn(UUID.randomUUID().toString())
            .duracionMinJornadas(intCount.incrementAndGet())
            .duracionMaxJornadas(intCount.incrementAndGet())
            .penalizacionRating(intCount.incrementAndGet());
    }
}
