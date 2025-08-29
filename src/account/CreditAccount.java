package account;

public class CreditAccount extends Account {
    private long limit;

    public CreditAccount(long balance, long limit) {
        super(balance);
        this.limit = limit;
    }

    @Override
    public boolean pay(long amount) {
        return this.balance > (amount + this.limit) && super.pay(amount);
    }
}
