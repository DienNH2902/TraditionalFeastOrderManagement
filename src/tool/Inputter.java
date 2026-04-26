/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package tool;

import java.util.Scanner;

/**
 *
 * @author ACER
 */
public class Inputter {
    private Scanner sc = new Scanner(System.in);

    public String getString(String msg) {
        System.out.print(msg);
        return sc.nextLine().trim();
    }

    public String getString(String msg, String pattern) {
        String input;
        do {
            input = getString(msg);
        } while (!Acceptable.isValid(input, pattern));
        return input;
    }

    public int getInt(String msg) {
        while (true) {
            try {
                return Integer.parseInt(getString(msg));
            } catch (Exception e) {
                System.out.println("Invalid number!");
            }
        }
    }
}
