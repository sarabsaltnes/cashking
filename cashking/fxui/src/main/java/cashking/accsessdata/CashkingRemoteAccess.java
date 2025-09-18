package cashking.accsessdata;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

import com.fasterxml.jackson.databind.ObjectMapper;

import cashking.core.Bank;

public class CashkingRemoteAccess implements CashkingAccess{

    private ObjectMapper objectMapper = new ObjectMapper();
    private URI uri = null;

    /**
     * Establishes the connection URI for interacting with the remote server
     * The default URI is set to "http://localhost:8080/api/".
     */
    private void connect() {
        try {
            if (uri == null){
                this.uri = new URI("http://localhost:8080/api/");
            }
        } catch (Exception e){
            System.out.println("Could not find URI");
        }
    }

    /**
     * Retrieves the current state of the bank, including all users, by making a GET request to the remote server
     * 
     * @return a new Bank instance with users from the remote server's response
     * @throws RuntimeException if the request fails or if the response cannot be processed
     */
    @Override
    public Bank getBank() {
        connect();
        try {
            HttpRequest request = HttpRequest.newBuilder(uri.resolve("bank"))
            .header("Accept","application/json")
            .GET()
            .build();

            HttpResponse<String> response = HttpClient.newBuilder()
            .build()
            .send(request, HttpResponse.BodyHandlers.ofString());
            System.out.println(response);
            Bank bank = objectMapper.readValue(response.body(), Bank.class);
            Bank returnBank = new Bank();
            returnBank.setUsers(bank.getUsers());
            return returnBank;
        }
        catch (InterruptedException | IOException e){
            System.out.println(e.getMessage());
            throw new RuntimeException("Failed to get Bank");
        }
    }

