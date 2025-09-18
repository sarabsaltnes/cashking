package cashking.persistance;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.core.type.TypeReference;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import cashking.core.Bank;
import cashking.core.User;

public class UsersOverview {

    private String filePath;
    private ObjectMapper objectMapper = new ObjectMapper();
    private static final String DEFAULT_FILE_PATH = "../persistance/cashking.json";
    private File jsonFile = new File(DEFAULT_FILE_PATH);

    /**
     * Constructor for the UsersOverview class
     * Uses a default file path or creates a new one based on the filePath provided.
     * Creates a new file if one does not already exist.
     * 
     * @param filePath  The filePath to use for file operations. Set to "default" to use the default filepath
     * 
     */
    public UsersOverview(String filePath) {
        if (filePath.equals( "default")){
            this.filePath = DEFAULT_FILE_PATH;
        }
        else {
            this.filePath = filePath;
        }
        this.objectMapper = new ObjectMapper();
        try {
            checkAndCreateFile();   
        }
        catch (IOException e) {
            System.err.println("Could not create the file: " + filePath);
            e.printStackTrace();
        }
    }

    /**
     * Checks if the file and its parent directories exist.
     * If not: Creates the file and parent directories.
     * 
     * @throws IOException if the file or directories cannot be created.
     */
    public void checkAndCreateFile() throws IOException{
        File file = new File(filePath);
        // Checks if the file exists, if not it is created
        if (!file.getParentFile().exists()) {
            boolean dirsCreated = file.getParentFile().mkdirs();
            if (!dirsCreated) {
                throw new IOException("Could not create the directory for the file: " + filePath);
            }
        }
        if (!file.exists()) {
            boolean fileCreated = file.createNewFile();
            if (!fileCreated) {
                throw new IOException("Could not create the file: " + filePath);
            }
        }
    }

    /**
     * Method to restore all users objects with their belonging data from the JSON file.
     * 
     * @return  The list of User objects saved to the JSON file
     */
    public List<User> restoreUsers() {
        try {
            List<User> users = objectMapper.readValue(jsonFile, new TypeReference<List<User>>(){});
            return users;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return new ArrayList<>();
    }


    /**
     * Method that first wipes the JSON file, then saves all users registered at the bank to the same JSON file.
     * 
     * @param bank  The bank object of which the users are to be saved.
     */
    public void cleanSaveUsers(Bank bank) throws IOException {
        ObjectMapper om = new ObjectMapper();
        om.writeValue(jsonFile, bank.getUsers());
    }


    /**
     * Clears the content of the JSON file.
     */
    public void clearFile() {
        try {
            objectMapper.writeValue(jsonFile, "0.0");
        } catch (IOException e) {
            e.printStackTrace();;
        }
    }

    /**
     * Method to get the filepath of the UsersOverview
     * @return the filepath as a String
     */
    public String getFilePath() {
        return this.filePath;
    }
}
