package dungnt;

import java.util.*;

class Product {
    String ID; //not null
    String name; //not null
    double price; // not null
    int stock; // not null
    int discount = 0; // 0->100

    public Product(String ID, String name, double price, int stock, int discount) {
        this.ID = ID;
        this.name = name;
        this.price = price;
        this.stock = stock;
        this.discount = discount;
    }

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

    public void setDiscount(int discount) {
        this.discount = discount;
    }
}

public class App {
    //    show menu
    public static void showMenu() {
        System.out.println("----------------MENU----------------");
        System.out.println(">> 1: Thêm sản phẩm");
        System.out.println(">> 2: Cập nhật thông tin sản phẩm theo SKU");
        System.out.println(">> 3: Xóa sản phẩm");
        System.out.println(">> 4: Tìm kiếm sản phẩm theo từ khóa");
        System.out.println(">> 5: Sắp xếp theo giá và hiển thị thông tin bảng sản phẩm");
        System.out.println(">> 6: Xuất kho");
        System.out.println(">> 7: Thoát");
    }

    //show title line
    public static void showTitleLine() {
        System.out.printf("%-10s%-10s%-18s%-18s%-10s%-10s%-20s%-20s\n", "SKU", "ID", "NAME", "PRICE ORIGIN", "STOCK", "DISCOUNT", "UNIT PRICE", "STOCK PRICE");
    }

    // show product info
    public static void showProductInfo(String SKU, Product p) {
        System.out.printf("%-10s%-10s%-18s%-18.2f%-10d%-10d%-20.2f%-20.2f\n", SKU, p.ID, p.name, p.price, p.stock, p.discount, calcDiscountedUnitPrice(p), calcDiscountedStockValue(p));
    }

    //add new product
    public static void addProduct(HashMap<String, Product> data, Product p) throws IllegalArgumentException {
        if (data.containsKey("SKU-" + p.ID)) throw new IllegalArgumentException("SKU đã tồn tại!");
        data.put("SKU-" + p.ID, p);
    }

    //    search product by SKU
    public static Product searchBySKU(HashMap<String, Product> data, String SKU) {
        return data.get(SKU.trim().toUpperCase());
    }

    //    update product info
    public static boolean updateProductInfo(Product p, String name, double price, int stock, int discount) {
        if (!(name.isEmpty())) p.setName(name);
        if (price != -1) {
            if (price < 0) throw new IllegalArgumentException(">> Giá mới không hợp lệ!");
            p.setPrice(price);
        }
        if (stock != -1) {
            if (stock < 0) throw new IllegalArgumentException(">> Tồn kho mới không hợp lệ!");
            p.setStock(stock);
        }
        if (discount != -1) {
            if (discount < 0 || discount > 100) throw new IllegalArgumentException(">> Giảm giá mới không hợp lệ!");
            p.setDiscount(discount);
        }
        return true;
    }

    //   search product by keyword
    public static HashMap<String, Product> searchByKeyword(HashMap<String, Product> data, String keyWord) {
        HashMap<String, Product> res = new HashMap<>();
        for (Map.Entry<String, Product> e : data.entrySet()) {
            if (e.getKey().toUpperCase().contains(keyWord)) res.put(e.getKey(), e.getValue());
            else if (e.getValue().name.toUpperCase().contains(keyWord)) res.put(e.getKey(), e.getValue());
        }
        return res;
    }

    //    calculate unit price after discount
    public static double calcDiscountedUnitPrice(Product p) {
        return p.price - (p.price * p.discount / 100);
    }

    //    calculate stock value after discount
    public static double calcDiscountedStockValue(Product p) {
        return calcDiscountedUnitPrice(p) * p.stock;
    }

