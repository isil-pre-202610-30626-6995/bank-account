
public class AccountBank {

    // Atributo estático para la tasa de interés
    public static double rate = 0.05;

    // Atributos de instancia
    public String accountHolder;
    public double balance;


    public AccountBank(String accountHolder) {
        this.accountHolder = accountHolder;
        this.balance = 0;
    }

    // Constructor
    public AccountBank(String accountHolder, double balance) {
        this.accountHolder = accountHolder;
        this.balance = balance;
    }

    // Método para validar si hay fondos
    public boolean hasFunds() {
        return balance > 0;
    }

    // Método para simular un depósito
    public void deposit(double amount) {
        balance += amount;
    }

    // Método para simular un retiro
    public void withdraw(double amount) {
        if (balance >= amount) {
            balance -= amount;
        } else {
            System.out.println("Saldo insuficiente para retiro.");
        }
    }

    // Método para mostrar la información de una cuenta
    public void showDetails() {
        System.out.println("Account holder: " + accountHolder);
        System.err.println("Balance: " + balance);
    }

}
