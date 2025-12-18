package taskOOP.task3;

import java.util.ArrayList;
import java.util.List;

public class ShoppingCart {
    List<CartItem> items = new ArrayList<>();

   public void addItem(Product p, int qty) {
        items.add(new CartItem(p, qty));
    }

   public double getTotalPrice() {
        double total = 0;
        for (CartItem item : items) {
            total += item.getPrice();
        }
        return total;
    }
}
