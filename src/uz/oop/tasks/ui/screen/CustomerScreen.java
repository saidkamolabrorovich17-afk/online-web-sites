package uz.oop.tasks.ui.screen;

import uz.oop.tasks.model.Cart;
import uz.oop.tasks.model.Customer;
import uz.oop.tasks.model.Product;
import uz.oop.tasks.store.ProductStore;
import uz.oop.tasks.text.MenuText;

import java.util.List;
import java.util.Scanner;

public class CustomerScreen {
    ProductStore productStore = new ProductStore();
    Cart cart = new Cart(productStore);

    public class Colors {

        public static final String RED = "\u001B[31m";
        public static final String GREEN = "\u001B[32m";
        public static final String YELLOW = "\u001B[33m";
        public static final String BLUE = "\u001B[34m";
        public static final String WHITE = "\u001B[37m";
        public static final String RESET = "\u001B[0m";
    }

    public CustomerScreen() {
        productStore.sampleDate();
    }

    StartScreen screen = new StartScreen();

    private final Customer customer = new Customer("customer", "1234", "Neymar JR de Santos");
    static Scanner scanner = new Scanner(System.in);


    public void run(){
        mainMenu();
    }

    private void mainMenu() {
        checkCustomer();
    }

    private void checkCustomer() {
        System.out.print("Login: ");
        String login = scanner.nextLine();

        System.out.print(Colors.WHITE + "Parol: " + Colors.RESET);
        String parol = scanner.nextLine();

        if (login.equals(customer.getUserName()) &&
                parol.equals(customer.getPassword())) {

            System.out.println(Colors.GREEN + "Xush kelibsiz !" + customer.getFullName() + Colors.RESET);
            customerMenu();

        } else {
            System.out.println(Colors.RED + "Login yoki parol noto'g'ri!" + Colors.RESET);
        }
    }

    private void customerMenu() {
        while (true){

            System.out.println(MenuText.CUSTOMER_TEXT);
            System.out.print("Tanlang: ");
            int input = handleMenuInput();

            switch (input){
                case 1:
                    productStore.all();
                    break;
                case 2:
                    scanner.nextLine();

                    System.out.print("Qidiruv so'zi: ");
                    String key = scanner.nextLine();

                    List<Product> found = productStore.search(key);
                    productStore.showProducts(found);
                    break;
                case 3:
                    productStore.all();

                    System.out.print("Maxsulot ID: ");
                    long id = scanner.nextLong();

                    System.out.print("Miqdori: ");
                    int quantity = scanner.nextInt();

                    cart.add(id, quantity);
                    break;
                case 4:
                    cart.showCart();
                    break;
                case 5:
                    cart.showCart();

                    System.out.print("Maxsulot ID: ");
                    long id1 = scanner.nextLong();

                    System.out.print("Yangi miqdor: ");
                    int restock = scanner.nextInt();

                    cart.restock(id1, restock);
                    break;
                case 6:
                    scanner.nextLine();

                    productStore.all();

                    System.out.print("Maxsulot ID: ");
                    long id2 = scanner.nextLong();

                    productStore.remove(id2);
                    break;
                case 7:
                    // ...
                    break;
                case 8:
                    // ...
                    break;
                case 0:
                    screen.mainMenu();
                default:
                    handleMenuInput();
            }
        }
    }


    private void exit(){
        System.exit(0);
    }

    private int handleMenuInput() {
        try {
            return scanner.nextInt();
        } catch (Exception e) {
            scanner.nextLine();
            System.out.println("Noto'g'ri raqam !");
            return -1;
        }
    }
}
