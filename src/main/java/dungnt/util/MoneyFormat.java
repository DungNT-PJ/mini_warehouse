package dungnt.util;

import java.math.BigDecimal;
import java.math.RoundingMode;

public final class MoneyFormat {
    public static BigDecimal money(BigDecimal value){
        return value.setScale(2, RoundingMode.HALF_UP);
    }
}
