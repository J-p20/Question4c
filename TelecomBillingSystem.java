/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package vu.telecombillingsystem;

/**
 *
 * @author lenovo
 */
public class TelecomBillingSystem {

    public static void main(String[] args) {
        double loadAmount = 10000;
        double taxRate = 0.10;
        double callRatePerSecond = 200;
        int callDurationSeconds = 5 * 60; 

        
        double balanceAfterTax = loadAmount - (loadAmount * taxRate);

        
        double callCost = callDurationSeconds * callRatePerSecond;
        double finalBalance = balanceAfterTax - callCost;

        System.out.println("Initial Airtime: UGX " + loadAmount);
        System.out.println("After 10% Charge: UGX " + balanceAfterTax);
        System.out.println("Call Cost: UGX " + callCost);
        System.out.println("Final Balance: UGX " + finalBalance);
    }
}

   