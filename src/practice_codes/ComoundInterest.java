package practice_codes;

public class ComoundInterest {
    static void main(String[] args) {
        double principal = 100000;
        double rate = 0.10;
        double time = 4;
        int n = 12;

        // Formula: A = P * (1 + r/n)^(n*t)
        double totalAmount = principal * Math.pow(1 + (rate / n), (n * time));
        double interest = totalAmount - principal;

        // Print results
        System.out.println("Total Amount: " + totalAmount);
        System.out.println("Compound Interest: " + interest);
    }
}
