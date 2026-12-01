// add feature:
//1. export product data to file .txt
//2. read data from file .txt to program
//2. write user operation to log.txt

package dungnt;

import com.sun.net.httpserver.Authenticator;

import java.io.*;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.*;

class ProductV0 {
    String ID; //not null
    String name; //not null
    BigDecimal price; // not null
    int stock; // not null
    int discount = 0; // 0->100

    public ProductV0(String ID, String name, BigDecimal price, int stock, int discount) {
        this.ID = ID;
        this.name = name;
        this.price = price;
        this.stock = stock;
        this.discount = discount;
    }

    public ProductV0(String ID, String name, BigDecimal price, int stock) {
        this.ID = ID;
        this.name = name;
        this.price = price;
        this.stock = stock;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    public void setDiscount(int discount) {
        this.discount = discount;
    }

    public ProductV0 copy() {
        return new ProductV0(ID, name, price, stock, discount);
    }
}

class Log {
    String ID;
    String action;
    String content;
    ProductV0 objectBefore;
    ProductV0 objectAfter;
    String status;
    String time;

    public Log(String action, String content, ProductV0 objectBefore, ProductV0 objectAfter, String status) {
        this.ID = "LOG-" + LocalDateTime.now().toString();
        this.action = action;
        this.content = content;
        this.objectBefore = objectBefore;
        this.objectAfter = objectAfter;
        this.status = status;
        this.time = LocalDateTime.now().toString();
    }

    public Log(String action, String content, String status) {
        this.ID = "LOG-" + LocalDateTime.now().toString();
        this.action = action;
        this.content = content;
        this.objectBefore = null;
        this.objectAfter = null;
        this.status = status;
        this.time = LocalDateTime.now().toString();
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
        System.out.println(">> 7: Xuất dữ liệu sản phẩm ra file");
        System.out.println(">> 8: Tải dữ liệu sản phẩm");
        System.out.println(">> 9: Thoát");
    }

    //show title line
    public static void showTitleLine() {
        System.out.printf("%-10s%-10s%-18s%-18s%-10s%-10s%-20s%-20s\n", "SKU", "ID", "NAME", "PRICE ORIGIN", "STOCK", "DISCOUNT", "UNIT PRICE", "STOCK PRICE");
    }

    // show product info
    public static void showProductV0Info(String SKU, ProductV0 p) {
        System.out.printf("%-10s%-10s%-18s%-18.2f%-10d%-10d%-20.2f%-20.2f\n", SKU, p.ID, p.name, p.price, p.stock, p.discount, calcDiscountedUnitPrice(p), calcDiscountedStockValue(p));
    }

    //add new product
    public static void addProductV0(HashMap<String, ProductV0> data, ProductV0 p) throws IllegalArgumentException {
        if (data.containsKey("SKU-" + p.ID)) throw new IllegalArgumentException("SKU đã tồn tại!");
        data.put("SKU-" + p.ID, p);
    }

    //    search product by SKU
    public static ProductV0 searchBySKU(HashMap<String, ProductV0> data, String SKU) {
        return data.get(SKU.trim().toUpperCase());
    }

