/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package service;

import model.User;

public class DiscountService {

    private static final double GOLD_DISCOUNT = 0.20;
    private static final double SILVER_DISCOUNT = 0.10;

    private static final double GOLD_MIN_TOTAL = 200;
    private static final double SILVER_MIN_TOTAL = 50;

    public double discountForOrder(User user, double total) {
        switch (user.getTier()) {
            case "gold":
                return total > GOLD_MIN_TOTAL ? total * GOLD_DISCOUNT : 0;
            case "silver":
                return total > SILVER_MIN_TOTAL ? total * SILVER_DISCOUNT : 0;
            default:
                return 0;
        }
    }
}

