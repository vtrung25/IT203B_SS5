import model.Product;
import exception.InvalidProductException;

import java.util.Scanner;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);
    private static final MenuService menuService = new MenuService();

    public static void main(String[] args) {
        boolean running = true;
        while (running) {
            System.out.println("""
                    ===== MENU MANAGEMENT =====
                    1. Add item
                    2. Remove item
                    3. Search item
                    4. Show menu
                    0. Exit
                    """);
            System.out.print("Lựa chọn của bạn: ");
            String choice = scanner.nextLine().trim();
            switch (choice) {
                case "1" -> addItem();
                case "2" -> removeItem();
                case "3" -> searchItem();
                case "4" -> menuService.displayMenu();
                case "0" -> {
                    running = false;
                    System.out.println("Thoát chương trình. Tạm biệt!");
                }
                default -> System.out.println("Lựa chọn không hợp lệ. Thử lại.");
            }
        }
    }

    private static void addItem() {
        try {
            System.out.print("Nhập id sản phẩm: ");
            int id = Integer.parseInt(scanner.nextLine().trim());

            System.out.print("Nhập tên sản phẩm: ");
            String name = scanner.nextLine().trim();

            System.out.print("Nhập giá sản phẩm: ");
            double price = Double.parseDouble(scanner.nextLine().trim());

            System.out.print("Nhập số lượng: ");
            int quantity = Integer.parseInt(scanner.nextLine().trim());

            System.out.print("Nhập category: ");
            String category = scanner.nextLine().trim();

            Product product = new Product(id, name, price, quantity, category);
            menuService.addItem(product);
            System.out.println("Thêm sản phẩm thành công!");
        } catch (InvalidProductException e) {
            System.out.println("Lỗi: " + e.getMessage());
        }
    }

    private static void removeItem() {
        System.out.print("Nhập tên sản phẩm cần xóa: ");
        String name = scanner.nextLine().trim();
        boolean removed = menuService.getMenu().removeIf(p -> p.getName().equalsIgnoreCase(name));
        if (removed) {
            System.out.println("Đã xóa sản phẩm: " + name);
        } else {
            System.out.println("Không tìm thấy sản phẩm để xóa.");
        }
    }

    private static void searchItem() {
        System.out.print("Nhập từ khóa tìm kiếm: ");
        String keyword = scanner.nextLine().trim();
        var results = menuService.search(keyword);
        if (results.isEmpty()) {
            System.out.println("Không tìm thấy sản phẩm nào.");
        } else {
            System.out.println("Kết quả tìm kiếm:");
            results.forEach(System.out::println);
        }
    }
}
