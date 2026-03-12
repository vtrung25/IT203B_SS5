
import exception.InvalidProductException;
import model.Product;

import java.util.ArrayList;
import java.util.List;

public class MenuService {

    private List<Product> list = new ArrayList<>();

    public void addItem(Product item) throws InvalidProductException {

        if (item == null) {
            throw new InvalidProductException("Sản phẩm không hợp lệ");
        }

        if (item.getName() == null || item.getName().trim().isEmpty()) {
            throw new InvalidProductException("Tên sản phẩm không hợp lệ");
        }

        for (Product i : list) {
            if (i.getName().equalsIgnoreCase(item.getName())) {
                throw new InvalidProductException("Món sản phẩm tồn tại");
            }
        }

        list.add(item);
    }

    public void removeItem() {


        for (Product item : list) {
            if (item.getQuantity() == 0) {
                list.remove(item);
            }
        }

    }

    public List<Product> search(String keyword) {

        List<Product> result = new ArrayList<>();

        if (keyword == null || keyword.trim().isEmpty()) {
            return result;
        }

        for (Product item : list) {
            if (item.getName().toLowerCase().contains(keyword.toLowerCase())) {
                result.add(item);
            }
        }

        return result;
    }

    public void displayMenu() {

        if (list.isEmpty()) {
            System.out.println("Menu đang trống");
            return;
        }

        System.out.println("ID | Tên                 |    Giá   | Qty   | Category       ");
        System.out.println("----------------------------------------------------------------");
        list.forEach(System.out::println);
    }

    public List<Product> getMenu() {
        return list;
    }
}