/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package dto;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import model.Customer;
import tool.FileUtils;

/**
 *
 * @author ACER
 */
public class Customers extends ArrayList<Customer> {

    private final String file = "customers.dat";

    public Customer findById(String id) {
        for (Customer c : this) {
            if (c.getId().equalsIgnoreCase(id)) {
                return c;
            }
        }
        return null;
    }

    public void addCustomer(Customer c) {
        add(c);
        save();
    }

    public void updateCustomer(Customer c) {
        save();
    }

    public List<Customer> searchByName(String name) {
        List<Customer> result = new ArrayList<>();
        for (Customer c : this) {
            if (c.getName().toLowerCase().contains(name.toLowerCase())) {
                result.add(c);
            }
        }
        if (result.isEmpty()) {
            System.out.println("No one matches the search criteria!");
            return result;
        }

//        result.sort(Comparator.comparing(Customer::getName));
        Collections.sort(result, new Comparator<Customer>() {
            @Override
            public int compare(Customer c1, Customer c2) {
                return c1.getName().compareToIgnoreCase(c2.getName());
            }
        });

        System.out.println("Matching Customers: " + name);
        System.out.println("--------------------------------------------------------------------------------");
        System.out.printf("%-8s | %-25s | %-13s | %s\n",
                "Code", "Customer Name", "Phone", "Email");
        System.out.println("--------------------------------------------------------------------------------");

        for (Customer c : result) {
            System.out.println(c.toString());
        }

        System.out.println("--------------------------------------------------------------------------------");

        return result;
    }

    public boolean isEmailExists(String email, String currentId) {
        for (Customer c : this) {
            if (c.getEmail().contains(email) && !c.getId().equals(currentId)) {
                return true;
            }
        }
        return false;
    }

    public void showAll() {
        if (this.isEmpty()) {
            System.out.println("No customer data in the system!");
            return;
        }

//        Collections.sort(this, new Comparator<Customer>() {
//            @Override
//            public int compare(Customer c1, Customer c2) {
//                return c1.getName().compareToIgnoreCase(c2.getName());
//            }
//        });
        this.sort((c1, c2) -> c1.getName().compareTo(c2.getName()));
        // In đường kẻ ngang trên cùng
        System.out.println("------------------------------------------------------------------------------------------");

        // In tiêu đề cột (Phải khớp độ rộng với toString)
        System.out.printf("%-8s | %-25s | %-13s | %s\n",
                "Code", "Customer Name", "Phone", "Email");

        // In đường kẻ phân cách tiêu đề
        System.out.println("------------------------------------------------------------------------------------------");

        // In danh sách dữ liệu
        for (Customer c : this) {
            System.out.println(c.toString());
        }

        // In đường kẻ ngang dưới cùng
        System.out.println("------------------------------------------------------------------------------------------");
    }

    public void load() {
        addAll(FileUtils.readFile(file));
    }

    public void save() {
        FileUtils.saveFile(this, file);
    }
}
