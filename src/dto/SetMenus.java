/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package dto;

import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import model.SetMenu;

/**
 *
 * @author ACER
 */
public class SetMenus extends HashMap<String, SetMenu> {

    private final String file = "FeastMenu.csv";

    public void load() {
        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            br.readLine(); // skip header

            String line;
            while ((line = br.readLine()) != null) {
                String[] p = line.split(",");
                put(p[0], new SetMenu(
                        p[0], p[1],
                        Double.parseDouble(p[2]),
                        p[3]
                ));
            }
        } catch (Exception e) {
            System.out.println("Cannot read data from FeastMenu.csv. Please check it.");
        }
    }

    public void showMenu() {
        System.out.println("------------------------------------------------------------");
        System.out.println("List of Set Menus for ordering party:");
        values().stream()
                .sorted(Comparator.comparing(SetMenu::getPrice))
                .forEach(System.out::println);
    }

    public boolean exists(String id) {
        return containsKey(id);
    }

    public SetMenu getMenu(String id) {
        return get(id);
    }
}
