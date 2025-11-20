/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package service;

public class ShippingService {

    private static final double WEIGHT_RATE = 0.3;
    private static final double DISTANCE_DIVISOR = 250;

    private static final int HEAVY_LIMIT = 15;

    private static final double DOMESTIC_BASE = 6;
    private static final double INTERNATIONAL_BASE = 8;

    private static final double DOMESTIC_SURCHARGE = 2;
    private static final double INTERNATIONAL_SURCHARGE = 3;

    private double shipCost(double base, double surcharge, double weight, double distanceKm) {
        double variable = weight * WEIGHT_RATE + (distanceKm / DISTANCE_DIVISOR);
        if (weight > HEAVY_LIMIT) {
            variable += surcharge;
        }
        return base + variable;
    }

    public double shipCostDomestic(double weight, double distanceKm) {
        return shipCost(DOMESTIC_BASE, DOMESTIC_SURCHARGE, weight, distanceKm);
    }

    public double shipCostInternational(double weight, double distanceKm) {
        return shipCost(INTERNATIONAL_BASE, INTERNATIONAL_SURCHARGE, weight, distanceKm);
    }
}

