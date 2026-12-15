/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package org.gorkem.javaoop.transaction;

/**
 *
 * @author gorkemucar
 */
public class Fatura implements Payable, Auditable {

    private String compName;
    private double totalAmount;
    private taxType tType;
    private paymentType pType;

    public Fatura(double totalAmount, String compName) {
        this(totalAmount, compName, taxType.VAT, DEFAULT_PAYMENT_TYPE);
    }

    public Fatura(double totalAmount, String compName, taxType taxType,
            paymentType pType) {
        this.totalAmount = totalAmount;
        this.compName = compName;
        this.tType = taxType;
        this.pType = pType;
    }

    @Override
    public double getPaymentAmount() {
        return totalAmount;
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
        return this.compName;
    }

}
