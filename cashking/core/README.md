# Core module

This module contains the core logic of Cashking.

## Content

Classes:

* [Account](core/src/main/java/cashking/core/Account.java): An interface declearing methods to deposit and withdraw money, as well as checking the balance of an account.
* [Bank](core/src/main/java/cashking/core/Bank.java): A class to keep track of the different accounts connected to a bank. Contains methods to add, remove, get and set users, as well as checking if a user is registered in the bank.
* [JsonCreator](core/src/main/java/cashking/core/JsonCreator.java): Class. Used to help Jackson choose which constructor to use when deserializing JSON objects.
* [JsonProperty](core/src/main/java/cashking/core/JsonProperty.java): Class. Used to help JSON map Java objects correctly.
* [User](core/src/main/java/cashking/core/User.java): Class that defines a user object. A user has a ID number, a password and one account. The class contains methods to set and get the ID number, password and account of a user and methods to check that the ID number and password are valid. ID numbers must be 11 numbers. Passwords must be at least five characthers and contain at least one number.
* [UserAccount](core/src/main/java/cashking/core/UserAccount.java): Implements the Account interface. Defines the methods to deposit and withdraw money and checking the balance of the account, as well as a method to compare the balance of two UserAcounts.

Tests:

* [BankTest](core/src/test/java/cashking/core/BankTest.java): Tests the methods of the bank class.
* [UserAccountTest](core/src/test/java/cashking/core/UserAccountTest.java): Tests the methods of the UserAccount class.
* [UserTest](core/src/test/java/cashking/core/UserTest.java): Tests the methods of the User class.

In addition to classes and tests, the module contains a module-info and a pom-xml file, declearing this modules depedencies to other modules in the project and extra confgiurations and plug-ins.

## Running

* The module can be built using the command: **mvn clean install**
* The tests in the module can be run using the command: **mvn test**
* Note: As the core module is indepedent of the other modules, the module can be built regardless of the other already beeing built.

## Dependecies and plugins

The core module uses the same depedencies and plugin configurations as the parent pom. The module is not depedent of any other modules in the project.

## Interaction with other modules

The core module is not dependent of the FXUI or persistence module, the two other modules are dependent of the core module.
