![Project logo](docs/images/taf_logo.jpg)

# TEST AUTOMATION FRAMEWORK
### Prototype
### Universal
#### Technologies and Frameworks:
- Java 25
- Selenium-webdriver
- Serenity BDD
  - REST-Assured
  - JUnit 5
  - Serenity Reporting
- Cucumber
- Slf4j-logback
- Lombok

### To run tests:
  ```
  $ ./gradlew clean test aggregate -Denv=uat
  $ ./gradlew test -Denv=uat -Dcucumber.filter.tags="@runThisTest"
  $ ./gradlew test -Dgroups=excluded
  $ ./gradlew test -DincludeTags=excluded
  ```

### Junit5 run configuration:
  ```
  module     | tafproptotype.test
  VM options | -Denv=uat -Dcucumber.filter.tags="(@runIt) and not (@ignored or @pending)"
  ```

#### Generate Serenity BDD report
After test execution Serenity will generate some files in folder `build/site/serenity`. Execute next gradle task:
  ```
  $ gradle aggregate
  ```

##### Running Serenity-Cucumber tests directly from IDE
_(source: https://johnfergusonsmart.com/running-cucumber-serenity-feature-files-directly-intellij/)_

* Install **`Lombok`** IDEA plugin;
* Set up annotation processing `File` > `Settings` > `Build Execution Deployment` > `Compiler` > `Annotation Processors`
  ; and set `enable annotation processing` checkbox




 