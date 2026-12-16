package org.gorkem.javaoop;

import org.gorkem.javaoop.generics.Box;
import org.gorkem.javaoop.generics.GenericUtils;
import org.gorkem.javaoop.generics.Pair;

public class JavaOOP {

    private static int passed = 0;
    private static int total = 0;

    public static void main(String[] args) {
        runTest("G1.1 - Pair<K, V>.swap() (tip parametrelerini yer değiştirme)", () -> {
            Pair<String, Integer> p = new Pair<>("Elma", 5);
            Pair<Integer, String> swapped = p.swap();
            assertTrue(swapped.getKey().equals(5), "swap sonrası key 5 olmalı");
            assertTrue("Elma".equals(swapped.getValue()), "swap sonrası value 'Elma' olmalı");
        });

        runTest("G1.2 - Pair<K, V>.mapValue(Function<V, R>) (generic metot + Function)", () -> {
            Pair<Integer, String> p = new Pair<>(1, "Merhaba");
            Pair<Integer, Integer> mapped = p.mapValue(String::length);
            assertTrue(mapped.getKey().equals(1), "key değişmemeli (1)");
            assertTrue(mapped.getValue().equals(7), "value uzunluğu 7'ye dönüşmeli");
        });

        runTest("G2.1 - GenericUtils.countMatching (String[] ve Integer[] ile)", () -> {
            String[] words = {"Java", null, "OOP", "Generics", "J"};
            int longWords = GenericUtils.countMatching(words, s -> s.length() >= 3);
            assertTrue(longWords == 3, "uzunluğu >= 3 olan 3 kelime olmalı");

            Integer[] nums = {1, 2, null, 4, 5, 6};
            int evens = GenericUtils.countMatching(nums, n -> n % 2 == 0);
            assertTrue(evens == 3, "3 çift sayı (2, 4, 6) olmalı");
        });

        runTest("G2.2 - GenericUtils.findFirst (ilk eşleşen ve bulunamama durumu)", () -> {
            String[] words = {null, "Ali", "Ayşe", "Mehmet"};
            String firstA = GenericUtils.findFirst(words, s -> s.startsWith("A"));
            assertTrue("Ali".equals(firstA), "'A' ile başlayan ilk kelime 'Ali' olmalı");

            String notFound = GenericUtils.findFirst(words, s -> s.startsWith("Z"));
            assertTrue(notFound == null, "eşleşme yoksa null dönmeli");
        });

        runTest("G3.1 - GenericUtils.findMax (<T extends Comparable<T>>, null güvenliği)", () -> {
            Integer[] nums = {null, 12, 45, null, 7, 30};
            Integer maxNum = GenericUtils.findMax(nums);
            assertTrue(Integer.valueOf(45).equals(maxNum), "en büyük sayı 45 olmalı");

            String[] words = {"Armut", "Zeytin", "Elma"};
            String maxWord = GenericUtils.findMax(words);
            assertTrue("Zeytin".equals(maxWord), "alfabetik en büyük 'Zeytin' olmalı");

            Integer[] allNull = {null, null};
            assertTrue(GenericUtils.findMax(allNull) == null, "tümü null ise null dönmeli");
            assertTrue(GenericUtils.findMax(new Integer[0]) == null, "boş dizide null dönmeli");
        });

        runTest("G4.1 - Box.sumTwo (? extends Number — farklı Number alt tipleri)", () -> {
            Box<Integer> b1 = new Box<>(10);
            Box<Double> b2 = new Box<>(2.5);
            Box<Integer> empty = new Box<>();

            assertTrue(Math.abs(Box.sumTwo(b1, b2) - 12.5) < 1e-9, "10 + 2.5 = 12.5 olmalı");
            assertTrue(Math.abs(Box.sumTwo(b1, empty) - 10.0) < 1e-9, "boş kutu 0.0 sayılmalı");
            assertTrue(Math.abs(Box.sumTwo(empty, empty)) < 1e-9, "iki boş kutu 0.0 olmalı");
        });

        runTest("G4.2 - Box.putDefaultIfEmpty (? super Integer — Integer/Number/Object)", () -> {
            Box<Integer> intBox = new Box<>();
            Box<Number> numBox = new Box<>();
            Box<Object> objBox = new Box<>();
            Box<Integer> fullBox = new Box<>(99);

            Box.putDefaultIfEmpty(intBox, 42);
            Box.putDefaultIfEmpty(numBox, 42);
            Box.putDefaultIfEmpty(objBox, 42);
            Box.putDefaultIfEmpty(fullBox, 42);

            assertTrue(Integer.valueOf(42).equals(intBox.get()), "boş Box<Integer> 42 almalı");
            assertTrue(Integer.valueOf(42).equals(numBox.get()), "boş Box<Number> 42 almalı");
            assertTrue(Integer.valueOf(42).equals(objBox.get()), "boş Box<Object> 42 almalı");
            assertTrue(Integer.valueOf(99).equals(fullBox.get()), "dolu kutunun değeri 99 kalmalı");
        });

        System.out.println("\nSonuç: " + passed + " / " + total + " test geçti.");
    }

    private static void runTest(String name, Runnable test) {
        total++;
        try {
            test.run();
            passed++;
            System.out.println("[PASS] " + name);
        } catch (UnsupportedOperationException e) {
            System.out.println("[TODO] " + name + " (" + e.getMessage() + ")");
        } catch (Throwable t) {
            System.out.println("[FAIL] " + name + " -> " + t.getMessage());
        }
    }

    private static void assertTrue(boolean condition, String message) {
        if (!condition) {
            throw new AssertionError(message);
        }
    }
}
