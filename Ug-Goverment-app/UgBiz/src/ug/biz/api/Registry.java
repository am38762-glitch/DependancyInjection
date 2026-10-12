package ug.biz.api;

public class Registry {
    public static void registerCompany(String name, double capital) {
        if (capital < 1000000) {
            System.out.println("🔴 [UgBiz] فشل: الحد الأدنى لتسجيل شركة هو 1,000,000 شلن.");
        } else {
            System.out.println("🟢 [UgBiz] نجاح: تم تسجيل الشركة [" + name + "] رسمياً.");
        }
    }
}

