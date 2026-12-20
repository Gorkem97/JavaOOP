package org.gorkem.javaoop;

import java.util.function.Function;
import java.util.function.IntFunction;
import java.util.function.Predicate;
import java.util.function.ToIntFunction;
import java.util.function.UnaryOperator;

import org.gorkem.javaoop.practice.PracticeLab;
import org.gorkem.javaoop.practice.Student;

public class JavaOOP {

    private static int passed = 0;
    private static int total = 0;

    public static void main(String[] args) {
        runTest("P1.1/P1.2 - Primitive Specialization & Instance Method References", () -> {
            ToIntFunction<String> len = PracticeLab.wordLength();
            assertTrue(len.applyAsInt("PoliTo") == 6, "'PoliTo' uzunluğu 6 olmalı");
            assertTrue(len.applyAsInt("") == 0, "boş string uzunluğu 0 olmalı");

            IntFunction<Character> hex = PracticeLab.hexDigitFinder();
            assertTrue(hex.apply(0) == '0', "hex(0) == '0' olmalı");
            assertTrue(hex.apply(10) == 'A', "hex(10) == 'A' olmalı");
            assertTrue(hex.apply(15) == 'F', "hex(15) == 'F' olmalı");
        });

        runTest("P1.3 - Constructor Reference (Student::new)", () -> {
            Function<String, Student> factory = PracticeLab.studentFactory();
            Student s = factory.apply("Görkem");
            assertTrue(s != null, "üretilen Student null olmamalı");
            assertTrue("Görkem".equals(s.getFirstName()), "firstName 'Görkem' olmalı");
        });

        runTest("P2.1 - Function.andThen (trim -> length)", () -> {
            Function<String, Integer> fn = PracticeLab.trimThenLength();
            assertTrue(fn.apply("  Java  ") == 4, "'  Java  ' trim sonrası uzunluğu 4 olmalı");
            assertTrue(fn.apply("   ") == 0, "sadece boşluk 0 olmalı");
        });

        runTest("P2.2 - UnaryOperator + Function Composition ((x + 1) * 2)", () -> {
            UnaryOperator<Integer> op = PracticeLab.addOneThenDouble();
            assertTrue(op.apply(3) == 8, "(3 + 1) * 2 = 8 olmalı");
            assertTrue(op.apply(0) == 2, "(0 + 1) * 2 = 2 olmalı");
        });

        runTest("P3.1 - Predicate Composition (.or / .and / .negate)", () -> {
            Predicate<Student> rule = PracticeLab.honorOrSpecial(42);
            assertTrue(rule.test(new Student(10, "A", "B", 3.8)), "gpa >= 3.5 ve id > 0 geçmeli");
            assertTrue(rule.test(new Student(42, "C", "D", 2.1)), "specialId 42 ve id > 0 geçmeli");
            assertTrue(!rule.test(new Student(15, "E", "F", 3.1)), "ne honor ne specialId kalmalı");
            assertTrue(!rule.test(new Student(-5, "G", "H", 4.0)), "id <= 0 dışlanmalı");
        });

        runTest("P3.2 - BinaryOperator ile generic fold", () -> {
            Integer[] nums = {1, null, 2, 3, 4};
            Integer sum = PracticeLab.fold(nums, 0, Integer::sum);
            assertTrue(sum == 10, "toplam 10 olmalı");

            String[] words = {"Java", null, "OOP"};
            String joined = PracticeLab.fold(words, "", (a, b) -> a.isEmpty() ? b : a + "-" + b);
            assertTrue("Java-OOP".equals(joined), "birleştirme 'Java-OOP' olmalı");
        });

        runTest("P4.1/P4.2 - Comparator.comparingInt & Multi-Criteria Composition", () -> {
            Student s1 = new Student(30, "Zeynep", "Demir", 3.5);
            Student s2 = new Student(10, "Ali", "Yılmaz", 3.9);
            Student s3 = new Student(20, "Burak", "Demir", 3.5);
            Student s4 = new Student(25, "Ahmet", "Demir", 3.5);

            Student[] byId = {s1, s2, s3, s4};
            PracticeLab.sortById(byId);
            assertTrue(byId[0].getId() == 10 && byId[3].getId() == 30, "id artan sıralama 10..30 olmalı");

            Student[] multi = {s1, s2, s3, s4};
            PracticeLab.sortByGpaDescThenLastThenFirst(multi);
            assertTrue(multi[0] == s2, "1. yüksek GPA'lı Ali Yılmaz (3.9) olmalı");
            assertTrue(multi[1] == s4, "2. Demir / Ahmet olmalı");
            assertTrue(multi[2] == s3, "3. Demir / Burak olmalı");
            assertTrue(multi[3] == s1, "4. Demir / Zeynep olmalı");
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
