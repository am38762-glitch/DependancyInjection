
package ug.passport.api;
import ug.api.IdService;

public class PassportManager {
    public static void requestPassport(String nin) {
        if (IdService.check(nin)) {
            System.out.println("🟢 [UgPass] نجاح: تمت الموافقة وطباعة جواز السفر.");
        } else {
            System.out.println("🔴 [UgPass] فشل: تم رفض إصدار الجواز لأن الهوية غير صالحة!");
        }
    }
}