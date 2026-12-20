package org.gorkem.javaoop.practice;

import java.util.Arrays;
import java.util.Comparator;
import java.util.function.BinaryOperator;
import java.util.function.Function;
import java.util.function.IntFunction;
import java.util.function.Predicate;
import java.util.function.ToIntFunction;
import java.util.function.UnaryOperator;

public class PracticeLab {

    public static ToIntFunction<String> wordLength() {
        // TODO [P1.1]: Boxing olmadan String -> int dönüşümü için
        // keyfi nesne üzerindeki instance method reference (String::length) döndür.
        throw new UnsupportedOperationException("TODO P1.1");
    }

    public static IntFunction<Character> hexDigitFinder() {
        // TODO [P1.2]: "0123456789ABCDEF" String nesnesi oluştur ve
        // bu belirli nesne üzerindeki instance method reference (hex::charAt) döndür.
        throw new UnsupportedOperationException("TODO P1.2");
    }

    public static Function<String, Student> studentFactory() {
        // TODO [P1.3]: Student(String) constructor'ını çağıran
        // constructor reference (Student::new) döndür.
        throw new UnsupportedOperationException("TODO P1.3");
    }

    public static Function<String, Integer> trimThenLength() {
        // TODO [P2.1]: String::trim ve String::length fonksiyonlarını
        // .andThen(...) ile zincirleyip döndür.
        throw new UnsupportedOperationException("TODO P2.1");
    }

    public static UnaryOperator<Integer> addOneThenDouble() {
        // TODO [P2.2]: inc = x -> x + 1 ve dbl = x -> x * 2 tanımla.
        // İkisini .compose(...) (veya .andThen(...)) ile birleştirerek (x + 1) * 2 döndür.
        // Dikkat: UnaryOperator'da .andThen/.compose sonucu Function<Integer, Integer> döner;
        // UnaryOperator döndürmek için sonucu lambda ile sarabilir veya Function üzerinden x -> ...apply(x) yazabilirsin.
        throw new UnsupportedOperationException("TODO P2.2");
    }

    public static Predicate<Student> honorOrSpecial(int specialId) {
        // TODO [P3.1]: (gpa >= 3.5 VEYA id == specialId) VE (id > 0) koşulunu
        // Predicate'lerin .or(...) ve .and(...) (veya .negate()) metotlarıyla birleştirip döndür.
        throw new UnsupportedOperationException("TODO P3.1");
    }

    public static <T> T fold(T[] items, T identity, BinaryOperator<T> combiner) {
        // TODO [P3.2]: acc = identity ile başla; items içindeki null olmayan her eleman için
        // acc = combiner.apply(acc, item) uygula ve sonucu döndür.
        throw new UnsupportedOperationException("TODO P3.2");
    }

    public static void sortById(Student[] students) {
        // TODO [P4.1]: Arrays.sort ve Comparator.comparingInt(...) kullanarak
        // students dizisini id'ye göre artan (boxing olmadan) sırala.
        throw new UnsupportedOperationException("TODO P4.1");
    }

    public static void sortByGpaDescThenLastThenFirst(Student[] students) {
        // TODO [P4.2]: Comparator.comparingDouble(Student::getGpa).reversed()
        // üzerine .thenComparing(...) zincirleyerek önce gpa azalan, eşitse lastName artan,
        // o da eşitse firstName artan şekilde students dizisini sırala.
        throw new UnsupportedOperationException("TODO P4.2");
    }
}
