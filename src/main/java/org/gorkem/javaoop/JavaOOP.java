/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package org.gorkem.javaoop;

import java.util.Arrays;

import org.gorkem.javaoop.model.Manager;
import org.gorkem.javaoop.model.Worker;
import org.gorkem.javaoop.transaction.Fatura;
import org.gorkem.javaoop.transaction.Payable;
import org.gorkem.javaoop.transaction.SaatlikCalisan;

/**
 *
 * @author gorkemucar
 */
public class JavaOOP {

    public static void main(String[] args) {
        Manager michael = new Manager("Michael", 1000);
        Worker dwight = new Worker("Dwight");
        Manager jim = new Manager("Jim", 800);
        Fatura f1 = new Fatura(31, "Microsoft");
        Fatura f2 = new Fatura(150, "AWS", Payable.taxType.VAT, Payable.paymentType.BANK_TRANSFER);
        Fatura f3 = new Fatura(250, "Cloudflare", Payable.taxType.VAT, Payable.paymentType.CRYPTO);
        SaatlikCalisan sc1 = new SaatlikCalisan(12, 12, 8, "Jem");
        SaatlikCalisan sc2 = new SaatlikCalisan(50, 10, 15, Payable.paymentType.CRYPTO, "Freelancer Crypto");

        Payable[] expenses = {michael, null, dwight, jim, f1, f2, f3, sc1, sc2};

        System.out.println("=== Makbuzlar ===");
        for (Payable p : expenses) {
            if (p != null) {
                System.out.println(p.makbuz());
            }
        }

        System.out.println("\n=== INCOME Filtresi ===");
        double incomeSum = 0;
        for (Payable p : Payable.filterByTaxType(expenses, Payable.taxType.INCOME)) {
            System.out.println(p.getPayeeName() + " -> " + p.getPaymentAmount());
            incomeSum += p.getPaymentAmount();
        }
        System.out.println("INCOME Toplam: " + incomeSum);

        System.out.println("\n=== VAT Filtresi ===");
        double vatSum = 0;
        for (Payable p : Payable.filterByTaxType(expenses, Payable.taxType.VAT)) {
            System.out.println(p.getPayeeName() + " -> " + p.getPaymentAmount());
            vatSum += p.getPaymentAmount();
        }
        System.out.println("VAT Toplam: " + vatSum);

        System.out.println("\n=== Lambda: CREDIT_CARD ===");
        for (Payable p : Payable.filter(expenses, p -> p.getPaymentType() == Payable.paymentType.CREDIT_CARD)) {
            System.out.println(p.makbuz());
        }

        System.out.println("\n=== Lambda: VAT ===");
        for (Payable p : Payable.filter(expenses, p -> p.getTaxType() == Payable.taxType.VAT)) {
            System.out.println(p.makbuz());
        }

        System.out.println("\n=== Lambda: > 500 ===");
        for (Payable p : Payable.filter(expenses, p -> p.getPaymentAmount() > 500)) {
            System.out.println(p.makbuz());
        }

        Arrays.sort(expenses, (a, b) -> {
            if (a == null && b == null) {
                return 0;
            }
            if (a == null) {
                return 1;
            }
            if (b == null) {
                return -1;
            }
            return Double.compare(b.getPaymentAmount(), a.getPaymentAmount());
        });

        System.out.println("\n=== Sıralı (Büyükten Küçüğe, null sonda) ===");
        for (Payable p : expenses) {
            System.out.println(p == null ? "null" : p.makbuz());
        }
    }
}