    //    update product info
    public static boolean updateProductV0Info(ProductV0 p, String name, BigDecimal price, int stock, int discount) {
        if (!(name.isEmpty())) p.setName(name);
        if (price.compareTo(BigDecimal.valueOf(-1)) != 0) {
            if (price.compareTo(BigDecimal.ZERO) < 0) throw new IllegalArgumentException(">> Giá mới không hợp lệ!");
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
    public static HashMap<String, ProductV0> searchByKeyword(HashMap<String, ProductV0> data, String keyWord) {
        HashMap<String, ProductV0> res = new HashMap<>();
        for (Map.Entry<String, ProductV0> e : data.entrySet()) {
            if (e.getKey().toUpperCase().contains(keyWord)) res.put(e.getKey(), e.getValue());
            else if (e.getValue().name.toUpperCase().contains(keyWord)) res.put(e.getKey(), e.getValue());
        }
        return res;
    }

    //    calculate unit price after discount
    public static BigDecimal calcDiscountedUnitPrice(ProductV0 p) {
        return p.price.subtract((p.price.multiply(BigDecimal.valueOf(p.discount)).divide(BigDecimal.valueOf(100), 2, RoundingMode.HALF_UP)));
    }

    //    calculate stock value after discount
    public static BigDecimal calcDiscountedStockValue(ProductV0 p) {
        return calcDiscountedUnitPrice(p).multiply(BigDecimal.valueOf(p.stock));
    }

    //    export stock
    public static void exportStock(HashMap<String, ProductV0> data, String SKU, int quantity) {
        if (SKU == null || SKU.trim().isEmpty())
            throw new IllegalArgumentException(">> Mã SKU không được phép để trống!");
        if (quantity <= 0) throw new IllegalArgumentException(">> Xuất phải lớn hơn 0!");
        ProductV0 p = searchBySKU(data, SKU);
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
    public static BigDecimal readBigDecimalMin(Scanner sc, String prompt, double min) {
        try {
            System.out.print(prompt);
            String s = sc.nextLine().trim();
            BigDecimal n = new BigDecimal(s);
            if (n.compareTo(BigDecimal.valueOf(min)) < 0) {
                System.out.printf(">> Vui lòng nhập số > %.2f!\n", min);
                return readBigDecimalMin(sc, prompt, min);
            }
            return n;
        } catch (NumberFormatException e) {
            System.out.println(">> Vui lòng nhập số!");
            return readBigDecimalMin(sc, prompt, min);
        }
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
    public static BigDecimal readOptionalBigDecimalMin(Scanner sc, String prompt, double min) {
        try {
            System.out.print(prompt);
            String s = sc.nextLine().trim();
            if (s == null || s.isEmpty()) {
                return new BigDecimal(-1);
            } else if (Double.parseDouble(s) < min) {
                System.out.printf(">> Vui lòng nhập số lớn hơn %.2f!\n", min);
                return readOptionalBigDecimalMin(sc, prompt, min);
            }
            return new BigDecimal(s);
        } catch (NumberFormatException e) {
            System.out.println(">> Vui lòng nhập số!");
            return readOptionalBigDecimalMin(sc, prompt, min);
        }
    }

    // write user operation to log.txt
    public static void writeLog(Log userLog) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("log.txt", true))) {
            writer.write("=========================================\n");
            writer.write(String.format("LOG ID: %s%n", userLog.ID));
            writer.write(String.format("TIME: %s%n", userLog.time));
            writer.write(String.format("ACTION: %s%n", userLog.action));
            writer.write(String.format("STATUS: %s%n", userLog.status));
            writer.write(String.format("CONTENT: %s%n", userLog.content));

            if (userLog.objectBefore != null) {
                writer.write("OBJECT BEFORE:\n");
                writer.write(String.format("ID: %s | Name: %s | Price: %.2f | Stock: %d | Discount: %d%n",
                        userLog.objectBefore.ID, userLog.objectBefore.name, userLog.objectBefore.price,
                        userLog.objectBefore.stock, userLog.objectBefore.discount));
            }
            if (userLog.objectAfter != null) {
                writer.write("OBJECT AFTER:\n");
                writer.write(String.format("ID: %s | Name: %s | Price: %.2f | Stock: %d | Discount: %d%n",
                        userLog.objectAfter.ID, userLog.objectAfter.name, userLog.objectAfter.price,
                        userLog.objectAfter.stock, userLog.objectAfter.discount));
            }
            writer.write("=========================================\n");
        } catch (IOException e) {
            System.out.println(">> Xảy ra lỗi khi ghi log: " + e.getMessage());
        }
    }

    //    MAIN
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice;
        HashMap<String, ProductV0> data = new HashMap<>();
//        data.put("SKU-SP01", new ProductV0("SP01", "San pham 01", 50000, 23, 15));
//        data.put("SKU-SP02", new ProductV0("SP02", "San pham 02", 23000, 16));
//        data.put("SKU-SP03", new ProductV0("SP03", "San pham 03", 32000, 40, 20));
//        data.put("SKU-SP04", new ProductV0("SP04", "San pham 04", 86000, 58, 45));

        label1:
        do {
            showMenu();
            try {
                choice = readIntInRange(sc, ">> Vui lòng nhập lựa chọn của bạn: ", 1, 9);
                switch (choice) {
                    case 1 -> {
                        try {
                            String ID = readNonEmptyString(sc, ">> Nhập mã sản phẩm: ", ">> Mã sản phẩm không được để trống!").toUpperCase();
                            String name = readNonEmptyString(sc, "Nhập tên sản phẩm: ", ">> Tên sản phẩm không được để trống!").trim();
                            BigDecimal price = readBigDecimalMin(sc, "Nhập giá sản phẩm: ", 0);
                            int stock = readIntInRange(sc, "Nhập tồn kho sản phẩm: ", 0, Integer.MAX_VALUE);
                            int discount = readIntInRange(sc, "Nhập giảm giá của sản phẩm: ", 0, 100);
                            ProductV0 newProductV0 = new ProductV0(ID, name, price, stock, discount);
                            addProductV0(data, newProductV0);
                            System.out.println(">> Thêm sản phẩm thành công!");
                            Log userLog = new Log("ADD_PRODUCT", "add product id = " + newProductV0.ID, newProductV0, newProductV0, "SUCCESS");
                            writeLog(userLog);
                        } catch (IllegalArgumentException e) {
                            Log userLog = new Log("ADD_PRODUCT", "add product", "FAIL");
                            writeLog(userLog);
                            System.out.println(e.getMessage());
                        }
                    }
                    case 2 -> {
                        String SKU = readNonEmptyString(sc, "Nhập mã SKU của sản phẩm: ", ">> Mã SKU không được trống!").toUpperCase();
                        ProductV0 p = searchBySKU(data, SKU);

                        if (p != null) {
                            ProductV0 pTemp = p.copy();
                            System.out.print("Nhập tên mới (Enter để bỏ qua): ");
                            String name = sc.nextLine().trim();
                            BigDecimal price = readOptionalBigDecimalMin(sc, "Nhập giá mới (Enter để bỏ qua): ", 0);
                            int stock = readOptionalIntMin(sc, "Nhập tồn kho mới (Enter để bỏ qua): ", 0);
                            int discount = readOptionalIntRange(sc, "Nhập giảm giá mới (Enter để bỏ qua): ", 0, 100);
                            try {
                                if (updateProductV0Info(p, name, price, stock, discount)) {
                                    Log userLog = new Log("UPDATE_PRODUCT", "update product SKU = " + SKU, pTemp, p, "SUCCESS");
                                    System.out.println(">> Cập nhật thông tin sản phẩm thành công!");
                                    writeLog(userLog);
                                }
                            } catch (NumberFormatException e) {
                                System.out.println("Vui lòng nhập số cho giá, tồn kho và giảm giá!");
                                Log userLog = new Log("UPDATE_PRODUCT", "update product SKU = " + SKU, "FAIL");
                                writeLog(userLog);
                            } catch (IllegalArgumentException e) {
                                System.out.println(e.getMessage());
                                Log userLog = new Log("UPDATE_PRODUCT", "update product SKU = " + SKU, "FAIL");
                                writeLog(userLog);
                            }
                        } else {
                            System.out.printf(">> Không tìm thấy sản phẩm có mã %s!\n", SKU);
                            Log userLog = new Log("UPDATE_PRODUCT", "update product SKU = " + SKU, "FAIL");
                            writeLog(userLog);
                        }
                    }
                    case 3 -> {
                        System.out.print("Nhập mã SKU của sản phẩm cần xóa: ");
                        String SKU = sc.nextLine().trim().toUpperCase();
                        ProductV0 removed = data.remove(SKU);
                        if (removed != null) {
                            System.out.printf(">> Xóa thành công sản phẩm có mã %s!\n", SKU);
                            Log userLog = new Log("DELETE_PRODUCT", "delete product SKU = " + SKU, "SUCCESS");
                            writeLog(userLog);
                        } else {
                            System.out.printf(">> Không tìm thấy sản phẩm có mã %s để xóa!\n", SKU);
                            Log userLog = new Log("DELETE_PRODUCT", "delete product SKU = " + SKU, "FAIL");
                            writeLog(userLog);
                        }
                    }
                    case 4 -> {
                        System.out.print("Nhập từ khóa tìm kiếm: ");
                        String keyWord = sc.nextLine().trim().toUpperCase();
                        HashMap<String, ProductV0> res = searchByKeyword(data, keyWord);
                        System.out.printf("DANH SÁCH SẢN PHẨM THEO TỪ KHÓA %s\n", keyWord);
                        showTitleLine();
                        for (Map.Entry<String, ProductV0> e : res.entrySet()) {
                            showProductV0Info(e.getKey(), e.getValue());
                        }
                    }
                    case 5 -> {
                        System.out.println(LocalDateTime.now());
                        showTitleLine();
                        List<Map.Entry<String, ProductV0>> entries = new ArrayList<>(data.entrySet());
                        entries.sort(new Comparator<Map.Entry<String, ProductV0>>() {
                            @Override
                            public int compare(Map.Entry<String, ProductV0> p1, Map.Entry<String, ProductV0> p2) {
                                return p1.getValue().price.compareTo(p2.getValue().price);
                            }
                        });
                        for (Map.Entry<String, ProductV0> e : entries) {
                            showProductV0Info(e.getKey(), e.getValue());
                        }
                    }
                    case 6 -> {
                        String SKU = readNonEmptyString(sc, ">> Nhập mã SKU của sản phẩm cần xuất: ", ">> Mã SKU không được để trống!").toUpperCase();
                        int quantity = readIntInRange(sc, ">> Nhập số lượng cần xuất: ", 1, Integer.MAX_VALUE);
                        try {
                            exportStock(data, SKU, quantity);
                            System.out.printf(">> Xuất thành công %s sản phẩm có mã %s\n", quantity, SKU);
                            Log userLog = new Log("EXPORT_PRODUCT", "export product SKU = " + SKU + " | quantity = " + quantity, "SUCCESS");
                            writeLog(userLog);
                        } catch (IllegalArgumentException | IllegalStateException e) {
                            System.out.println(e.getMessage());
                            Log userLog = new Log("EXPORT_PRODUCT", "export product SKU = " + SKU + " quantity = " + quantity, "FAIL");
                            writeLog(userLog);
                        }
                    }
                    case 7 -> {
                        try (BufferedWriter writer = new BufferedWriter(new FileWriter("data.txt"))) {
                            writer.write(String.format("%-10s%-18s%-18s%-10s%-10s\n", "ID", "NAME", "PRICE ORIGIN", "STOCK", "DISCOUNT"));
                            for (Map.Entry<String, ProductV0> e : data.entrySet()) {
                                writer.write(String.format("%-10s%-18s%-18.2f%-10d%-10d\n", e.getValue().ID, e.getValue().name, e.getValue().price, e.getValue().stock, e.getValue().discount));
                            }
                            System.out.println(">> Xuất dữ liệu thành công!");
                        } catch (IOException e) {
                            System.out.println(">> Xảy ra lỗi khi lưu file: " + e.getMessage());
                        }
                    }
                    case 8 -> {
                        try (BufferedReader reader = new BufferedReader(new FileReader("data.txt"))) {
                            String line;
                            reader.readLine();
                            while ((line = reader.readLine()) != null) {
                                String ID = line.substring(0, 10).trim();
                                String name = line.substring(10, 28).trim();
                                BigDecimal price = new BigDecimal(line.substring(28, 46).trim().replace(",", "."));
                                int stock = Integer.parseInt(line.substring(46, 56).trim());
                                int discount = Integer.parseInt(line.substring(56).trim());
                                ProductV0 p = new ProductV0(ID, name, price, stock, discount);
                                data.put("SKU-" + ID, p);
                            }
                            System.out.println(">> Tải dữ liệu thành công!");
                        } catch (IOException e) {
                            System.out.println(">> Xảy ra lỗi khi mở file: " + e.getMessage());
                        }
                    }
                    case 9 -> {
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
