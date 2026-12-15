/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package org.gorkem.javaoop.transaction;

/**
 *
 * @author gorkemucar
 */
public interface Auditable extends Payable {

    default boolean requiresAudit() {
        return getPaymentAmount() > 100 && getPaymentType() == Payable.paymentType.CRYPTO;
    }

    default String makbuz() {
        return requiresAudit() ? "AUDIT " + Payable.super.makbuz() : Payable.super.makbuz();
    }
}
