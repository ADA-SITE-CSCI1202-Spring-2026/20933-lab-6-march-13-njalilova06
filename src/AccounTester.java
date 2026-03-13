public class AccounTester {

    public static void main(String[] args) {

        Account acc = new Account(1001, "Nazrin", 500);

        acc.deposit(200);
        System.out.println("Balance after deposit: " + acc.getBalance());

        try {
            acc.withdraw(800);
        }
        catch (InvalidAmountException e) {
            System.out.println("Error: " + e.getMessage());
        }

        System.out.println("Final balance: " + acc.getBalance());
    }

}
