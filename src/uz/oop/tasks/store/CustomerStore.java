package uz.oop.tasks.store;

import uz.oop.tasks.model.Product;
import java.util.List;

public class CustomerStore {
    private final ProductStore productStore;

    public CustomerStore(ProductStore productStore) {
        this.productStore = productStore;
    }

    public void all() {
        productStore.all();
    }

    public List<Product> search(String name) {
        return productStore.search(name);
    }

    public void showProducts(List<Product> products) {
        productStore.showProducts(products);
    }
}
