package org.gorkem.javaoop.generics;

import java.util.function.Predicate;

public class GenericUtils {

    public static <T> int countMatching(T[] items, Predicate<T> predicate) {
        // TODO [G2.1]: items dizisinde null olmayan ve predicate.test(item) true dönen eleman sayısını döndür.
        throw new UnsupportedOperationException("TODO G2.1");
    }

    public static <T> T findFirst(T[] items, Predicate<T> predicate) {
        // TODO [G2.2]: items dizisinde null olmayan ve predicate.test(item) true dönen İLK elemanı döndür; yoksa null dön.
        throw new UnsupportedOperationException("TODO G2.2");
    }

    public static <T extends Comparable<T>> T findMax(T[] items) {
        // TODO [G3.1]: items dizisindeki null olmayan en büyük elemanı compareTo ile bulup döndür;
        // dizi boşsa veya tümü null ise null dön.
        throw new UnsupportedOperationException("TODO G3.1");
    }
}
