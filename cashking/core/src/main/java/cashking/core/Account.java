package cashking.core;

public interface Account {

    public void deposit(Double amount);

    public void withdraw(Double amount);

    public Double getBalance();

}
