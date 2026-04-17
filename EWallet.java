public class EWallet extends Payment {

    // Override method
    @Override
    public void process(int amount) {
        System.out.println("Memotong saldo E-Wallet sebesar Rp " 
                           + amount + "... Sukses!");
    }

    // Method khusus (skill anak)
    public void inputPin() {
        System.out.println("Memasukkan 6 digit PIN E-Wallet...");
    }
}