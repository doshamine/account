package account;

public abstract class Account {
    protected long balance;

    public Account(long balance) {
        this.balance = balance;
    }

    public boolean add(long amount) {
        this.balance += amount;
        return true;
    }

    public boolean pay(long amount) {
        this.balance -= amount;
        return true;
    }

    public boolean transfer(Account account, long amount) {
        return this.pay(amount) && account.add(amount);
    }

    public long getBalance() {
        return this.balance;
    }
}