    //    export stock
    public static void exportStock(HashMap<String, Product> data, String SKU, int quantity) {
        if (SKU == null || SKU.trim().isEmpty())
            throw new IllegalArgumentException(">> Mã SKU không được phép để trống!");
        if (quantity <= 0) throw new IllegalArgumentException(">> Xuất phải lớn hơn 0!");
        Product p = searchBySKU(data, SKU);
        if (p == null) throw new IllegalArgumentException(">> Sản phẩm không tồn tại!");
        if (p.stock == 0) throw new IllegalStateException(">> Sản phẩm đã hết tồn kho, không thể xuất!");
        if (quantity > p.stock) throw new IllegalArgumentException(">> Xuất không được phép vượt tồn!");
        p.setStock(p.stock - quantity);
    }

    //    readNonEmptyString
    public static String readNonEmptyString(Scanner sc, String prompt1, String prompt2) {
        System.out.print(prompt1);
        String s = sc.nextLine().trim();
        if (s == null || s.trim().isEmpty()) {
            System.out.println(prompt2);
            return readNonEmptyString(sc, prompt1, prompt2);
        }
        return s;
    }

    //    readIntInRange
    public static int readIntInRange(Scanner sc, String prompt, int min, int max) {
        int n = 0;
        try {
            System.out.print(prompt);
            n = Integer.parseInt(sc.nextLine().trim());
            if (n < min || n > max) {
                System.out.printf(">> Vui lòng nhập số nguyên trong khoảng [%d, %d]!\n", min, max);
                return readIntInRange(sc, prompt, min, max);
            }
        } catch (NumberFormatException e) {
            System.out.println(">> Vui lòng nhập số nguyên!");
            return readIntInRange(sc, prompt, min, max);
        }
        return n;
    }

    //    readDoubleMin
    public static double readDoubleMin(Scanner sc, String prompt, double min) {
        double n = 0;
        try {
            System.out.print(prompt);
            n = Double.parseDouble(sc.nextLine().trim());
            if (n < min) {
                System.out.printf(">> Vui lòng nhập số > %.2f!\n", min);
                return readDoubleMin(sc, prompt, min);
            }
        } catch (NumberFormatException e) {
            System.out.println(">> Vui lòng nhập số!");
            return readDoubleMin(sc, prompt, min);
        }
        return n;
    }

    //    readOptionalIntMin
    public static int readOptionalIntMin(Scanner sc, String prompt, int min) {
        try {
            System.out.print(prompt);
            String s = sc.nextLine().trim();
            if (s == null || s.isEmpty()) {
                return -1;
            } else if (Integer.parseInt(s) < min) {
                System.out.printf(">> Vui lòng nhập số nguyên >=  %d!\n", min);
                return readOptionalIntMin(sc, prompt, min);
            }
            return Integer.parseInt(s);
        } catch (NumberFormatException e) {
            System.out.println(">> Vui lòng nhập số nguyên!");
            return readOptionalIntMin(sc, prompt, min);
        }
    }

    //    readOptionalIntRange
    public static int readOptionalIntRange(Scanner sc, String prompt, int min, int max) {
        try {
            System.out.print(prompt);
            String s = sc.nextLine().trim();
            if (s == null || s.isEmpty()) {
                return -1;
            } else if (Integer.parseInt(s) < min || Integer.parseInt(s) > max) {
                System.out.printf(">> Vui lòng nhập số nguyên trong khoảng [%d, %d]!\n", min, max);
                return readOptionalIntRange(sc, prompt, min, max);
            }
            return Integer.parseInt(s);
        } catch (NumberFormatException e) {
            System.out.println(">> Vui lòng nhập số nguyên!");
            return readOptionalIntRange(sc, prompt, min, max);
        }
    }

    //    readOptionalDoubleMin
    public static double readOptionalDoubleMin(Scanner sc, String prompt, double min) {
        try {
            System.out.print(prompt);
            String s = sc.nextLine().trim();
            if (s == null || s.isEmpty()) {
                return -1;
            } else if (Double.parseDouble(s) < min) {
                System.out.printf(">> Vui lòng nhập số lớn hơn %.2f!\n", min);
                return readOptionalDoubleMin(sc, prompt, min);
            }
            return Double.parseDouble(s);
        } catch (NumberFormatException e) {
            System.out.println(">> Vui lòng nhập số!");
            return readOptionalDoubleMin(sc, prompt, min);
        }
    }

