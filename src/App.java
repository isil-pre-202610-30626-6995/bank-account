
public class App {

    public static void main(String[] args) throws Exception {
        AccountBank accountBank01 = new AccountBank("Luis Pacheco", 100);

        accountBank01.deposit(50);
        accountBank01.showDetails();

        accountBank01.withdraw(200);
        accountBank01.showDetails();


        AccountBank accountBank02 = new AccountBank("Francisco Calderón");
        accountBank02.showDetails();

    }
}
