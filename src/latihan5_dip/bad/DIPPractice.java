package latihan5_dip;

public class DIPPractice {
    public static void main(String[] args) {

        System.out.println("=== BAD PRACTICE: Melanggar DIP ===\n");

        latihan5_dip.bad.PaymentService badService = new latihan5_dip.bad.PaymentService();
        badService.processPayment("4532-1234-5678-9010", 150000.0, "user@example.com");

        System.out.println("\n--- Analisis Masalah ---");
        System.out.println("PaymentService TIGHTLY COUPLED dengan concrete classes:");
        System.out.println("1. new CardValidator() - depend on concrete class");
        System.out.println("2. new FraudDetector() - depend on concrete class");
        System.out.println("3. new PaymentGateway() - depend on concrete class");
        System.out.println("4. new TransactionLogger() - depend on concrete class");
        System.out.println("5. new NotificationSender() - depend on concrete class");
        System.out.println("\nMasalah:");
        System.out.println("✗ Hard to test - Tidak bisa mock dependencies untuk unit testing");
        System.out.println("✗ Hard to extend - Untuk ganti gateway harus ubah PaymentService");
        System.out.println("✗ Hard to reuse - PaymentService terikat dengan implementasi tertentu");
        System.out.println("✗ Tight coupling - High-level module depend on low-level modules");
        System.out.println("✗ Cannot swap - Tidak bisa ganti Stripe ke PayPal tanpa ubah code");

        System.out.println("\n" + "=".repeat(70));

        System.out.println("\n=== GOOD PRACTICE: Mengikuti DIP ===\n");

        /*
        System.out.println("--- Setup 1: Stripe Payment Gateway ---");

        CardValidator cardValidator = new LuhnCardValidator();
        FraudDetector fraudDetector = new RuleBasedFraudDetector();
        PaymentGateway stripeGateway = new StripePaymentGateway();
        TransactionLogger transactionLogger = new DatabaseTransactionLogger();
        NotificationSender notificationSender = new EmailNotificationSender();

        PaymentService stripePaymentService = new PaymentService(
            cardValidator,
            fraudDetector,
            stripeGateway,
            transactionLogger,
            notificationSender
        );

        stripePaymentService.processPayment("4532-1234-5678-9010", 150000.0, "user@example.com");

        System.out.println("\n" + "=".repeat(70));
        System.out.println("\n--- Setup 2: PayPal Payment Gateway ---");

        PaymentGateway paypalGateway = new PayPalPaymentGateway();

        PaymentService paypalPaymentService = new PaymentService(
            cardValidator,
            fraudDetector,
            paypalGateway,
            transactionLogger,
            notificationSender
        );

        paypalPaymentService.processPayment("4532-9876-5432-1098", 250000.0, "buyer@example.com");

        System.out.println("\n" + "=".repeat(70));
        System.out.println("\n--- Setup 3: Testing with Mock (for Unit Testing) ---");
        */
    }
}
