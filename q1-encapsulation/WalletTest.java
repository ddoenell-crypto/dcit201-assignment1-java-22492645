// Name: David Doe | Student ID: 22492645 | Question 1
public class WalletTest {
    public static void main(String[] args) {
        MoMoWallet ama = new MoMoWallet("Ama Mensah", "0241234567", "1234");
        MoMoWallet kofi = new MoMoWallet("Kofi Boateng", "0209876543", "5678");

        System.out.println("Deposit 8000: " + ama.deposit(8000));
        System.out.println("Deposit -50: " + ama.deposit(-50));
        System.out.println("Withdraw with wrong PIN: " + ama.withdraw(100, "0000"));
        System.out.println("Withdraw 500: " + ama.withdraw(500, "1234"));
        System.out.println("Transfer 1000 to Kofi: " + ama.transfer(kofi, 1000, "1234"));
        System.out.println("Transfer to same wallet: " + ama.transfer(ama, 100, "1234"));
        System.out.println("Transfer to null: " + ama.transfer(null, 100, "1234"));
        System.out.println("Kofi withdraws 2000 (more than balance): " + kofi.withdraw(2000, "5678"));
        System.out.println("Withdraw 4000 (over daily limit): " + ama.withdraw(4000, "1234"));
        System.out.println("Change PIN: " + ama.changePin("1234", "4321"));
        System.out.println("Old PIN after change: " + ama.withdraw(10, "1234"));

        try {
            new MoMoWallet("Bad Number", "12345", "1111");
        } catch (IllegalArgumentException e) {
            System.out.println("Caught: " + e.getMessage());
        }

        System.out.println("Ama's transactions: " + ama.getTransactionCount());
        System.out.println(ama);
        System.out.println(kofi);
    }
}