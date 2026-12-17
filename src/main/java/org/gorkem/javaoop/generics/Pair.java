package org.gorkem.javaoop.generics;

import java.util.function.Function;

public class Pair<K, V> {

    private final K key;
    private final V value;

    public Pair(K key, V value) {
        this.key = key;
        this.value = value;
    }

    public K getKey() {
        return key;
    }

    public V getValue() {
        return value;
    }

    public Pair<V, K> swap() {
        return new Pair<>(value, key);
    }

    public <R> Pair<K, R> mapValue(Function<V, R> mapper) {
        // TODO [G1.2]: key aynı kalsın, value'yu mapper.apply(value) ile R tipine dönüştürüp yeni Pair<K, R> döndür.
        Pair<K, R> newPair = new Pair<>(key, mapper.apply(value));
        return newPair;
    }

    @Override
    public String toString() {
        return "(" + key + ", " + value + ")";
    }
}
