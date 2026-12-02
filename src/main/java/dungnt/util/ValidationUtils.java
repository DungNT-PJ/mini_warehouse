package dungnt.util;

import java.math.BigDecimal;
import java.util.List;
import java.util.Objects;

public final class ValidationUtils {

    // Không cho phép khởi tạo object
    private ValidationUtils() {
        throw new UnsupportedOperationException("Utility class cannot be instantiated");
    }

    // 1. Kiểm tra null
    public static <T> T requireNonNull(T value, String field) {
        Objects.requireNonNull(value, field + " không được null");
        return value;
    }


    // 2. Kiểm tra chuỗi không null, rỗng hoặc toàn khoảng trắng
    public static String requireNonBlank(String value, String field) {
        requireNonNull(value, field);
        value = value.strip();
        if (value.isEmpty()) {
            throw new IllegalArgumentException(field + " không được để trống");
        }
        return value;
    }
    // Kiểm tra danh sách rỗng
    public static <T> List<T> requireNonEmpty(List<T> list, String field){
        requireNonNull(list, field);
        if(list.isEmpty()){
            throw new IllegalArgumentException(field + " không được để trống");
        }
        return list;
    }

    // 3. Kiểm tra số nguyên lớn hơn 0
    public static int requirePositive(int value, String field) {
        if (value <= 0) {
            throw new IllegalArgumentException(field + " phải lớn hơn 0");
        }
        return value;
    }

    // Kiểm tra BigDecimal lớn hơn 0
    public static BigDecimal requirePositive(BigDecimal value, String field) {
        requireNonNull(value, field);
        if (value.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException(field + " phải lớn hơn 0");
        }
        return value;
    }

    // 4. Kiểm tra số nguyên lớn hơn hoặc bằng 0
    public static int requireNonNegative(int value, String field) {
        if (value < 0) {
            throw new IllegalArgumentException(field + " không được âm");
        }
        return value;
    }

    // Kiểm tra BigDecimal lớn hơn hoặc bằng 0
    public static BigDecimal requireNonNegative(BigDecimal value, String field) {
        requireNonNull(value, field);
        if (value.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException(field + " không được âm");
        }
        return value;
    }

    // 5. Kiểm tra số nguyên nằm trong khoảng
    public static int requireInRange(int value, int min, int max, String field) {
        if (min > max) {
            throw new IllegalArgumentException("Giá trị min không được lớn hơn max");
        }
        if (value < min || value > max) {
            throw new IllegalArgumentException(field + " phải nằm trong khoảng từ " + min + " đến " + max);
        }
        return value;
    }

    //    Kiểm tra BigDecimal trong khoảng
    public static BigDecimal requireInRange(BigDecimal value, BigDecimal min, BigDecimal max, String field) {
        if (min.compareTo(max)>0) {
            throw new IllegalArgumentException("Giá trị min không được lớn hơn max");
        }
        if (value.compareTo(min) < 0 || value.compareTo(max) > 0) {
            throw new IllegalArgumentException(field + " phải nằm trong khoảng từ " + min + " đến " + max);
        }
        return value;
    }

    // 6. Kiểm tra định dạng email
    public static String requireValidEmail(String email) {
        email = requireNonBlank(email, "Email");
        String regex = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$";
        if (!email.matches(regex)) {
            throw new IllegalArgumentException("Email không đúng định dạng");
        }
        return email;
    }

    // 7. Kiểm tra số điện thoại Việt Nam
    public static String requireValidPhone(String phone) {
        phone = requireNonBlank(phone, "Số điện thoại");
        String regex = "^(0|\\+84)[35789][0-9]{8}$";
        if (!phone.matches(regex)) {
            throw new IllegalArgumentException("Số điện thoại không đúng định dạng");
        }
        return phone;
    }

}