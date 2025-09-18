package cashking.accsessdata;

import cashking.core.Bank;

public interface CashkingAccess {
    
    public Bank getBank();
    
    public void updateBank();

    public double getBalance();

    public void deposit(double amount);

    public void withdraw(double amount);

    public void logInUser(String idNum, String password);

    public boolean newUser(String idNum, String password);

    public void reInitialize();
    
}
