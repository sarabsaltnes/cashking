package cashking.core;

public class User {
    
    private String IDnum;
    private String password;
    private UserAccount account;
    
    /**
     * Must have an empty constructor for Jackson to be able to create User objects from the JSON file.
     */
    public User() {}

    /**
     * Constructor for the User class.
     * 
     * @param iDnum     The ID number of the user
     * @param password  The password of the user
     * @param account   The account of the user
     */
    @JsonCreator
    public User(@JsonProperty("idnum") String iDnum,
                @JsonProperty("password") String password,
                @JsonProperty("account") UserAccount account){
                
        setIDnum(iDnum);
        setPassword(password);
        this.account = account;
    }

    /**
     * Method to set the ID number of a user
     * 
     * @param iDnum The ID number of the user
     * 
     * @throws IllegalArgumentException if the given IDnumber does not follow given criteria, as specified in checkUsername method
     */
    private void setIDnum(String iDnum) { 
        if (!checkUsername(iDnum)) {
            throw new IllegalArgumentException("Failed to create new user. ID-number must be 11 numbers, and password must consist of at least 5 letters and a number");
        }
        this.IDnum = iDnum;
    }

    /**
     * Method to set the password of a user
     * 
     * @param password The password of the user
     * 
     * @throws IllegalArgumentException if the given password does not follow given criteria, as specified in checkPassword method
     */
    private void setPassword(String password) {
        if (!checkPassword(password)) {
            throw new IllegalArgumentException("Password must be of length 5 and contain at least one number");
        }
        this.password = password;
    }

    /**
     * Sets the account of the User
     * @param account the account to be set as this users account
     */
    public void setAccount(UserAccount account) {
        this.account = account;
    }

    /**
     * Method to get the ID-number of the User
     * @return the ID-number of the user as a String
     */
    public String getIDnum() {
        return IDnum;
    }

    /**
     * Method to get the password of the User
     * @return the password of the User as a string
     */
    public String getPassword() {
        return password;
    }

    /**
     * Method to get the account of this User
     * @return the UserAccount of this user
     */
    public UserAccount getAccount() {
        return account;
    }

    /**
     * Method to check if a password is valid
     * A password is valid if it is longer than five characters and consists of at least one number
     * 
     * @param password The password to check validity of
     * 
     * @return true, if the password follows the given criteria. False otherwise
     */
    public boolean checkPassword(String password) {
        boolean isValid = true;
        if (password.length() < 5) {
            isValid = false;
        }
        boolean containsNum = false;
        for (char c : password.toCharArray()) {
            if (Character.isDigit(c)) {
                containsNum = true;
                break;
            }
        }
        return (isValid && containsNum);
    }

    /**
     * Method to check if a username is valid
     * A username is valid if it is exactly eleven characters and only consists of numbers
     * 
     * @param password The username to check validity of
     * 
     * @return true, if the username follows the given criteria. False otherwise
     */
    public boolean checkUsername(String username) {
        boolean isValid = true;
        if (username.length() > 11 || username.length() < 11) {
            isValid = false;
        }
        boolean allNum = true;
        for (char c : username.toCharArray()) {
            if (!Character.isDigit(c)) {
                allNum = false;
                break;
            }
        }
        return (isValid && allNum);
    }
}
