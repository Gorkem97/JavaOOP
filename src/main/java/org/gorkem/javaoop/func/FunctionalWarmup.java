package org.gorkem.javaoop.func;

import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

public class FunctionalWarmup {

    public static String runOp(String text, TextOp op) {
        // TODO [F1]: op.apply(text) sonucunu döndür.
        return op.apply(text);
    }

    public static TextOp shoutOp() {
        // TODO [F1]: Verilen metni büyük harfe çevirip sonuna "!" ekleyen bir lambda döndür.
        return text -> text.toUpperCase() + "!";
    }

    public static Predicate<Integer> positiveAndEven() {
        // TODO [F2]: Pozitif (n > 0) ve çift (n % 2 == 0) iki Predicate<Integer> tanımlayıp
        // .and(...) ile birleştirip döndür.
        Predicate<Integer> isPositive = n -> n > 0;
        Predicate<Integer> isEven = n -> n % 2 == 0;
        return isPositive.and(isEven);
    }

    public static Function<String, Integer> stringLength() {
        // TODO [F3]: Bir String'in uzunluğunu döndüren Function döndür
        // (ipucu: method reference String::length ile tek ifade).
        return String::length;
    }

    public static void forEachNonNull(String[] items, Consumer<String> action) {
        // TODO [F4]: items dizisindeki null olmayan her eleman için action.accept(item) çağır.
        for (String i : items) {
            if (i != null) {
                action.accept(i);
            }
        }
    }

    public static String getOrDefault(String value, Supplier<String> fallback) {
        // TODO [F5]: value != null ise fallback.get()'i çağırmadan value döndür;
        // null ise fallback.get() döndür.
        if (value != null) {
            return value;
        } else {
            return fallback.get();
        }
    }
}
