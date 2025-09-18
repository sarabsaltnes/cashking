package cashking.core;

import java.util.ArrayList;
import java.util.List;

public class Bank {

    private List<User> users;

    /**
     * Constructor for Bank class.
     */
    public Bank() {
        this.users = new ArrayList<>();
    }

    /**
     * Add account to the bank's list of users.
     * 
     * @param user   The name of the user to be added.
     * 
     * @throws IllegalArgumentException if the user is already registered.
     */
    public void addUser(User user) {
        if (users.contains(user)){
            throw new IllegalArgumentException("The user is already registered");
        }
        users.add(user);
    }

    /**
     * Removes a user from the bank's list of users.
     * 
     * @param user   The name of the user to be removed.
     * 
     * @throws IllegalArgumentException if the user is not registered at the bank.
     */
    public void removeUser(User user){
        if (!containsUser(user)){
            throw new IllegalArgumentException("The user is not registered");
        }
        users.remove(user);
    }

    /**
     * Checks if the user is already registered at the bank.
     * 
     * @param user   The user to check registration for.
     * 
     * @return       True if the user is registered at the bank. False otherwise.
     */
    public boolean containsUser(User user){
        return users.contains(user);
    }

    public boolean containsUsername(String username){
        for (User user : getUsers()){
            if (user.getIDnum().equals(username)){
                return true;
            }
        }
        return false;
    }

    /**
     * Get a list of the users registered at the bank.
     * 
     * @return  A list of users registered at the bank.
     */
    public List<User> getUsers() {
        return new ArrayList<>(users);
    }

    public User getUser(String idnum, String password) throws IllegalArgumentException{
        for (User user: users){
            if (user.getIDnum().equals(idnum) && user.getPassword().equals(password)){
                return user;
            }
        }
        throw new IllegalArgumentException("Failed to log in. Please check password and ID-number");
    }

    /**
     * Sets the bank's list of users to the specified list.
     * Note: This method replaces the existing list of users with a new list.
     * 
     * @param users  A list of users to be registered at the bank.
     *                  Note: Using a copy of the provided list to avoid modifications in the original list.
     */
    public void setUsers(List<User> users) {
        this.users = new ArrayList<>(users);
    }  
}
