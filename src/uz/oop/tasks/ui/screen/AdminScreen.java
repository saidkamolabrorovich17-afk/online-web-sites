package uz.oop.tasks.ui.screen;

import uz.oop.tasks.enums.ProductUnit;
import uz.oop.tasks.model.Admin;

import uz.oop.tasks.model.Product;
import uz.oop.tasks.store.ProductStore;
import uz.oop.tasks.text.MenuText;

import java.util.List;
import java.util.Scanner;

public class AdminScreen {

    static Scanner scanner = new Scanner(System.in);

    ProductStore productStore = new ProductStore();

    public class Colors {
        public static final String RED = "\u001B[31m";
        public static final String GREEN = "\u001B[32m";
        public static final String YELLOW = "\u001B[33m";
        public static final String BLUE = "\u001B[34m";
        public static final String WHITE = "\u001B[37m";
        public static final String RESET = "\u001B[0m";
    }

    public AdminScreen(){
        productStore.sampleDate();
    }

    StartScreen screen = new StartScreen();

    Admin admin = new Admin("admin", "1234", "Robert Lewandowski");

    public void run(){
        mainMenu();
    }

    public void mainMenu() {
        checkAdmin();
    }

    public void checkAdmin() {
        System.out.print("Login: ");
        String login = scanner.nextLine();

        System.out.print("Parol: ");
        String parol = scanner.nextLine();

        if (login.equals(admin.getUserName()) &&
                parol.equals(admin.getPassword())) {

            System.out.println(Colors.GREEN + "Xush kelibsiz !" + admin.getFullName() + Colors.RESET);
            adminMenu();

        } else {
            System.out.println(Colors.RED + "Login yoki parol noto'g'ri!" + Colors.RESET);
        }
    }

    public void adminMenu() {
        while (true){
            System.out.println(MenuText.ADMIN_TEXT);
            System.out.println("Tanlang: ");
            int input = handleMenuInput();

            switch (input){
                case 1:
                    productStore.all();
                    break;
                case 2:
                    scanner.nextLine();

                    System.out.print("Maxsulot nomi: ");
                    String name = scanner.nextLine();

                    List<Product> found = productStore.search(name);

                    productStore.showProducts(found);
                    break;

                case 3:
                    scanner.nextLine();

                    System.out.print("Mahsulot nomi: ");
                    String name1 = scanner.nextLine();

                    System.out.print("Mahsulot narxi: ");
                    double price = scanner.nextDouble();

                    System.out.println("O'lchov birligini tanlang:");
                    System.out.println("1. KG");
                    System.out.println("2. PIECE");
                    System.out.println("3. LITRE");

                    System.out.print("Tanlang: ");
                    int unitInput = scanner.nextInt();

                    ProductUnit unit = switch (unitInput) {
                        case 1 -> ProductUnit.KG;
                        case 2 -> ProductUnit.PIECE;
                        case 3 -> ProductUnit.LITRE;
                        default -> throw new IllegalArgumentException("Noto'g'ri birlik!");
                    };

                    System.out.print("Mahsulot qoldig'i: ");
                    double stock = scanner.nextDouble();

                    Product product = new Product(name1, price, unit, stock);

                    productStore.add(product);

                    System.out.println(Colors.GREEN + "Mahsulot muvaffaqiyatli qo'shildi!" + Colors.RESET);
                    break;
                case 4:
                    scanner.nextLine();

                    System.out.print("Mahsulot ID sini kiriting: ");
                    long id = scanner.nextLong();

                    System.out.print("Yangi narxni kiriting: ");
                    double newPrice = scanner.nextDouble();

                    productStore.updatePrice(id, newPrice);
                    break;
                case 5:
                    System.out.print("Maxsulot ID sini kiriting: ");
                    long id1 = scanner.nextLong();

                    System.out.print("Qo'shiladigan miqdor: ");
                    int restock = scanner.nextInt();

                    productStore.updateStock(id1, restock);
                    break;
                case 6:
                    System.out.print("Maxsulot ID sini kiriting: ");
                    long id2 = scanner.nextLong();

                    productStore.remove(id2);
                    break;
                case 0:
                    screen.mainMenu();
                default:
                    handleMenuInput();
            }

        }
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
