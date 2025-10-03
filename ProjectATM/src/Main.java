public class Main {
    public static void main(String[] args) {
        BankAccount acc1 = new BankAccount("Краснова Мария");
        BankAccount acc2 = new BankAccount("Макаров Вадим");

        System.out.println(acc1);
        System.out.println(acc2);

        acc1.deposit(6000);
        acc2.deposit(2000);

        System.out.println("\nПосле пополнения:");
        System.out.println(acc1);
        System.out.println(acc2);

        acc1.withdraw(1000);
        acc2.withdraw(3000); 

        System.out.println("\nПосле снятия:");
        System.out.println(acc1);
        System.out.println(acc2);

        acc1.transfer(acc2, 2000); 
        acc2.transfer(acc1, 5000); 

        System.out.println("\nПосле переводов:");
        System.out.println(acc1);
        System.out.println(acc2);
    }
}
