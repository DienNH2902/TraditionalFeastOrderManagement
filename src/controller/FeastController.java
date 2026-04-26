/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package controller;

import dto.Customers;
import dto.Orders;
import dto.SetMenus;
import java.text.SimpleDateFormat;
import java.util.Date;
import model.Customer;
import model.Order;
import tool.Acceptable;
import tool.Inputter;

/**
 *
 * @author ACER
 */
public class FeastController {

    Customers customers = new Customers();
    Orders orders = new Orders();
    SetMenus menus = new SetMenus();
    Inputter input = new Inputter();

    public FeastController() {
        customers.load();
        orders.load();
        menus.load();
    }

    // 1. Register
    public void registerCustomer() {
        boolean adding = true;

        do {
            String id;
            while (true) {
                id = input.getString("Enter Customer Code: ", Acceptable.CUS_ID_VALID);

                if (customers.findById(id) != null) {
                    System.out.println("Duplicate code, this customer is already exist\n");
                } else {
                    break;
                }
            }

            String name = input.getString("Enter User Name: ", Acceptable.NAME_VALID);
            String phone = input.getString("Enter Phone: ", Acceptable.PHONE_VALID);
//            String email = input.getString("Enter Email: ", Acceptable.EMAIL_VALID);

            String email;
            while (true) {
                email = input.getString("Enter Email: ", Acceptable.EMAIL_VALID);

                // Hàm kiểm tra email đã tồn tại chưa
                boolean isEmailDup = false;
                for (Customer c : customers) {
                    if (c.getEmail().contains(email)) {
                        isEmailDup = true;
                        break;
                    }
                }

                if (isEmailDup) {
                    System.out.println("This email is already registered by another customer! Please use a different email.\n");
                } else {
                    break;
                }
            }

            customers.addCustomer(new Customer(id, name, phone, email));
            System.out.println("New customer added!");

            String choice = input.getString("Do you want to continue adding another customer? (Y/N): ", Acceptable.CONTINUE_ADDING_CUS_VALID);

            if (choice.equalsIgnoreCase("N")) {
                adding = false;
            }
        } while (adding);
    }

    // 2. Update
    public void updateCustomer() {
        String id;
        Customer c = new Customer();
        boolean continueUpdate = true;

        do {
            do {
                id = input.getString("Enter Customer Code: ");
                c = customers.findById(id);

                if (c == null) {
                    System.out.println("This customer does not exist");
                }

                if (c != null) {
                    break;
                }
            } while (customers.findById(id) == null);

            String name = input.getString("New name: ");
            if (!name.isEmpty()) {
                if (name.matches(Acceptable.NAME_VALID)) {
                    c.setName(name);
                } else {
                    System.out.println("Keep old data");
                }
            }

            String phone = input.getString("New phone number: ");
            if (!phone.isEmpty()) {
                if (phone.matches(Acceptable.PHONE_VALID)) {
                    c.setPhone(phone);
                } else {
                    System.out.println("Keep old data");
                }
            }

            String email = input.getString("New email: ");
            if (!email.isEmpty()) {
                if (email.matches(Acceptable.EMAIL_VALID)) {
                    if (customers.isEmailExists(email, id)) {
                        System.out.println("This email is already used by another customer! Keep old data.");
                    } else {
                        c.setEmail(email);
                    }
                } else {
                    System.out.println("Invalid format. Keep old data.");
                }
            }

            System.out.println("\nCustomer information updated successfully");
            customers.save();

            String choice = input.getString("Do you want to continue adding another customer? (Y/N):", Acceptable.CONTINUE_ADDING_CUS_VALID);

            if (choice.equalsIgnoreCase("N")) {
                continueUpdate = false;
            }
        } while (continueUpdate);
    }

    // 3. Search
    public void searchCustomer() {
        String name = input.getString("Enter Name to search: ");
        customers.searchByName(name);
    }

    // 4. Menu
    public void showMenu() {
        menus.showMenu();
    }

    // 5. Order
    public void placeOrder() {
        String cusId = input.getString("Enter Customer Code for booking: ", Acceptable.CUS_ID_VALID);
        if (customers.findById(cusId) == null) {
            System.out.println("Customer not exist!");
            return;
        }

        String menuId = input.getString("Enter Code of SetMenu: ");
        if (!menus.exists(menuId)) {
            System.out.println("Menu not exist!");
            return;
        }

        int tables;
        boolean smallerThanOne = true;
        do {
            tables = input.getInt("Enter Number of tables: ");

            if (tables > 0) {
                smallerThanOne = false;
            } else {
                System.out.println("Number of tables must bigger than 0");
            }

        } while (smallerThanOne);

        Date date = null;
        SimpleDateFormat df = new SimpleDateFormat("dd/MM/yyyy");
        df.setLenient(false);

        try {

            String dateInput = input.getString("Preferred event date (dd/mm/yyyy): ");

            if (!dateInput.matches("^\\d{2}/\\d{2}/\\d{4}$")) {
                System.out.println("Invalid format! Please use dd/mm/yyyy (e.g., 14/04/2026).");
                dateInput = input.getString("Preferred event date (dd/mm/yyyy): ");
            }

            date = df.parse(dateInput);

            Date now = new Date();
            if (date.before(now)) {
                System.out.println("Event date must be in the future! Order failed.");
                return;
            }

        } catch (Exception e) {
            System.out.println("Invalid date format! Order failed.");
            return;
        }

        Order o = new Order();
        o.setOrderCode(orders.generateId(cusId, menuId));
        o.setCustomerId(cusId);
        o.setMenuId(menuId);
        o.setNumOfTables(tables);
        o.setEventDate(date);

        if (orders.isDuplicate(o)) {
            System.out.println("Duplicate data!");
            return;
        }

        orders.addOrder(o);
        System.out.println("Order success!");

        printOrderBill(o);
    }

