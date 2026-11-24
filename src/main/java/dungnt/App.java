package dungnt;

import java.util.*;

class Product {
    String ID; //not null
    String name; //not null
    double price; // not null
    int stock; // not null
    int discount = 0; // 0->100

    public Product(String ID, String name, double price, int stock, int discount) {
        if (ID == null || ID.trim().isEmpty()) throw new IllegalArgumentException(">> ID sản phẩm không được phép để trống!");
        if (name.trim().isEmpty()) throw new IllegalArgumentException(">> Tên sản phẩm không được phép để trống!");
        if (price < 0) throw new IllegalArgumentException(">> Giá của sản phẩm không được âm!");
        if (stock < 0) throw new IllegalArgumentException(">> Tồn kho của sản phẩm không được âm!");
        if (discount < 0 || discount > 100)
            throw new IllegalArgumentException(">> Giảm giá phải nằm trong khoảng 0-100!");
        this.ID = ID;
        this.name = name;
        this.price = price;
        this.stock = stock;
        this.discount = discount;
    }

    public Product(String ID, String name, double price, int stock) {
        if (ID == null || ID.trim().isEmpty()) throw new IllegalArgumentException(">> ID sản phẩm không được phép để trống!");
        if (name.trim().isEmpty()) throw new IllegalArgumentException(">> Tên sản phẩm không được phép để trống!");
        if (price < 0) throw new IllegalArgumentException(">> Giá của sản phẩm không được âm!");
        if (stock < 0) throw new IllegalArgumentException(">> Tồn kho của sản phẩm không được âm!");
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
    public static void exportStock(HashMap<String, Product> data, String SKU, int quantity){
        if (SKU == null || SKU.trim().isEmpty()) throw new IllegalArgumentException(">> Mã SKU không được phép để trống!");
        if (quantity<=0) throw new IllegalArgumentException(">> Xuất phải lớn hơn 0!");
        Product p = searchBySKU(data, SKU);
        if(p==null) throw new IllegalArgumentException(">> Sản phẩm không tồn tại!");
        if(p.stock==0) throw new IllegalStateException(">> Sản phẩm đã hết tồn kho, không thể xuất!");
        if (quantity>p.stock) throw new IllegalArgumentException(">> Xuất không được phép vượt tồn!");
        p.setStock(data.get(SKU).stock - quantity);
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
            System.out.print("vui lòng nhập lựa chọn của bạn: ");
            try {
                choice = Integer.parseInt(sc.nextLine());
                if (choice < 1 || choice > 7) System.out.println("Lựa chọn của bạn không hợp lệ!");
                else {
                    switch (choice) {
                        case 1 -> {
                            try {
                                System.out.print("Nhập mã sản phẩm: ");
                                String ID = sc.nextLine().trim().toUpperCase();
                                System.out.print("Nhập tên sản phẩm: ");
                                String name = sc.nextLine().trim();
                                System.out.print("Nhập giá sản phẩm: ");
                                double price = Double.parseDouble(sc.nextLine());
                                System.out.print("Nhập tồn kho sản phẩm: ");
                                int stock = Integer.parseInt(sc.nextLine());
                                System.out.print("Nhập giảm giá của sản phẩm: ");
                                int discount = Integer.parseInt(sc.nextLine());
                                addProduct(data, new Product(ID, name, price, stock, discount));
                                System.out.println(">> Thêm sản phẩm thành công!");
                            } catch (IllegalArgumentException e) {
                                System.out.println(e.getMessage());
                            }
                        }
                        case 2 -> {
                            System.out.print("Nhập mã SKU của sản phẩm: ");
                            String SKU = sc.nextLine().trim().toUpperCase();
                            Product p = searchBySKU(data, SKU);
                            if (p != null) {
                                System.out.print("Nhập tên mới (Enter để bỏ qua): ");
                                String name = sc.nextLine().trim();
                                System.out.print("Nhập giá mới (Enter để bỏ qua): ");
                                String price = sc.nextLine().trim();
                                if (price.isEmpty()) price = "-1";
                                System.out.print("Nhập tồn kho mới (Enter để bỏ qua): ");
                                String stock = sc.nextLine().trim();
                                if (stock.isEmpty()) stock = "-1";
                                System.out.print("Nhập giảm giá mới (Enter để bỏ qua): ");
                                String discount = sc.nextLine().trim();
                                if (discount.isEmpty()) discount = "-1";
                                try {
                                    if (updateProductInfo(p, name, Double.parseDouble(price), Integer.parseInt(stock), Integer.parseInt(discount)))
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
                                System.out.print(">> Nhập mã SKU của sản phẩm cần xuất: ");
                                String SKU = sc.nextLine().trim().toUpperCase();
                                System.out.print(">> Nhập số lượng cần xuất: ");
                                String quantity = sc.nextLine().trim();
                                exportStock(data, SKU, Integer.parseInt(quantity));
                                System.out.printf(">> Xuất thành công %s sản phẩm có mã %s\n", quantity, SKU);
                            }
                            catch (IllegalArgumentException|IllegalStateException e){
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
