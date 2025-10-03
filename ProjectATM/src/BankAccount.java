import java.time.LocalDateTime;
import java.util.Random;

public class BankAccount {

    private String ownerName;        
    private int balance;             
    private LocalDateTime openDate;  
    private boolean blocked;         
    private String number;

    public BankAccount(String ownerName) {
        this.ownerName = ownerName;
        this.balance = 0;
        this.openDate = LocalDateTime.now(); 
        this.blocked = false;
        this.number = generateAccountNumber();
    }

    public boolean deposit(int amount) {
        if (blocked || amount <= 0) {
            System.out.println("Операция невозможна");
            return false;
        }
        balance += amount;
        return true;
    }


    public boolean withdraw(int amount) {
        if (blocked || amount <= 0 || amount > balance) {
            System.out.println("Операция невозможна");
            return false;
        }
        balance -= amount;
        return true;
    }

    public boolean transfer(BankAccount otherAccount, int amount) {
        if (blocked || otherAccount.isBlocked() || amount <= 0 || amount > balance) {
            System.out.println("Операция невозможна");
            return false;
        }

        if (this.equals(otherAccount)) {
            System.out.println("Нельзя перевести деньги на тот же счет");
            return false;
        }

        balance -= amount;
        otherAccount.balance += amount;
        return true;
    }

    private String generateAccountNumber() {
        Random random = new Random();
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 8; i++) {
            sb.append(random.nextInt(10));
        }
        return sb.toString();
    }

    public String getOwnerName() {
        return ownerName;
    }

    public int getBalance() {
        return balance;
    }

    public LocalDateTime getOpenDate() {
        return openDate;
    }

    public boolean isBlocked() {
        return blocked;
    }

    public void setBlocked(boolean blocked) {
        this.blocked = blocked;
    }

    public String getNumber() {
        return number;
    }

    @Override
    public String toString() {
        String status = blocked ? "заблокирован" : "активен";
        return "Номер счета: " + number +
               " | Владелец: " + ownerName +
               " | Баланс: " + balance +
               " | Дата открытия: " + openDate.toLocalDate() +
               " | Статус: " + status;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        BankAccount other = (BankAccount) obj;
        return number.equals(other.number);
    }
    
    @Override
    public int hashCode() {
        return number.hashCode();
    }

}
