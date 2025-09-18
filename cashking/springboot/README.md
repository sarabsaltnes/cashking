# Springboot module

The Springboot module is responsible for creating the REST-server, providing a REST API for communication between the client and the server. Our group has chosen to use a Springboot-framework to implement the module. The frontend is set up to be able to use the REST-API to fetch data, by using spesific HTTP-requestes that is connected to the backend when using http://localhost:8080/api.

## Content

Classes:

* [CashkingApplication](springboot/src/main/java/cashking/springboot/CashkingApplication.java): Contains the start-method for the server applications

* [CashkingController](springboot/src/main/java/cashking/springboot/CashkingController.java): Contains the API endpoints for handeling the HTTP-request from the frontend

* [CashkingService](springboot/src/main/java/cashking/springboot/CashkingService.java): Connects the server to the logic of the application

Tests:

* [CashkingApplicationTest](springboot/src/test/java/cashking/springboot/CashkingApplicationTest.java): Tests that the HTTP-requests is connected to the rest-server.

* [CashkingServiceTest](springboot/src/test/java/cashking/springboot/CashkingServiceTest.java): Tests the methods of the service by using JUnit testing.


*We have implemented the following HTTP-requests*

* **GET /bank** - Returns the bank instance, including all users and their details. It will return status code 200 OK and the bank with its users.

* **GET /logIn/{userID}/{password}** - Logs in a user with the specified idNum {userID} and password {password}, if the user already exists. It will return status code 200 OK if login is successfull and a string indicating successful login. If the login fails, it will return status code 401 UNAUTHORIZED.

* **GET /balance** - Returns the balance of the currently logged-in user, if the user is logged in. It will return status code 200 OK and a string representing the user's current balance if successful. If it fails, it will return status code 401 UNAUTHORIZED.

* **POST /withdraw/{amount}** - Withdraws the specified amount {amount} from the currently logged-in user's account, if the user is logged in. It will return status code 200 OK and a message indicating that the withdrawal was completed. If the amount is written on an invalid format, it will return status code 400 BAD REQUEST.

* **POST /deposit/{amount}** - Deposits the specified amount {amount} from the currently logged-in user's account, if the user is logged in. It will return status code 200 OK and a message indicating the deposit was completed. If the amount format is invalid, it will return status code 400 BAD REQUEST.

* **POST /update** - Saves any recent changes to the user’s account, like withdrawals or deposits, by updating the cashking.json file. It will return a status code 200 OK and a message indicating that the update of the bank was succesful. If the update fails, it will return status code 400 BAD REQUEST.

* **POST /new/user/{userID}/{password}** - Creates a new user with specified idNum {userID} and password {password}, if the user does not already exist. It will return status code 200 OK and a message indicating that the login was succesful. If the login fails (invalid credentials), it will return status code 401 UNAUTHORIZED.

* **POST /reinitialize** - Reinitializes the bank data by reading from the cashking.json file and updating the bank. It will return status 200 OK and a message indicating the bank was reinitialized if succesful. If the reinitialization fails, it will return status code 400 BAD REQUEST.

## The Spingboot Framework

Springboot is a framework for building Java applications. It makes it easy to create a stand-alone, production-ready application and is used in this module to implement the REST-API. The rest-server is used by the frontend to communicate with the logic in the backend. The CashkingController recieve HTTP-requests from the client and is responsible for mapping the specific HTTP-request to the right method in CashkingService.

## Running the Springboot server

* Navigate to the springboot-module: **cd cashking/springboot**
* The module can be built using the command **mvn clean install**.
* Start the Springboot server **mvn spring-boot:run**.

## Testing the REST-API

We use Mockito to test the REST-API. Mockito is a framework for mocking objects. We use it to mock the HTTP-requests and test the REST-API by using a MockMvc. By using a MockMvc to mock the localhost:8080/api, we can make a simluated version of the real server. This allows us to test the API without actually running the server.

To test the CashkingController, we create a MockBean version of the CashkingService, allowing us to test the controller’s functionality isolated. It allows us to define specific responses and simulate different scenarios, independent of the actual CashkingService implementation while testing. 

## Dependencies and plugins

In addition to using the dependencies and plugin configurations of the parent pom, the Springboot module also uses the following depedency:

* **Springboot**

## Interaction with other modules

The Springboot module is dependent of both the core and persistence module, as declared in the module-info class. No other module is depedent of the Springboot module.
