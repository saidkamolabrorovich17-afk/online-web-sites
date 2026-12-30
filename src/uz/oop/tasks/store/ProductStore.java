package uz.oop.tasks.store;

import uz.oop.tasks.enums.ProductUnit;
import uz.oop.tasks.model.Product;

import java.util.ArrayList;
import java.util.List;

public class ProductStore {
    ArrayList<Product> products = new ArrayList<>();

    public void sampleDate(){
        Product product = new Product("Olma", 12_000, ProductUnit.KG, 50);
        Product product2 = new Product("Non", 4_000, ProductUnit.PIECE, 200);
        Product product3 = new Product("Tuxum", 1_000, ProductUnit.PIECE, 100);
        Product product4 = new Product("Shakar", 17_000, ProductUnit.KG, 20);
        Product product5 = new Product("Suv", 12_000, ProductUnit.LITRE, 50);
        Product product6 = new Product("Rice", 22_000, ProductUnit.KG, 120);
        Product product7 = new Product("Shirinlik", 20_000, ProductUnit.KG, 10);
        Product product8 = new Product("Un", 120_000, ProductUnit.KG, 50);

        products.add(product);
        products.add(product2);
        products.add(product3);
        products.add(product4);
        products.add(product5);
        products.add(product6);
        products.add(product7);
        products.add(product8);
    }

    public Product findById(long id){
        for (Product product : products){
            if (id == product.getId()){
                return product;
            }
        }
        return null;
    }


    public void all() {
        System.out.printf("%-5s %-15s %-25s %-10s%n",
                "ID", "Nomi", "Narxi", "Qoldiq");

        System.out.println("----------------------------------------------------------");

        for (Product p : products) {
            String unit = switch (p.getProductUnit()) {
                case KG -> "kg";
                case PIECE -> "dona";
                case LITRE -> "litr";
            };

            System.out.printf("%-5d %-15s %,10.0f so'm/%-8s %-10.0f%n",
                    p.getId(),
                    p.getName(),
                    p.getPrice(),
                    unit,
                    p.getStock());
        }
    }


    public void add(Product product) {
        products.add(product);
    }

    public void remove(long id) {
        for (Product product : products){
            if (product.getId() == id){
                products.remove(product);
                System.out.println(product.getName() + " o'chirildi");
            }
        }
        System.out.println("Bunday ID li maxsulot topilmadi");
    }


    public List<Product> search(String name) {
        if (name == null || name.isBlank()) {
            throw new RuntimeException("Name is empty or null");
        }

        List<Product> found = new ArrayList<>();

        for (Product product : products) {
            if (product.getName().toLowerCase().contains(name.toLowerCase())) {
                found.add(product);
            }
        }

        return found;
    }

    public void updatePrice(long id, double newPrice) {
        for (Product product : products) {
            if (product.getId() == id) {
                product.setPrice(newPrice);
                System.out.println("Mahsulot narxi o'zgartirildi! \uD83E\uDD23");
                return;
            }
        }

        System.out.println("Bunday ID li mahsulot topilmadi!");
    }

    public void updateStock(long id, int restock) {
        for (Product product : products) {
            if (product.getId() == id) {
                product.setStock(restock);
                System.out.println("Maxsulot narxi ozgartirildi !");
                return;
            }
        }
        System.out.println("Bunday ID li maxsulot topilmadi !");
    }


    public void showProducts(List<Product> products) {
        System.out.printf("%-5s %-15s %-20s %-10s%n",
                "ID", "Nomi", "Narxi", "Qoldiq");

        System.out.println("-----------------------------------------------");

        for (Product p : products) {
            System.out.printf("%-5d %-15s %-20.0f %-10.0f%n",
                    p.getId(),
                    p.getName(),
                    p.getPrice(),
                    p.getStock());
        }
    }
}
