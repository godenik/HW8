import accounts.CreditAccount;
import accounts.SimpleAccount;

public class Main {
    static SimpleAccount debit = new SimpleAccount();
    static CreditAccount credit = new CreditAccount(-100_000);

    public static void main (String[] args) {
        showInfo();
        debit.add(50_000);
        credit.add(50_000);
        showInfo();
        debit.pay(10_000);
        credit.pay(50_000);
        showInfo();
        debit.transfer(credit, 40_000);
        showInfo();
        debit.add(110_000);
        debit.transfer(credit, 10_000);
        showInfo();

    }
    static void showInfo() {
        System.out.println("На счету дебит: " + debit.getBalance());
        System.out.println("На счету кредит: " + credit.getBalance());
        System.out.println();
    }

}