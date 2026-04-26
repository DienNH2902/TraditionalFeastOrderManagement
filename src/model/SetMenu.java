/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package model;

import java.io.Serializable;

/**
 *
 * @author ACER
 */
public class SetMenu implements Serializable{
    private String menuId;
    private String menuName;
    private Double price;
    private String ingredients;

    public SetMenu(String menuId, String menuName, Double price, String ingredients) {
        this.menuId = menuId;
        this.menuName = menuName;
        this.price = price;
        this.ingredients = ingredients;
    }

    public SetMenu() {
    }

    public String getMenuId() {
        return menuId;
    }

    public void setMenuId(String menuId) {
        this.menuId = menuId;
    }

    public String getMenuName() {
        return menuName;
    }

    public void setMenuName(String menuName) {
        this.menuName = menuName;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    public String getIngredients() {
        return ingredients;
    }

    public void setIngredients(String ingredients) {
        this.ingredients = ingredients;
    }

    @Override
    public String toString() {
    // Xử lý chuỗi ingredients: thay thế dấu # bằng dấu xuống dòng
    String formattedIngredients = ingredients.replace("\"", "").replace("#", "\n");

    return String.format(
        "------------------------------------------------------------\n" +
        "Code        : %s\n" +
        "Name        : %s\n" +
        "Price       : %,.0f Vnd\n" +
        "Ingredients:\n%s\n",
        menuId, menuName, price, formattedIngredients
    );
}
    
}
