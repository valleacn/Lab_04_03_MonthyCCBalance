public class Main {
    public static void main(String[] args) {
        double balance = 5000.00;
        double annualRate = 0.17;
        double monthlyRate = annualRate / 12;   // 17% per year, applied monthly
        double interest = 0.0;

        System.out.printf("Starting balance: $%.2f%n", balance);

        // Month 1
        interest = balance * monthlyRate;
        balance = balance + interest;           // accumulate: interest is added to the balance
        System.out.printf("Interest due after month 1: $%.2f%n", interest);
        System.out.printf("Balance after month 1: $%.2f%n", balance);

        // Month 2 (uses the month 1 balance, so interest compounds)
        interest = balance * monthlyRate;
        balance = balance + interest;
        System.out.printf("Interest due after month 2: $%.2f%n", interest);
        System.out.printf("Balance after month 2: $%.2f%n", balance);
    }
}