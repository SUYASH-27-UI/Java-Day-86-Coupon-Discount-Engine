
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

class Coupon {
    String code;
    String type;
    double value;
    double minimumOrder;
    double maximumDiscount;

    Coupon(String code, String type, double value,
           double minimumOrder, double maximumDiscount) {

        this.code = code;
        this.type = type;
        this.value = value;
        this.minimumOrder = minimumOrder;
        this.maximumDiscount = maximumDiscount;
    }

    double calculateDiscount(double subtotal) {

        if (type.equals("PERCENT")) {
            return Math.min(
                subtotal * value / 100,
                maximumDiscount
            );
        }

        return Math.min(value, subtotal);
    }
}

public class Main {

    static HashMap<String, Coupon> coupons = new HashMap<>();

    static void initializeCoupons() {

        coupons.put("SAVE10",
            new Coupon("SAVE10", "PERCENT", 10, 500, 500));

        coupons.put("FLAT200",
            new Coupon("FLAT200", "FLAT", 200, 1000, 200));

        coupons.put("WELCOME15",
            new Coupon("WELCOME15", "PERCENT", 15, 1500, 300));
    }

    static void displayCoupons() {

        System.out.println("\n===== AVAILABLE COUPONS =====");

        for (Coupon coupon : coupons.values()) {
            System.out.println(
                coupon.code +
                " | Type: " + coupon.type +
                " | Minimum Order: Rs. " + coupon.minimumOrder
            );
        }
    }

    static void applyCoupon(String code, double subtotal) {

        Coupon coupon = coupons.get(code.toUpperCase());

        if (coupon == null) {
            System.out.println("Invalid coupon code.");
            return;
        }

        if (subtotal < coupon.minimumOrder) {
            System.out.println(
                "Minimum order value is Rs. " +
                coupon.minimumOrder
            );
            return;
        }

        double discount = coupon.calculateDiscount(subtotal);
        double finalAmount = subtotal - discount;

        System.out.println("\n===== ORDER BILL =====");

        System.out.printf("Subtotal: Rs. %.2f%n", subtotal);
        System.out.printf("Coupon: %s%n", coupon.code);
        System.out.printf("Discount: Rs. %.2f%n", discount);
        System.out.printf("Final Amount: Rs. %.2f%n", finalAmount);

        System.out.println("Coupon applied successfully!");
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        initializeCoupons();

        System.out.println("===== E-COMMERCE DISCOUNT ENGINE =====");

        displayCoupons();

        System.out.print("\nEnter order subtotal: ");

        if (!sc.hasNextDouble()) {
            System.out.println("Invalid order amount.");
            sc.close();
            return;
        }

        double subtotal = sc.nextDouble();
        sc.nextLine();

        if (subtotal <= 0) {
            System.out.println("Order amount must be positive.");
            sc.close();
            return;
        }

        System.out.print("Enter coupon code: ");
        String code = sc.nextLine().trim();

        applyCoupon(code, subtotal);

        sc.close();
    }
}
