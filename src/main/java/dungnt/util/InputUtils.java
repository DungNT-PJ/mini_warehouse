package dungnt.util;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;
import java.util.Scanner;

public final class InputUtils {

    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("dd/MM/uuuu").withResolverStyle(ResolverStyle.STRICT);

    // Không cho phép khởi tạo object
    private InputUtils() {
        throw new UnsupportedOperationException("Utility class cannot be instantiated");
    }

    // 1. Nhập chuỗi không được để trống
    public static String inputNonBlank(Scanner sc, String message) {
        while (true) {
            System.out.print(message);
            String value = sc.nextLine();
            try {
                return ValidationUtils.requireNonBlank(value, "Dữ liệu");
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    // 2. Nhập số nguyên
    public static int inputInt(Scanner sc, String message) {
        while (true) {
            System.out.print(message);
            String input = sc.nextLine().strip();
            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Vui lòng nhập số nguyên!");
            }
        }
    }

    // 3. Nhập số nguyên lớn hơn 0
    public static int inputPositiveInt(Scanner sc, String message) {
        while (true) {
            int value = inputInt(sc, message);
            try {
                return ValidationUtils.requirePositive(value, "Giá trị");
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    // 4. Nhập số nguyên trong khoảng
    public static int inputIntInRange(Scanner sc, String message, int min, int max) {
        while (true) {
            int value = inputInt(sc, message);
            try {
                return ValidationUtils.requireInRange(value, min, max, "Giá trị");
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    // 5. Nhập số thập phân
    public static BigDecimal inputBigDecimal(Scanner sc, String message) {
        while (true) {
            System.out.print(message);
            String input = sc.nextLine().strip();
            try {
                return new BigDecimal(input);
            } catch (NumberFormatException e) {
                System.out.println("Vui lòng nhập số thập phân hợp lệ!");
            }
        }
    }

    // 6. Nhập số thập phân lớn hơn 0
    public static BigDecimal inputPositiveBigDecimal(Scanner sc, String message) {
        while (true) {
            BigDecimal value = inputBigDecimal(sc, message);
            try {
                return ValidationUtils.requirePositive(value, "Giá trị");
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    // 7. Nhập ngày tháng (dd/MM/yyyy)
    public static LocalDate inputDate(Scanner sc, String message) {
        while (true) {
            System.out.print(message);
            String input = sc.nextLine().strip();
            try {
                return LocalDate.parse(input, DATE_FORMATTER);
            } catch (DateTimeParseException e) {
                System.out.println("Ngày không hợp lệ! Vui lòng nhập theo dd/MM/yyyy.");
            }
        }
    }

    // 8. Nhập xác nhận Y/N
    public static boolean inputYesNo(Scanner sc, String message) {
        while (true) {
            System.out.print(message);
            String input = sc.nextLine().strip();
            if (input.equalsIgnoreCase("Y")) {
                return true;
            }
            if (input.equalsIgnoreCase("N")) {
                return false;
            }
            System.out.println("Vui lòng nhập Y (Có) hoặc N (Không)!");
        }
    }
}

