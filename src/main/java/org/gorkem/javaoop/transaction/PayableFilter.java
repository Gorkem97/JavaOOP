/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package org.gorkem.javaoop.transaction;

/**
 *
 * @author gorkemucar
 */
@FunctionalInterface
public interface PayableFilter {

    boolean test(Payable p);
}
