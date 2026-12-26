// Name: Enoch Bill Berko
// Student ID: 22437461
// Question 1: Encapsulation (Mobile Money Wallet)

public class WalletTest {

    public static void main(String[] args) {

        // Create two wallets
        MoMoWallet wallet1 = new MoMoWallet(
            "Ama Mensah", "0241234567", "1234"
        );

        MoMoWallet wallet2 = new MoMoWallet(
            "Kwame Asante", "0559876543", "5678"
        );

        // 1. Valid deposit
        System.out.println("Valid Deposit: "
            + wallet1.deposit(3000));

        // 2. Invalid deposit
        System.out.println("Invalid Deposit: "
            + wallet1.deposit(-500));

        // 3. Withdrawal with wrong PIN
        System.out.println("Wrong PIN Withdrawal: "
            + wallet1.withdraw(500, "9999"));

        // 4. Successful withdrawal
        System.out.println("Successful Withdrawal: "
            + wallet1.withdraw(1000, "1234"));

        // 5. Successful transfer
        System.out.println("Successful Transfer: "
            + wallet1.transfer(wallet2, 1000, "1234"));

        // 6. Withdrawal larger than balance
        System.out.println("Withdrawal Above Balance: "
            + wallet1.withdraw(2000, "1234"));

        // Additional deposit for daily limit test
        System.out.println("Additional Deposit: "
            + wallet1.deposit(5000));

        // 7. Withdrawal that exceeds daily limit
        System.out.println("Withdrawal Above Daily Limit: "
            + wallet1.withdraw(4000, "1234"));

        // 8. Change PIN successfully
        System.out.println("PIN Changed: "
            + wallet1.changePin("1234", "4321"));

        // 9. Withdrawal using the old PIN
        System.out.println("Withdrawal With Old PIN: "
            + wallet1.withdraw(100, "1234"));

        // 10. Transfer to the same wallet
        System.out.println("Transfer To Same Wallet: "
            + wallet1.transfer(wallet1, 100, "4321"));

        // 11. Change PIN using wrong old PIN
        System.out.println("PIN Change With Wrong Old PIN: "
            + wallet1.changePin("1111", "1112"));

        // 12. Test invalid phone number
        try {

            MoMoWallet wallet3 = new MoMoWallet(
                "John Doe", "123456789", "1111"
            );

        } catch (IllegalArgumentException e) {

            System.out.println("Invalid Phone Number: "
                + e.getMessage());
        }

        // 13. Test a wallet with a 3-digit PIN
        try {

            MoMoWallet wallet4 = new MoMoWallet(
                "Jane Doe", "0241112223", "123"
            );

        } catch (IllegalArgumentException e) {

            System.out.println("Invalid 3-Digit PIN: "
                + e.getMessage());
        }

        // Display final wallet details
        System.out.println("\n===== FINAL WALLET DETAILS =====");

        System.out.println(wallet1);
        System.out.println(wallet2);

        // Display transaction counts
        System.out.println("\n===== TRANSACTION COUNTS =====");

        System.out.println("Ama Transactions: "
            + wallet1.getTransactionCount());

        System.out.println("Kwame Transactions: "
            + wallet2.getTransactionCount());
    }
}