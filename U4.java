class Account {
    private int accNo;

    Account(int accNo) {
        this.accNo = accNo;
    }

    int getAccNo() {
        return accNo;
    }

    void interest() {
        System.out.println("Normal Interest");
    }
}

class SavingAccount extends Account {
    SavingAccount(int accNo) {
        super(accNo);
    }

    void interest() {
        System.out.println("Savings Interest");
    }
}

public class U4 {
    public static void main(String[] args) {
        Account a = new SavingAccount(101);
        a.interest();
    }
}