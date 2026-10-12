package ug.api;

public class IdService {
    public static boolean check(String nin) {
        if (nin != null && nin.toUpperCase().startsWith("UG")) {
            System.out.println("🟢 [UgId] نجاح: الرقم الوطني صحيح.");
            return true;
        }
        System.out.println("🔴 [UgId] خطأ: الرقم الوطني يجب أن يبدأ بـ UG!");
        return false;
    }
}


