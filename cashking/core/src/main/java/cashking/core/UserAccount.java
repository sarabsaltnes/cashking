package cashking.core;

public class UserAccount implements Account{
    
    private Double balance;

    /**
     * Empty constructor for the UserAccount class.
     * Must have it for Jackson to be able to create User objects from the JSON file.
     */
    public UserAccount() {}
    
    /**
     * Constructor for the UserAccount class.
     * 
     * @param amount    The amount to be deposited to the account.
     */
    @JsonCreator
    public UserAccount(@JsonProperty("balance") Double amount) {
        this.balance = amount;
    }

    /**
     * Deposits the given amount to the account.
     * 
     * @param amount    The amount to be deposited to the account.
     * 
     * @throws IllegalArgumentException if the amount to be deposited is less than zero.
     */
    @Override
    public void deposit(Double amount) {
        if (amount < 0.0) {
            throw new IllegalArgumentException("Must be a positive amount");
        }
        this.balance += amount;
    }

    /**
     * Withdraws the given amount from the account.
     * 
     * @param amount    The amount to be withdrawn from the account.
     * 
     * @throws IllegalArgumentException if the amount to be withdrawn is less than zero.
     * @throws IllegalArgumentExcpetion if the balance of the account after withdrawl is less than zero.
     */
    @Override
    public void withdraw(Double amount) {
        if (amount < 0.0) {
            throw new IllegalArgumentException("Must be a positive amount");
        }
        if (this.balance - amount < 0){
            throw new IllegalArgumentException("Insufficient funds");
        }
        this.balance -= amount;
    }

    /**
     * Gets the balance of the account.
     * 
     * @return  The balance of the account.
     */
    @Override
    public Double getBalance() {
        return this.balance;
    }


    /**
     * Method to compare the balance of this account with the balance of another account.
     * 
     * @param accountToCompare  The account to compare with
     * 
     * @return  true, if the balance of this account is equal of the balance of accountToCompare,
     *          false otherwise
     */
    public boolean equalsForAccount(UserAccount accountToCompare) {
        if (this.getBalance().equals(accountToCompare.getBalance())) {
            return true;
        }
        return false;
    }
}
