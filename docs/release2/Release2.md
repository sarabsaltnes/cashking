# Cashking - Second release

Releasedate: 10-10-2024

## Summary

For the second release, Cashking has gone through some serious structural changes. The app is now re-built to have a full, three-layered architecture using modules. The three different modules each handle one of the following: Core logic, user interface or persistence.

## New features

* Persistence - The app is now persistent, meaning that a user can reopen the app and read the bank balance he/she had when closing the app.
* User feedback - When a user is trying to deopsit or withdraw a negative amount of money, Cashking is showing a message telling the user that this is an illegal action.

To be able to add these features, the following methodes has been updated:

* Modfied UserAccount in the core module to only accept positive numbers.
* Modified FileHandler in persistence module to write to a JSON file.
* Modified CashkingController in the FXUI module to give feedback when a user is trying to depoist or withdraw invalid input.

## Missing features

* Owning multiple accounts: We have yet not made it possible for a user to keep more than one account.
* Login: We have not yet connected the accounts to a specific user. As a result, the app can only be used by one user per computer.

## Reflections

* **Work habits**: When continuing to develop Cashking, pair programming came in handy. Having one person programming and another one overseeing the programming made it easier to detect possible bugs during the programming phase, making the review phase much quicker. We´ve worked in pairs, where the pairs has taken turns implementing the naturally next phase of Cashking, or individually. Regardless of working in pairs or individually, we´ve done most of the work at school, making it easier to co-operate with each other or the other pair, as well as allowing everyone to be up to date on the newest implementations to the project.
* **Work flow**: We´ve used GitLab to create issues for every improvement done in Cashking. The improvements has been implemented in seperate branches. We´ve made sure that everyting seems to work before pushing changes made in a branch to GitLab. As we´ve mostly done pair programming, we have not made specific rules about having someone review your changes before commiting, as this is beeing done during the pair programming.
* **Code quality**: Cashking uses JUnit to test its functionality. We have implemented Spotbugs and Checkstyle to help detect possible future bugs and make sure our code follows standard code conventions.
* **Desktop vs app saving**: As a bank app, it is crucial that Cashking always shows the correct balance of a user's account. With desktop saving, Cashking can risk the user not remembering to hit "save" after performing an action in his/her account, leading to the app showing an incorrect balance after performing a transaction. To prevent this possible issue, Cashking uses app saving. This means that the app automatically saves account changes, without the user needing to perform any action.

## Known issues

* The JUnit tests of the FXUI module can only be run using Maven.
* When running mvn test, jacoco-reports for persistance and core are automatically generated. We have not managed to generate a jacoco-report for the fxui-module.

## Future Improvements

As we still have time to develop Cashking, we wish to add some of the following features:

* Ability to own multiple accounts
* Ability to transfer money between accounts belonging to the same user
* Login
* Admin Page: Enables the administrator to view user data and transactions from users.
