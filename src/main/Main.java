/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package main;

import controller.FeastController;
import tool.Inputter;
import view.Menu;

/**
 *
 * @author ACER
 */
public class Main {
    public static void main(String[] args) {
        FeastController fc = new FeastController();
        Inputter in = new Inputter();
        boolean running = true;

        while (running) {
            Menu.show();

            int choice = in.getInt("Choose (0-8): ");

            switch (choice) {
                case 1:
                    fc.registerCustomer();
                    break;
                case 2:
                    fc.updateCustomer();
                    break;
                case 3:
                    fc.searchCustomer();
                    break;
                case 4:
                    fc.showMenu();
                    break;
                case 5:
                    fc.placeOrder();
                    break;
                case 6:
                    fc.updateOrder();
                    break;
                case 7:
                    fc.saveAll();
                    break;
                case 8:
                    fc.displayAll();
                    break;
                case 0:
                    System.out.println("Goodbye! Program exited.");
                    running = false;
                    break;
                default:
                    System.out.println("Invalid choice. Please enter a number between 0 and 8.");
                    break;
            }
            
            if (running) {
                System.out.println("\n--- Returning to menu ---");
            }
        }
    }
}
