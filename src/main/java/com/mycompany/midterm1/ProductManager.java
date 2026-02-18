/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.midterm1;

/**
 *
 * @author Owner
 */
public class ProductManager {
    public static void main(String[] args) {
        System.out.println("Product Manager Initialized.");
    }
    
    // Calculates the discount amount based on a price and percentage
    public double calculateDiscount(double price, double percentage) {
    return price * (percentage / 100);
}
}
