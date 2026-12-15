/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package org.gorkem.javaoop.transaction;

/**
 *
 * @author gorkemucar
 */
public class SaatlikCalisan implements Payable, Auditable {

    private double basePay;
    private static final String DEFAULT_NAME = "saatlik calisan";
    private String name;
    private double hoursWorked;
    private double hourlyRate;
    private double totalPay;
    private final taxType tType = taxType.INCOME;
    private paymentType pType;

    public SaatlikCalisan(double basePay, double hoursWorked, double hourlyRate) {
        this(basePay, hoursWorked, hourlyRate, DEFAULT_NAME);
    }

    public SaatlikCalisan(double basePay, double hoursWorked, double hourlyRate, String name) {
        this(basePay, hoursWorked, hourlyRate, DEFAULT_PAYMENT_TYPE, name);
    }

    public SaatlikCalisan(double basePay, double hoursWorked,
            double hourlyRate, paymentType pType, String name) {
        this.name = name;
        this.basePay = basePay;
        this.hoursWorked = hoursWorked;
        this.hourlyRate = hourlyRate;
        this.pType = pType;
        this.totalPay = calculatePay();
    }

    public double calculatePay() {
        return basePay + (hoursWorked * hourlyRate);
    }

    @Override
    public double getPaymentAmount() {
        return totalPay;
    }

    @Override
    public taxType getTaxType() {
        return tType;
    }

    @Override
    public paymentType getPaymentType() {
        return pType;
    }

    @Override
    public String getPayeeName() {
        return this.name;
    }

}
