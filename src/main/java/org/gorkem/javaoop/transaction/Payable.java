/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package org.gorkem.javaoop.transaction;

/**
 *
 * @author gorkemucar
 */
public interface Payable {

    public static final taxType DEFAULT_TAX_TYPE = taxType.INCOME;
    public static final paymentType DEFAULT_PAYMENT_TYPE = paymentType.CREDIT_CARD;

    enum paymentType {
        CREDIT_CARD, DEBIT_CARD, CASH, BANK_TRANSFER, CRYPTO
    }

    enum taxType {
        VAT, INCOME
    }

    double getPaymentAmount();

    taxType getTaxType();

    paymentType getPaymentType();

    String getPayeeName();

    public static Payable[] filterByTaxType(Payable[] payables, taxType tType) {
        return filter(payables, p -> p.getTaxType() == tType);
    }

    public default String makbuz() {
        String makbuz = getPayeeName() + " | " + getPaymentAmount() + " | " + getPaymentType();
        return makbuz;
    }

    public static Payable[] filter(Payable[] items, PayableFilter filter) {
        Payable[] payables2 = new Payable[items.length];
        int index = 0;
        for (int i = 0; i < items.length; i++) {
            Payable p = items[i];
            if (p != null && filter.test(p)) {
                payables2[index] = p;
                index++;
            }
        }
        Payable[] payables3 = new Payable[index];
        for (int i = 0; i < index; i++) {
            payables3[i] = payables2[i];
        }
        return payables3;
    }

}
