package CurrentProject.AgriInvoicePro.util;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class TextUtils {
    private static final Pattern AMOUNT = Pattern.compile("([\\d,]+\\.\\d{2})");

    public static BigDecimal parseAmount(String s) {
        if (s == null) return null;
        String cleaned = s.replaceAll(",", "").trim();
        try {
            return new BigDecimal(cleaned);
        } catch (Exception e) {
            return null;
        }
    }

    public static List<String> findAllAmounts(String text) {
        List<String> list = new ArrayList<>();
        if (text == null) return list;
        Matcher m = AMOUNT.matcher(text);
        while (m.find()) list.add(m.group(1));
        return list;
    }
}