    //    MAIN
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice;
        HashMap<String, Product> data = new HashMap<>();
        data.put("SKU-SP01", new Product("SP01", "San pham 01", 50000, 23, 15));
        data.put("SKU-SP02", new Product("SP02", "San pham 02", 23000, 16));
        data.put("SKU-SP03", new Product("SP03", "San pham 03", 32000, 40, 20));
        data.put("SKU-SP04", new Product("SP04", "San pham 04", 86000, 58, 45));

        label1:
        do {
            showMenu();
            try {
                choice = readIntInRange(sc, ">> Vui lòng nhập lựa chọn của bạn: ", 1, 7);
                switch (choice) {
                    case 1 -> {
                        try {
                            String ID = readNonEmptyString(sc, ">> Nhập mã sản phẩm: ", ">> Mã sản phẩm không được để trống!").toUpperCase();
                            String name = readNonEmptyString(sc, "Nhập tên sản phẩm: ", ">> Tên sản phẩm không được để trống!").trim();
                            double price = readDoubleMin(sc, "Nhập giá sản phẩm: ", 0);
                            int stock = readIntInRange(sc, "Nhập tồn kho sản phẩm: ", 0, Integer.MAX_VALUE);
                            int discount = readIntInRange(sc, "Nhập giảm giá của sản phẩm: ", 0, 100);
                            addProduct(data, new Product(ID, name, price, stock, discount));
                            System.out.println(">> Thêm sản phẩm thành công!");
                        } catch (IllegalArgumentException e) {
                            System.out.println(e.getMessage());
                        }
                    }
                    case 2 -> {
                        String SKU = readNonEmptyString(sc, "Nhập mã SKU của sản phẩm: ", ">> Mã SKU không được trống!").toUpperCase();
                        Product p = searchBySKU(data, SKU);
                        if (p != null) {
                            System.out.print("Nhập tên mới (Enter để bỏ qua): ");
                            String name = sc.nextLine().trim();
                            double price = readOptionalDoubleMin(sc, "Nhập giá mới (Enter để bỏ qua): ", 0);
                            int stock = readOptionalIntMin(sc, "Nhập tồn kho mới (Enter để bỏ qua): ", 0);
                            int discount = readOptionalIntRange(sc, "Nhập giảm giá mới (Enter để bỏ qua): ", 0, 100);
                            try {
                                if (updateProductInfo(p, name, price, stock, discount))
                                    System.out.println(">> Cập nhật thông tin sản phẩm thành công!");
                            } catch (NumberFormatException e) {
                                System.out.println("Vui lòng nhập số cho giá, tồn kho và giảm giá!");
                            } catch (IllegalArgumentException e) {
                                System.out.println(e.getMessage());
                            }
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
                        try {
                            String SKU = readNonEmptyString(sc, ">> Nhập mã SKU của sản phẩm cần xuất: ", ">> Mã SKU không được để trống!").toUpperCase();
                            int quantity = readIntInRange(sc, ">> Nhập số lượng cần xuất: ", 1, Integer.MAX_VALUE);
                            exportStock(data, SKU, quantity);
                            System.out.printf(">> Xuất thành công %s sản phẩm có mã %s\n", quantity, SKU);
                        } catch (IllegalArgumentException | IllegalStateException e) {
                            System.out.println(e.getMessage());
                        }
                    }
                    case 7 -> {
                        System.out.println(">> Kết thúc chương trình!");
                        break label1;
                    }
                    default -> {
                    }
                }
            } catch (NumberFormatException e) {
                System.out.println(">> Vui lòng nhập số!");
                continue;
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
                continue;
            }

        } while (true);


    }
}
