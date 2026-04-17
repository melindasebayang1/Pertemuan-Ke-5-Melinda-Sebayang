public class MainGateway {
    public static void main(String[] args) {

        // Array of Payment (Upcasting)
        Payment[] payments = new Payment[2];
        payments[0] = new EWallet();
        payments[1] = new CreditCard();

        // Looping
        for (Payment p : payments) {
            p.process(100000); // Polymorphism terjadi di sini

            // Cek tipe asli + Downcasting
            if (p instanceof EWallet) {
                EWallet e = (EWallet) p;
                e.inputPin();
            }

            System.out.println("--------------------");
        }
    }
}
