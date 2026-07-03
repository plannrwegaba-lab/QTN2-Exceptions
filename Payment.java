public class Payment {

    private double balance = 1000;

    public void withdraw(double amount) throws InsufficientFundsException {

        if (amount > balance) {
            throw new InsufficientFundsException("Insufficient balance.");
        }

        balance -= amount;
        System.out.println("Withdrawal successful.");
    }

    public static void main(String[] args) {

        Payment p = new Payment();

        try {
            p.withdraw(1500);
        } catch (InsufficientFundsException e) {
            System.out.println(e.getMessage());
        }
    }
}

