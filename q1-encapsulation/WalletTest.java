// Name: FELIX OPUNI BOADU
// Student ID: 22460011
// Question 1: Encapsulation

public class WalletTest {
    public static void main(String[] args) {
        MoMoWallet wallet = new MoMoWallet("Felix Opuni Boadu", "0241234567", "1234");
        MoMoWallet wallet2 = new MoMoWallet("Ama Mensah", "0559876543", "5678");

        System.out.println("Deposit 1000: " + wallet.deposit(1000));
        System.out.println("Withdraw 200 with wrong PIN: " + wallet.withdraw(200, "9999"));
        System.out.println("Withdraw 200 with right PIN: " + wallet.withdraw(200, "1234"));

        System.out.println("Transfer 300 to Ama: " + wallet.transfer(wallet2, 300, "1234"));
        System.out.println("Transfer 100 to null: " + wallet.transfer(null, 100, "1234"));
        System.out.println("Transfer 100 to itself: " + wallet.transfer(wallet, 100, "1234"));

        System.out.println("Change PIN with wrong old PIN: " + wallet.changePin("9999", "4321"));
        System.out.println("Change PIN to too short PIN: " + wallet.changePin("1234", "123"));
        System.out.println("Change PIN correctly: " + wallet.changePin("1234", "4321"));
        System.out.println("Withdraw 50 with old PIN: " + wallet.withdraw(50, "1234"));

        System.out.println("Invalid deposit -50: " + wallet.deposit(-50));
        System.out.println("Withdraw 1000, more than balance: " + wallet.withdraw(1000, "4321"));

        System.out.println("Deposit 10000: " + wallet.deposit(10000));
        System.out.println("Withdraw 4600, over daily limit: " + wallet.withdraw(4600, "4321"));

        try {
            MoMoWallet badWallet = new MoMoWallet("Bad User", "12345", "1234");
            System.out.println("Invalid phone number was accepted: " + badWallet);
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid phone number caught: " + e.getMessage());
        }

        System.out.println(wallet);
        System.out.println(wallet2);
    }
}