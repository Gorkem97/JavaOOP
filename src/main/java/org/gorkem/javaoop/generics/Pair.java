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
        // TODO [G1.1]: key ve value yer değiştirmiş yeni bir Pair<V, K> döndür.
        throw new UnsupportedOperationException("TODO G1.1");
    }

    public <R> Pair<K, R> mapValue(Function<V, R> mapper) {
        // TODO [G1.2]: key aynı kalsın, value'yu mapper.apply(value) ile R tipine dönüştürüp yeni Pair<K, R> döndür.
        throw new UnsupportedOperationException("TODO G1.2");
    }

    @Override
    public String toString() {
        return "(" + key + ", " + value + ")";
    }
}
