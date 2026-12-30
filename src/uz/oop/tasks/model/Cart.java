
package uz.oop.tasks.model;

import uz.oop.tasks.store.ProductStore;
import java.util.ArrayList;
import java.util.List;

public class Cart {

    private final ProductStore productStore;
    private final List<CartItem> cartItems = new ArrayList<>();

    public Cart(ProductStore productStore) {
        this.productStore = productStore;
    }

    public void add(long id, int quantity) {

        Product p = productStore.findById(id);

        if (p == null) {
            System.out.println("Mahsulot topilmadi!");
            return;
        }

        if (quantity <= 0) {
            System.out.println("Miqdor noto'g'ri!");
            return;
        }

        for (CartItem item : cartItems) {

            if (item.getProduct().getId() == id) {

                item.setQuantity(item.getQuantity() + quantity);

                System.out.println("Mahsulot miqdori oshirildi!");
                return;
            }
        }

        cartItems.add(new CartItem(p, quantity));

        System.out.println("Mahsulot savatga qo'shildi!");
    }

    public void removeProduct(long id) {

        for (int i = 0; i < cartItems.size(); i++) {

            if (cartItems.get(i).getProduct().getId() == id) {

                cartItems.remove(i);

                System.out.println("Mahsulot o'chirildi!");
                return;
            }
        }

        System.out.println("Mahsulot savatda topilmadi!");
    }

    public void showCart() {

        if (cartItems.isEmpty()) {
            System.out.println("Savatingiz bo'sh!");
            return;
        }

        double grandTotal = 0;

        System.out.printf("%-5s %-15s %-10s %-15s%n",
                "ID", "Nomi", "Miqdori", "Jami narx");

        System.out.println("-----------------------------------------------");

        for (CartItem item : cartItems) {

            Product p = item.getProduct();

            double total = p.getPrice() * item.getQuantity();

            grandTotal += total;

            System.out.printf("%-5d %-15s %-10d %-15.0f%n",
                    p.getId(),
                    p.getName(),
                    item.getQuantity(),
                    total);
        }

        System.out.println("-----------------------------------------------");
        System.out.println("Umumiy summa: " + grandTotal + " so'm");
    }

    public void restock(long id, int quantity) {

        for (CartItem item : cartItems) {

            if (item.getProduct().getId() == id) {

                if (quantity <= 0) {
                    System.out.println("Miqdor noto'g'ri!");
                    return;
                }

                item.setQuantity(quantity);

                System.out.println("Miqdor o'zgartirildi!");
                return;
            }
        }

        System.out.println("Mahsulot savatda topilmadi!");
    }

    public double getTotalPrice() {

        double total = 0;

        for (CartItem item : cartItems) {
            total += item.getProduct().getPrice() * item.getQuantity();
        }

        return total;
    }
}
