// Name: FELIX OPUNI BOADU
// Student ID: 22460011
// Question 1: Encapsulation

public class WalletTest {
    public static void main(String[] args) {
        MoMoWallet wallet = new MoMoWallet("Felix Opuni Boadu", "0241234567", "1234");

        System.out.println("Deposit 1000: " + wallet.deposit(1000));
        System.out.println("Withdraw 200 with wrong PIN: " + wallet.withdraw(200, "9999"));
        System.out.println("Withdraw 200 with right PIN: " + wallet.withdraw(200, "1234"));
    }
}