/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package org.gorkem.javaoop.model;

import org.gorkem.javaoop.transaction.Payable;

/**
 *
 * @author gorkemucar
 */
public abstract class Employee implements Payable {

    public static final int DEFAULT_WAGE = 100;
    private String name;
    private String status = "employee";
    private double wage;
    private final taxType tType = taxType.INCOME;
    private paymentType pType;

    public Employee() {
        this("unknown employee");
    }

    public Employee(String name) {
        this(name, DEFAULT_WAGE);
    }

    public Employee(String name, double wage) {
        this(name, wage, DEFAULT_PAYMENT_TYPE);
    }

    public Employee(String name, double wage, paymentType pType) {
        this.name = name;
        this.wage = wage;
        this.pType = pType;
    }

    public void incrementWage(double amount) {
        wage += amount;
    }

    public double getWage() {
        return wage;
    }

    public void SetName(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public String getStatus() {
        return status;
    }

    protected void setStatus(String status) {
        this.status = status;
    }

    public void print() {
        System.out.println("Employee: " + name + ", wage: " + wage);
    }

    public abstract double calculateBonus();

    public double totalPay() {
        return wage + calculateBonus();
    }

    @Override
    public double getPaymentAmount() {
        return totalPay();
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
