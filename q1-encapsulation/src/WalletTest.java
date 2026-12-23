//Dankwah Stephen Offei
// 22442615
// Question 1: Encapsulation
public class WalletTest {
    public static void main(String[] args) {
        // 1. Create two valid wallets
        MoMoWallet wallet1 = new MoMoWallet("Ama Mensah", "0241234567", "1234");
        MoMoWallet wallet2 = new MoMoWallet("Kwame Boateng", "0559876543", "4321");
        System.out.println("=== Two wallets created ===");

        // 2. Valid and invalid deposits
        boolean validDeposit = wallet1.deposit(6000.0);
        boolean invalidDeposit = wallet1.deposit(-50.0);
        System.out.println("Valid deposit (6000.0): " + validDeposit);
        System.out.println("Invalid deposit (-50.0): " + invalidDeposit);

        // 3. Withdrawal with a wrong PIN
        boolean wrongPinWithdraw = wallet1.withdraw(100.0, "0000");
        System.out.println("Withdraw with wrong PIN: " + wrongPinWithdraw);

        // 4. Successful withdrawal
        boolean goodWithdraw = wallet1.withdraw(200.0, "1234");
        System.out.println("Successful withdraw (200.0): " + goodWithdraw);

        // 5. Transfer between wallets (counts toward daily limit)
        boolean transferResult = wallet1.transfer(wallet2, 300.0, "1234");
        System.out.println("Transfer 300.0 from wallet1 to wallet2: " + transferResult);

        // 6. Withdrawal larger than current balance
        boolean overBalanceWithdraw = wallet1.withdraw(999999.0, "1234");
        System.out.println("Withdraw larger than balance: " + overBalanceWithdraw);

        // 7. Withdrawal that breaks DAILY_LIMIT
        boolean overDailyLimitWithdraw = wallet1.withdraw(10000.0, "1234");
        System.out.println("Withdraw exceeding DAILY_LIMIT: " + overDailyLimitWithdraw);

        // 8. PIN change (valid old PIN + valid 4-digit new PIN)
        boolean pinChanged = wallet1.changePin("1234", "2389");
        System.out.println("Change PIN ('1234' -> '2389'): " + pinChanged);

        // 9. Invalid phone number being caught by constructor
        try {
            MoMoWallet invalidPhoneWallet = new MoMoWallet("Test User", "1234567890", "1111");
            System.out.println("ERROR: Invalid phone number was not caught! " + invalidPhoneWallet);
        } catch (IllegalArgumentException e) {
            System.out.println("Caught invalid phone number: " + e.getMessage());
        }

        // 10. Print both wallets at the end
        System.out.println("\n=== Final Wallet States ===");
        System.out.println("Wallet 1: " + wallet1);
        System.out.println("Wallet 2: " + wallet2);
    }
}