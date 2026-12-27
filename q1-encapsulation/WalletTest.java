// Name: RAZAK RAKIB | Student ID: 22491036 | Question 1
public class WalletTest {
    public static void main(String[] args) {
        MoMoWallet ama = new MoMoWallet("Ama Mensah", "0241234567", "1234");
        MoMoWallet kofi = new MoMoWallet("Kofi Boateng", "0209876543", "5678");

        System.out.println("Deposit 8000: " + ama.deposit(8000));
        System.out.println("Deposit -50 (should fail): " + ama.deposit(-50));
        System.out.println("Withdraw with wrong PIN (should fail): " + ama.withdraw(100, "0000"));
        System.out.println("Withdraw 500: " + ama.withdraw(500, "1234"));
        System.out.println("Transfer 300 to Kofi: " + ama.transfer(kofi, 300, "1234"));
        System.out.println("Transfer to null (should fail): " + ama.transfer(null, 10, "1234"));
        System.out.println("Transfer to self (should fail): " + ama.transfer(ama, 10, "1234"));
        System.out.println("Kofi withdraws 1000, more than balance (should fail): " + kofi.withdraw(1000, "5678"));
        System.out.println("Withdraw 4500, over daily limit (should fail): " + ama.withdraw(4500, "1234"));
        System.out.println("Change PIN with wrong old PIN (should fail): " + ama.changePin("0000", "4321"));
        System.out.println("Change PIN to 12 (should fail): " + ama.changePin("1234", "12"));
        System.out.println("Change PIN to 4321: " + ama.changePin("1234", "4321"));
        System.out.println("Old PIN after change (should fail): " + ama.withdraw(10, "1234"));
        System.out.println("New PIN after change: " + ama.withdraw(10, "4321"));

        try {
            new MoMoWallet("Bad Phone", "12345", "1234");
        } catch (IllegalArgumentException e) {
            System.out.println("Caught invalid phone: " + e.getMessage());
        }
        try {
            new MoMoWallet("Bad PIN", "0241234567", "12a4");
        } catch (IllegalArgumentException e) {
            System.out.println("Caught invalid PIN: " + e.getMessage());
        }

        System.out.println("Ama's transactions: " + ama.getTransactionCount());
        System.out.println(ama);
        System.out.println(kofi);
    }
}

