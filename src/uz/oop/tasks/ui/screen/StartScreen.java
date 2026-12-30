package uz.oop.tasks.ui.screen;

import uz.oop.tasks.text.MenuText;

import java.util.Scanner;

public class StartScreen {
    public class Colors {
        public static final String RED = "\u001B[31m";
        public static final String GREEN = "\u001B[32m";
        public static final String YELLOW = "\u001B[33m";
        public static final String BLUE = "\u001B[34m";
        public static final String WHITE = "\u001B[37m";
        public static final String RESET = "\u001B[0m";
    }

    static AdminScreen adminScreen = new AdminScreen();
    static CustomerScreen customerScreen = new CustomerScreen();
    static Scanner scanner = new Scanner(System.in);


    public void run() {
        mainMenu();
    }

    public void mainMenu() {
        System.out.println(Colors.BLUE + "=== ONLINE DO'KON ===" + Colors.RESET);
        System.out.println(MenuText.MAIN_MENU_TEXT);
        System.out.println(Colors.BLUE + "Demo: admin / 1234, customer / 1234" + Colors.RESET);
        System.out.print("Tanlang: ");

        handleMenu();
    }

    public void handleMenu() {
        while (true) {

            int input = handleMenuInput();

            switch (input) {
                case 1:
                    adminScreen.run();
                    break;
                case 2:
                    customerScreen.run();
                    break;
                case 0:
                    exit();
                    break;
                default:
                    handleMenuInput();

            }
        }
    }


    private void exit() {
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
