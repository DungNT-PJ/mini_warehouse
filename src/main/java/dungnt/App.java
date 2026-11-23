package dungnt;

import java.util.*;

class Product {
    String ID;
    String name;
    double price;
    int stock;

    public Product(String ID, String name, double price, int stock) {
        this.ID = ID;
        this.name = name;
        this.price = price;
        this.stock = stock;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }
}

public class App {
    public static void showMenu() {
        System.out.println("----------------MENU----------------");
        System.out.println(">> 1: Thêm sản phẩm");
        System.out.println(">> 2: Cập nhật thông tin sản phẩm theo SKU");
        System.out.println(">> 3: Xóa sản phẩm");
        System.out.println(">> 4: Tìm kiếm sản phẩm theo từ khóa");
        System.out.println(">> 5: Sắp xếp theo giá và hiển thị thông tin bảng sản phẩm");
        System.out.println(">> 6: Thoát");
    }

    public static void showTitleLine() {
        System.out.printf("%-10s%-10s%-18s%-18s%-10s\n", "SKU", "ID", "NAME", "PRICE", "STOCK");
    }

    public static void showProductInfo(String SKU, Product p) {
        System.out.printf("%-10s%-10s%-18s%-18.2f%-10d\n", SKU, p.ID, p.name, p.price, p.stock);
    }

    public static void addProduct(HashMap<String, Product> data, Product p) {
        data.put("SKU-" + p.ID, p);
    }

    public static Product searchBySKU(HashMap<String, Product> data, String SKU) {
        return data.get(SKU.trim().toUpperCase());
    }

    public static boolean updateProductInfo(Product p, String name, double price, int stock) {
        if (!(name.isEmpty())) p.setName(name);
        if (price != -1) p.setPrice(price);
        if (stock != -1) p.setStock(stock);
        return true;
    }

    public static HashMap<String, Product> searchByKeyword(HashMap<String, Product> data, String keyWord) {
        HashMap<String, Product> res = new HashMap<>();
        for (Map.Entry<String, Product> e : data.entrySet()) {
            if (e.getKey().toUpperCase().contains(keyWord)) res.put(e.getKey(), e.getValue());
            else if (e.getValue().name.toUpperCase().contains(keyWord)) res.put(e.getKey(), e.getValue());
        }
        return res;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice;
        HashMap<String, Product> data = new HashMap<>();
        data.put("SKU-SP01", new Product("SP01", "San pham 01", 50000, 23));
        data.put("SKU-SP02", new Product("SP02", "San pham 02", 23000, 16));
        data.put("SKU-SP03", new Product("SP03", "San pham 03", 32000, 40));
        data.put("SKU-SP04", new Product("SP04", "San pham 04", 86000, 58));

        label1:
        do {
            showMenu();
            System.out.print("vui lòng nhập lựa chọn của bạn: ");
            choice = sc.nextInt();
            sc.nextLine();
            if (choice < 1 || choice > 6) System.out.println("Lựa chọn của bạn không hợp lệ!");
            else {
                switch (choice) {
                    case 1 -> {
                        System.out.print("Nhập mã sản phẩm: ");
                        String ID = sc.nextLine().trim().toUpperCase();
                        System.out.print("Nhập tên sản phẩm: ");
                        String name = sc.nextLine().trim();
                        System.out.print("Nhập giá sản phẩm: ");
                        double price = sc.nextDouble();
                        sc.nextLine();
                        System.out.print("Nhập tồn kho sản phẩm: ");
                        int stock = sc.nextInt();
                        sc.nextLine();
                        addProduct(data, new Product(ID, name, price, stock));
                        System.out.println(">> Thêm sản phẩm thành công!");
                    }
                    case 2 -> {
                        System.out.print("Nhập mã SKU của sản phẩm: ");
                        String SKU = sc.nextLine().trim().toUpperCase();
                        Product p = searchBySKU(data, SKU);
                        if (p != null) {
                            System.out.print("Nhập tên mới (Enter để bỏ qua): ");
                            String name = sc.nextLine();
                            System.out.print("Nhập giá mới (Enter để bỏ qua): ");
                            String price = sc.nextLine();
                            if (price.isEmpty()) price = "-1";
                            System.out.print("Nhập tồn kho mới (Enter để bỏ qua): ");
                            String stock = sc.nextLine();
                            if (stock.isEmpty()) stock = "-1";
                            if (updateProductInfo(p, name, Double.parseDouble(price), Integer.parseInt(stock)))
                                System.out.println(">> Cập nhật thông tin sản phẩm thành công!");
                        } else System.out.printf(">> Không tìm thấy sản phẩm có mã %s!\n", SKU);
                    }
                    case 3 -> {
                        System.out.print("Nhập mã SKU của sản phẩm cần xóa: ");
                        String SKU = sc.nextLine().trim().toUpperCase();
                        Product removed = data.remove(SKU);
                        if (removed != null) System.out.printf(">> Xóa thành công sản phẩm có mã %s!\n", SKU);
                        else System.out.printf(">> Không tìm thấy sản phẩm có mã %s để xóa!\n", SKU);
                    }
                    case 4 -> {
                        System.out.print("Nhập từ khóa tìm kiếm: ");
                        String keyWord = sc.nextLine().trim().toUpperCase();
                        HashMap<String, Product> res = searchByKeyword(data, keyWord);
                        System.out.printf("DANH SÁCH SẢN PHẨM THEO TỪ KHÓA %s\n", keyWord);
                        showTitleLine();
                        for (Map.Entry<String, Product> e : res.entrySet()) {
                            showProductInfo(e.getKey(), e.getValue());
                        }
                    }
                    case 5 -> {
                        showTitleLine();
                        List<Map.Entry<String, Product>> entries = new ArrayList<>(data.entrySet());
                        entries.sort(new Comparator<Map.Entry<String, Product>>() {
                            @Override
                            public int compare(Map.Entry<String, Product> p1, Map.Entry<String, Product> p2) {
                                return Double.compare(p1.getValue().price, p2.getValue().price);
                            }
                        });
                        for (Map.Entry<String, Product> e : entries) {
                            showProductInfo(e.getKey(), e.getValue());
                        }
                    }
                    case 6 -> {
                        System.out.println(">> Kết thúc chương trình!");
                        break label1;
                    }
                    default -> {
                    }
                }
            }
        } while (true);


    }
}
