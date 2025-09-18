# Cashking - Third release

Releasedate: 14-11-2024

## Summary

During this release, we changed our minds to focus on extending the app to consist of a bank that contains several users, and each user have its own user account. In addition we focused on implementing a REST-API to connect the client to the server.

As we started this project we imagined creating a bank-application where a user could have different accounts, such as a user account, savings account and credit account. For this release we instead decided to focus on extending the app to consist of a bank that contains several users, and each user have its own user account. To implement these changes we had to make it possible for a client to create a new user, and log into existing users in the bank. When logged into a user, the client is now able to deposit and withdraw money from the account related to his/her user.

For further description of the REST-API, please see the [README.md](cashking/springboot/README.md) in the Springboot module.


## New features
**Extended functionality**:
The user interface of the app now consists of a total of four views. When the app initially is opened, the client is met by a main page where the client can choose to go to the page for creating a new user, or the page for logging into an existing user. After either logging into an existing user or creating a new user, the client is able to manage the balance of the user account connected to this user. The client is also able to navigate to the main page from the login page and the new user page by clicking a "cancel"-button. The user is also able to log out of his/her account to navigate back to the main page.

**Extended feedback**:
The client is given feedback when trying to send invalid requests. On the LoginPage the client is given feedback when trying to create a user with invalid ID-number or invalid password. In addition the client is given feedback when trying to log into a user that does not exist in the bank or using wrong password.

## New classes and files
### fxui:
#### ui:
* `LoginController.java`
* `MainPageController.java`
* `NewUserController.java`

#### accessdata:
* `CashkingLocalAccess.java`
* `CashkingRemoteAccess.java`

#### resources:
* `LoginPage.fxml`
* `MainPage.fxml`
* `NewUser.fxml`

### core:
* `User.java`

### springboot:
* `CashkingApplication.java`
* `CashkingController.java`
* `CashkingService.java`

### persistance:
* `UsersOverview.java`

 

## Reflections

**Workflow**:

We tried to actively use the features of GitLab to achieve an organized and efficient workflow. For this release, as in release1 and realease2, we created an own milestone. For each task we had to resolve, we created issues related to this milestone. When doing so we could keep an overview of the unstarted, ongoing and completed issues related to this release. In each issue we gave a more detailed description of the task. In addition, we used labels to connect the issues to different aspects of the developing progress and user stories if relevant. We also used the labels to describe the urgency of the task. 

Throughout the project we also focused on working on different branches. We have focused on connecting the different branches to related issues so that when merging a branch into master we could consider this issue closed. To divide the different tasks to be solved by a branch, we often made subbranches from this branch. Working in this way made it possible to divide a task into smaller tasks and solve these in subbranches. We also made such subbranches when trying to solve a task using different techniques. When working on different branches we were able to work more isolated on different tasks. This led to less merge-conflicts, as we avoided to make changes in the same classes and files. 

We also implemented work habits to ensure the integrity of the master branch. We had a rule: The main branch should always be able to run using the command "mvn clean install". This meant that before merging a branch into master we had to make sure that mvn was able to run in the respective branch. We used merge-requests to merge branches to master. In doing so, we always had one other member of the group checking the code before merging it to master. We did not actively use the "approve"-function in gitlab as we often gave an oral feedback. These habits ensured that the master branch kept its integrity.

As in release2 we initially decided to be pair-programming. We split the initial tasks of creating the REST-API and expanding the functionality of the app between our two pairs. But as one of our group-member had to withdraw from the project, we were not able to pair program throughout the whole project. This lead to us prioritizing developing the REST-API, leaving one of our group members working on her own. As we finished implementing the REST-API, we all worked on different testing-tasks. We've done mostly all developing sitting together at school, making it easy for us to help each other. This has lead to us not using code-review in gitlab as often as we might have wanted to if we had worked more on our own.

**Code quality**:

To ensure code quality we have implemented Spotbugs and Checkstyle to help detect possible future bugs and make sure our code follows standard code conventions. 
The functionality of our code is tested by testclasses in all our modules. To check the testcoverage of our tests we use Jacoco plugin to generate reports of this. As we were three group members for this release we decided to aim for an average of at least 80% testcoverage in each module. 

Note: Checkstyle compares our code to the format defined in the google_checks.xml-file. The format defined in the xml-file uses a different indentation level than we use in our code. This leads to several minor warnings when running the app. 


## Missing features

### Developing logic:
As we started working on this release we wanted to make it possible for a owner of the bank to keep an overview of the users of the bank as well as the transactions made in the bank. As we were only three active members working on this release we were not able to make this extension.

## Future Improvements
As for future improvements, we would like to add the ability of a owner of the bank to be able to keep an overview of the users in the bank and the transactions of the bank. In addition to this we would want the users of the bank to be able to have different accounts.
