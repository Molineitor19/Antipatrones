/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package app;

import model.User;
import service.UserService;
import service.DiscountService;
import service.ShippingService;

import java.util.List;

public class App {

    public static void main(String[] args) {

        UserService userService = new UserService();
        DiscountService discountService = new DiscountService();
        ShippingService shippingService = new ShippingService();

        List<User> users = userService.loadUsers();

        for (User u : users) {
            System.out.println(u);

            double total = 199.99;

            double discount = discountService.discountForOrder(u, total);
            System.out.println("Descuento: " + discount);

            System.out.println("Envío nacional: " + 
                shippingService.shipCostDomestic(12, 900));

            System.out.println("Envío internacional: " + 
                shippingService.shipCostInternational(12, 900));
        }
    }
}
