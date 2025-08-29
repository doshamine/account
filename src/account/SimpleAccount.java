package account;

public class SimpleAccount extends Account {
    public SimpleAccount(long balance) {
        super(balance);
    }

    @Override
    public boolean pay(long amount) {
        return this.balance > amount && super.pay(amount);
    }
}
