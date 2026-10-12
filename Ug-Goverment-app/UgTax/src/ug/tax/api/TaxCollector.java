
package ug.tax.api;

public class TaxCollector {
    public static void collect(String tin, double income) {
        double taxAmount = income * 0.30;
        System.out.println("🟢 [UgTax] الرقم الضريبي: " + tin + " | الضريبة المحصلة: " + taxAmount + " UGX");
    }
}