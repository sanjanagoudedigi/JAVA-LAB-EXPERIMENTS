
class BankAccountTest {

    public static void main(String[] args) {

        BankAccount account = new BankAccount(1000);

        System.out.println("Initial Balance: " +
                account.getBalance());

        // Test 1: Valid deposit
        account.deposit(500);
        System.out.println("After Deposit: " +
                account.getBalance());

        // Test 2: Valid withdrawal
        account.withdraw(200);
        System.out.println("After Withdrawal: " +
                account.getBalance());

        // Test 3: Try setting negative balance
        try {
            account.setBalance(-500);
        } catch (IllegalArgumentException e) {
            System.out.println("Test 3 Passed: " +
                    e.getMessage());
        }

        // Test 4: Try depositing negative amount
        try {
            account.deposit(-100);
        } catch (IllegalArgumentException e) {
            System.out.println("Test 4 Passed: " +
                    e.getMessage());
        }

        // Test 5: Try withdrawing more than balance
        try {
            account.withdraw(5000);
        } catch (IllegalArgumentException e) {
            System.out.println("Test 5 Passed: " +
                    e.getMessage());
        }

        // Final balance check
        System.out.println("Final Balance: " +
                account.getBalance());

        if (account.getBalance() >= 0) {
            System.out.println(
                "SUCCESS: Balance is never negative."
            );
        }
    }
}

