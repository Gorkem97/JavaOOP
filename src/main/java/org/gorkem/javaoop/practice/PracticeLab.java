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
        return String::length;
    }

    public static IntFunction<Character> hexDigitFinder() {
        // TODO [P1.2]: "0123456789ABCDEF" String nesnesi oluştur ve
        // bu belirli nesne üzerindeki instance method reference (hex::charAt) döndür.
        String hex = "0123456789ABCDEF";
        return hex::charAt;
    }

    public static Function<String, Student> studentFactory() {
        // TODO [P1.3]: Student(String) constructor'ını çağıran
        // constructor reference (Student::new) döndür.
        return Student::new;
    }

    public static Function<String, Integer> trimThenLength() {
        // TODO [P2.1]: String::trim ve String::length fonksiyonlarını
        // .andThen(...) ile zincirleyip döndür.
        Function<String, String> function = String::trim;
        return function.andThen(String::length);
    }

    public static UnaryOperator<Integer> addOneThenDouble() {
        // TODO [P2.2]: inc = x -> x + 1 ve dbl = x -> x * 2 tanımla.
        // İkisini .compose(...) (veya .andThen(...)) ile birleştirerek (x + 1) * 2 döndür.
        // Dikkat: UnaryOperator'da .andThen/.compose sonucu Function<Integer, Integer> döner;
        // UnaryOperator döndürmek için sonucu lambda ile sarabilir veya Function üzerinden x -> ...apply(x) yazabilirsin.
        UnaryOperator<Integer> inc = x -> x + 1;
        UnaryOperator<Integer> dbl = x -> x * 2;
        Function<Integer, Integer> function = dbl.compose(inc);
        return x -> function.apply(x);
    }

    public static Predicate<Student> honorOrSpecial(int specialId) {
        // TODO [P3.1]: (gpa >= 3.5 VEYA id == specialId) VE (id > 0) koşulunu
        // Predicate'lerin .or(...) ve .and(...) (veya .negate()) metotlarıyla birleştirip döndür.
        //Predicate<Student> honor = s -> s.getGpa() > 3;
        //return honor.and(s -> s.getId() > 0);
        return ((Predicate<Student>) s -> s.getGpa() >= 3.5).or(k -> k.getId() == specialId).and(t -> t.getId() > 0);
    }

    public static <T> T fold(T[] items, T identity, BinaryOperator<T> combiner) {
        // TODO [P3.2]: acc = identity ile başla; items içindeki null olmayan her eleman için
        // acc = combiner.apply(acc, item) uygula ve sonucu döndür.
        T acc = identity;
        for (T item : items) {
            if (item != null) {
                acc = combiner.apply(acc, item);
            }
        }
        return acc;
    }

    public static void sortById(Student[] students) {
        // TODO [P4.1]: Arrays.sort ve Comparator.comparingInt(...) kullanarak
        // students dizisini id'ye göre artan (boxing olmadan) sırala.
        Arrays.sort(students, Comparator.comparingInt(Student::getId));
    }

    public static void sortByGpaDescThenLastThenFirst(Student[] students) {
        // TODO [P4.2]: Comparator.comparingDouble(Student::getGpa).reversed()
        // üzerine .thenComparing(...) zincirleyerek önce gpa azalan, eşitse lastName artan,
        // o da eşitse firstName artan şekilde students dizisini sırala.
        Comparator<Student> rev = Comparator.comparingDouble(Student::getGpa).reversed().thenComparing(Student::getLastName).thenComparing(Student::getFirstName);

        Arrays.sort(students, rev);
    }
}
