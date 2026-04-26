/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package dto;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import model.Order;
import tool.FileUtils;

/**
 *
 * @author ACER
 */
public class Orders extends ArrayList<Order> {

    private final String file = "feast_order_service.dat";

    public String generateId(String cusId, String menuId) {
//        return new SimpleDateFormat("yyyyMMddHHmmss").format(new Date());
        String newOrderId = cusId + menuId;
          return newOrderId;
    }

    public boolean isDuplicate(Order o) {
        for (Order x : this) {
            if (x.getCustomerId().equals(o.getCustomerId())
                    && x.getMenuId().equals(o.getMenuId())
                    && x.getEventDate().equals(o.getEventDate())) {
                return true;
            }
        }
        return false;
    }

    public void addOrder(Order o) {
        add(o);
        save();
    }

    public Order find(String id) {
        for (Order o : this) {
            if (o.getOrderCode().equals(id)) {
                return o;
            }
        }
        return null;
    }

    public void showAll(SetMenus menus) {
        if (this.isEmpty()) {
            System.out.println("No orders data in the system!");
            return;
        }
        
        this.sort((o1, o2) -> o1.getEventDate().compareTo(o2.getEventDate()));

        // Mở rộng đường kẻ ngang vì bảng giờ đã dài hơn
        System.out.println("---------------------------------------------------------------------------------------------------------------------------------------");
        // Tiêu đề bảng: Thêm Menu Name và Price
        System.out.printf("%-15s | %-10s | %-10s | %-25s | %-12s | %-6s | %-13s | %s\n",
                "Order Code", "Cust. ID", "Menu ID", "Menu Name", "Event Date", "Tables", "Price", "Total Cost");
        System.out.println("---------------------------------------------------------------------------------------------------------------------------------------");

        for (Order o : this) {
            model.SetMenu m = menus.get(o.getMenuId());
            double price = (m != null) ? m.getPrice() : 0;
            double total = price * o.getNumOfTables();
            String menuName = (m != null) ? m.getMenuName() : "N/A";

            // Ghép các thông tin lại theo thứ tự tiêu đề
            System.out.printf("%-15s | %-10s | %-10s | %-25s | %-12s | %-6d | %,.0f Vnd | %,.0f Vnd\n",
                    o.getOrderCode(),
                    o.getCustomerId(),
                    o.getMenuId(),
                    menuName,
                    new SimpleDateFormat("dd/MM/yyyy").format(o.getEventDate()),
                    o.getNumOfTables(),
                    price,
                    total);
        }
        System.out.println("---------------------------------------------------------------------------------------------------------------------------------------");
    }

    public void load() {
        addAll(FileUtils.readFile(file));
    }

    public void save() {
        FileUtils.saveFile(this, file);
    }
}