    /**
     * Saves the bank data by sending a POST request to update the data in the remote server to the file
     */
    @Override
    public void updateBank() {
        connect();
        try {
            HttpRequest request = HttpRequest.newBuilder(uri.resolve("update"))
            .header("Accept", "application/json")
            .header("Content-Type", "application/json")
            .POST(HttpRequest.BodyPublishers.noBody())
            .build();

            HttpResponse<String> response = HttpClient.newBuilder()
            .build()
            .send(request, HttpResponse.BodyHandlers.ofString());

        // checks the response
        if (response.statusCode() == HttpURLConnection.HTTP_OK) {
            System.out.println("Bank updated successfully.");
        } else {
            System.out.println("Failed to update bank: " + response.body());
        }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * Reinitializes the bank by sending a POST request to reset the bank data on the remote server to the data saved in the current file
     */
    public void reInitialize(){
        connect();
        try{
            HttpRequest request = HttpRequest.newBuilder(uri.resolve("reinitialize"))
                .header("Accept", "application/json")
                .header("Content-Type", "application/json")
                .POST(HttpRequest.BodyPublishers.noBody())
                .build();

                HttpResponse<String> response = HttpClient.newBuilder()
                .build()
                .send(request, HttpResponse.BodyHandlers.ofString());

            // checks the response
            if (response.statusCode() == HttpURLConnection.HTTP_OK) {
                System.out.println("Bank updated successfully.");
            } else {
                System.out.println("Failed to update bank: " + response.body());
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * Retrieves the balance of the currently logged-in user by sending a GET request to the server
     * 
     * @return the balance of the logged-in user's account
     * @throws RuntimeException if the request fails or if the server responds with an error
     */
    @Override
    public double getBalance() {
        connect();
        try {
            HttpRequest request = HttpRequest.newBuilder(uri.resolve("balance"))
            .header("Accept","application/json")
            .GET()
            .build();

            HttpResponse<String> response = HttpClient.newBuilder()
            .build()
            .send(request, HttpResponse.BodyHandlers.ofString());
            System.out.println(response);
            Double amount = objectMapper.readValue(response.body(), Double.class);
            return amount;
        }
        catch (InterruptedException | IOException e){
            System.out.println(e.getMessage());
            throw new RuntimeException("Failed to get balance");
        }
    }

    /**
     * Deposits a specified amount into the currently logged-in user's account by sending a POST request
     * 
     * @param amount the amount to deposit
     */
    @Override
    public void deposit(double amount) {
        connect();
        try {
            
            HttpRequest request = HttpRequest.newBuilder(uri.resolve(String.format("deposit/%f", amount)))
            .header("Accept", "application/json")
            .header("Content-Type", "application/json")
            .POST(HttpRequest.BodyPublishers.ofString("{}"))
            .build();

            HttpResponse<String> response = HttpClient.newBuilder()
            .build()
            .send(request, HttpResponse.BodyHandlers.ofString());

        if (response.statusCode() == HttpURLConnection.HTTP_OK) {
            System.out.println("Deposit successful.");
        } else {
            System.out.println("Failed to deposit bank: " + response.body());
        }

        } catch (Exception e) {
            e.printStackTrace();
        }
        
    }

    /**
     * Withdraws the specified amount from the currently logged-in user's account by sending a POST request
     * 
     * @param amount the amount to withdraw
     */
    @Override
    public void withdraw(double amount) {
        connect();
        try {
            HttpRequest request = HttpRequest.newBuilder(uri.resolve(String.format("withdraw/%f", amount)))
            .header("Accept", "application/json")
            .header("Content-Type", "application/json")
            .POST(HttpRequest.BodyPublishers.ofString("{}"))
            .build();

            HttpResponse<String> response = HttpClient.newBuilder()
            .build()
            .send(request, HttpResponse.BodyHandlers.ofString());

        // checks the response
        if (response.statusCode() == HttpURLConnection.HTTP_OK) {
            System.out.println("Withdrawal successful.");
        } else {
            System.out.println("Failed to withdraw bank: " + response.body());
        }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * Method to log into a user with the given ID number and password by sending a GET request to the server
     * 
     * @param idNum the user's ID number
     * @param password the user's password
     * @throws IllegalStateException if login fails or if the credentials are invalid
     */
    @Override
    public void logInUser(String idNum, String password) {
        connect();
        try {
            HttpRequest request = HttpRequest.newBuilder(uri.resolve(String.format("logIn/%s/%s", idNum,password)))
            .header("Accept", "application/json")
            .header("Content-Type", "application/json")
            .GET()
            .build();

            HttpResponse<String> response = HttpClient.newBuilder()
            .build()
            .send(request, HttpResponse.BodyHandlers.ofString());

        // checks the response
        if (response.statusCode() == HttpURLConnection.HTTP_OK) {
            System.out.println("Login successful.");
        } else {
            System.out.println("Failed to log in: " + response.body());
            throw new IllegalStateException("Failed to log in. Please check password and ID-number");
        }

        } catch (Exception e) {
            e.printStackTrace();
            throw new IllegalStateException("Failed to log in. Please check password and ID-number");
        }
    }

    /**
     * Method to create a new user with the provided ID number and password by sending a POST request to the server
     * 
     * @param idNum the new user's ID number
     * @param password the new user's password
     * @return true if the user was successfully created, false otherwise
     */
    public boolean newUser(String idNum, String password) {
        connect(); 
        try{
            HttpRequest request = HttpRequest.newBuilder(uri.resolve(String.format("new/user/%s/%s", idNum,password)))
            .header("Accept", "application/json")
            .header("Content-Type", "application/json")
            .POST(HttpRequest.BodyPublishers.ofString("{}"))
            .build();

            HttpResponse<String> response = HttpClient.newBuilder()
            .build()
            .send(request, HttpResponse.BodyHandlers.ofString());

        // checks the response
        if (response.statusCode() == HttpURLConnection.HTTP_OK) {
            System.out.println("New user added successfully");
            return true;

        } else {
            System.out.println("Failed to create new user: " + response.body());
            return false;
        }
        } catch (Exception e){
        e.printStackTrace();
        return false;
        }
    }
}