    // 6. Update Order
    public void updateOrder() {
        boolean continueUpdateOrder = true;

        do {
            String id = input.getString("Enter Order ID: ");
            Order o = orders.find(id);

            if (o == null) {
                System.out.println("This Order does not exist.");
                return;
            }

            String menuId = o.getMenuId();
            int tables = o.getNumOfTables();
            Date date = o.getEventDate();

            String inputMenu = input.getString("Enter Code of SetMenu: ");
            if (!inputMenu.isEmpty()) {
                if (menus.exists(inputMenu)) {
                    menuId = inputMenu;
                } else {
                    System.out.println("Menu not exist! Keep old data");
                }
            }

            String inputTables = input.getString("Enter new number of tables: ");

            if (!inputTables.isEmpty()) {
                try {
                    int newTables = Integer.parseInt(inputTables);
                    if (newTables > 0) {
                        tables = newTables;
                    } else {
                        System.out.println("Number of tables must be > 0. Keep old data.");
                    }
                } catch (Exception e) {
                    System.out.println("Invalid number. Keep old data.");
                }
            }

            SimpleDateFormat df = new SimpleDateFormat("dd/MM/yyyy");
            df.setLenient(false);
            String dateInput = input.getString("Preferred event date (dd/mm/yyyy): ");

            if (!dateInput.isEmpty()) {
                try {

                    if (!dateInput.matches("^\\d{2}/\\d{2}/\\d{4}$")) {
                        System.out.println("Invalid format! Please use dd/mm/yyyy (e.g., 14/04/2026). Keep old data");
                        return;
                    }

                    Date newDate = new Date();

                    newDate = df.parse(dateInput);

                    Date now = new Date();
                    
                    
                    if (newDate.before(now)) {
                        System.out.println("Event date must be in the future! Keep old data");
                        return;
                    }

                    date = newDate;

                } catch (Exception e) {
                    System.out.println("Invalid date format! Keep old data.");
                }
            };

            o.setMenuId(menuId);
            o.setNumOfTables(tables);
            o.setEventDate(date);
            orders.save();

            System.out.println("\nOrder updated");

            String choice = input.getString("Do you want to continue adding another customer? (Y/N):", Acceptable.CONTINUE_ADDING_CUS_VALID);

            if (choice.equalsIgnoreCase("N")) {
                continueUpdateOrder = false;
            }
        } while (continueUpdateOrder);

    }

    // 7. Save
    public void saveAll() {
        customers.save();
        orders.save();
        System.out.println("\nSaved");
    }

    // 8. Display
    public void displayAll() {
        System.out.println("1. Customers\n2. Orders");
        int c = input.getInt("Choose: ");
        if (c == 1) {
            customers.showAll();
        } else {
            orders.showAll(menus);
        }
    }

    //Order bill
    public void printOrderBill(Order o) {
        Customer c = customers.findById(o.getCustomerId());

        model.SetMenu m = menus.get(o.getMenuId());

        double totalCost = o.getNumOfTables() * m.getPrice();
        SimpleDateFormat df = new SimpleDateFormat("dd/MM/yyyy");

        System.out.println("------------------------------------------------------------------");
        System.out.printf("Customer order information [Order ID: %s]\n", o.getOrderCode());
        System.out.println("------------------------------------------------------------------");
        System.out.printf("Code             : %s\n", c.getId());
        System.out.printf("Customer name    : %s\n", c.getName());
        System.out.printf("Phone number     : %s\n", c.getPhone());
        System.out.printf("Email            : %s\n", c.getEmail());
        System.out.println("------------------------------------------------------------------");
        System.out.printf("Code of Set Menu: %s\n", m.getMenuId());
        System.out.printf("Set menu name    : %s\n", m.getMenuName());
        System.out.printf("Event date       : %s\n", df.format(o.getEventDate()));
        System.out.printf("Number of tables : %d\n", o.getNumOfTables());
        System.out.printf("Price            : %,.0f Vnd\n", m.getPrice());
        System.out.println("Ingredients:");

        System.out.println(m.getIngredients().replace("\"", "").replace("#", "\n"));
        System.out.println("------------------------------------------------------------------");
        System.out.printf("Total cost       : %,.0f Vnd\n", totalCost);
        System.out.println("------------------------------------------------------------------");
    }
}
