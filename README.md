# Weather Information Service — Project
This Project implements a weather information service using Java and the Open-Meteo API. The application allows users to get current weather data, compare weather data between supporting locations, and finding the location with the highest wind speed through a command-line interface.

## Team Members
Pranavsiva Sureshkumar

## Running the Application
In order to build the program run the following:
```bash
mvn compile
```
Then Click run on Main.java
## Run tests

```bash
mvn clean test
```

## Design

The major components of this project, are split into the following layers,model,exception, provider, service, and CLI layers for loose coupled classes that are easily modifiable in the future. The CLI contains the startInterface method to start the Application, and designs how the output should be formatted. While the logic of creating the output, lives in the Service layer, or the WeatherService class. The WeatherService class has the core logic to create the output, for example it has the dependency injection to the WeatherProvider, and can call the API and put the current weather for a given location, only this class has access to the WeatherProvider than can call the API and the Provider layer. Main's sole purpose is to call the CLI method startInterface to start the application, and have all the locations in the list, that are supported by the program.The model layer is used to structure and hold the Weather Data, Location Data, and WeatherService method output for it.It also neatly format the variables into classes so that its easily readable and understandable.

## Technologies Used
- Java 25
- Maven
- JUnit
- Open-Meteo API


## Example Application Commands & Output
### Strongest Wind Output
<img width="938" height="164" alt="Screenshot 2026-11-29 191934" src="https://github.com/user-attachments/assets/1ad5d936-3dc5-4470-8187-ece0bd78e9d1" />

- The above image shows the additional feature that I implemented, where  WeatherService checks the list of supported locations and finds the location with the highest wind speed.
### Compare  Output
<img width="1249" height="458" alt="Screenshot 2026-11-29 191943" src="https://github.com/user-attachments/assets/52802c61-6803-4725-8c15-5a9db26bde6d" />
- The above image showcases the repurposed renderBar function, which makes the comparison between 2 supported locations more visually appealing by comparing the temperature, apparent temperature, and wind speed.

### Current Weather Output

<img width="1466" height="189" alt="Screenshot 2026-11-29 192006" src="https://github.com/user-attachments/assets/17798ce7-3f59-42bc-a6d5-f9e89b5fc0f1" />
- The above image shows the application getting the current weather data for Los Angeles and formatting the output through the CLI layer.


## Interfaces

The interface that I used is WeatherDataProvider, because this allows for us to change the not only the OpenMeteoWeatherProvider down the line, it also allows for us to be able to use a FakeProvider in our test cases. Interfaces are mainly used like a contract, it just tells us what futureProviders should have and what methods they would need to have met the contract requirements.

## Dependency Injection

The Dependency Injection I used in this Project, include a WeatherService dependency Injection to WeatherCLI so that it has access to WeatherService. A dependency injection of the OpenMeteoWeatherProvider in our Weather Service. The benefit of dependency injection is that it creates loosely coupled classes, so that they can be replaced and passed as a dependency injection. For example, if we put all our logic in one Main file including API calls, service logic, and Weather CLI, it creates a problem because when developers in the future want to make changes to the application. It doesn't allow for them to change the small part that they want to change, instead they would have spent more time refactoring the code. Wheres if we used splitting the logic into layers, and using dependency injections, it would be become more clear, and offer a more direct way of changing an API Provider, and just add the dependency injection as required.

## Testing

The application is tested without the live API, by creating a Provider only for tests, where the values for weather Data is more predictable and testable. I TestDataProvider to hold hardcoded test values, so that I can expect the output to be the same every time the test runs. The other test for the provider itself, is the WeatherDataProviderFailTest class, this class tests what custom error should be thrown in the case of an WeatherAPi error, it would be a WeatherAPIException. 

## Java 25 Features

The Java 25 features that I used included pattern matching, which given in started code. I also used records to store and format the output of the service functions in WeatherService class.

## Additional Feature

The additional Feature that I implemented is finding the strongest wind in a list of supported Locations. The weatherService checks the list of supported locations, and finds the WeatherData for each location, then computes the location with the highest wind speeds. For the compare function I also repurposed the renderBar function, to give the user a more visually appealing compare with 2 locations, compares the temperature, apparent Temperature, and the wind speed using the repurposed renderBar function. 

### Design Reflection Questions
1. What responsibilities were combined in the original starter code that you separated during refactoring?
   Before Main contained the API call, error handling, a record model to hold the data, and also to output to the terminal. I separated the API call into its own WeatherProvider after creating an interface that sets the contract for that provider. The command line output is separated into its own CLI layer, and handles all formatting of printing the output returned from the service layer. The service layer handles all calls to call on the provider, getting WeatherData, all command logic and their respective output. I also created custom exception, that handle and describe what the error could be, using messages, that was my error handling strategy. 
2. How does programming to WeatherDataProvider make the program easier to change?
   Programming to WeatherDataProvider makes the program easier to change, because we have interface all classes that implement that contract or interface, are required to design the method get. For example, if we were to replace our provider with a new one, we would not have to touch the service or CLI layer much to change the WeatherProvider as long as they implement and have the overridden function. 
3. How does dependency injection make WeatherService easier to test?
   Dependency injection makes WeatherService easier to test by, separating the logic of printing to terminal, and also separating Weather service having or creating a WeatherProvider itself. Which allows me to pass a FakeDataProvider to have values that are hardcoded and easy to test. 
4. Why should unit tests avoid depending on the live weather API?
   The unit tests should void depending on teh live weather API because if a connection go downs, it would produce incorrect test results. We also don't want to test on the real data, because it can actively change, since it dynamically changes, we would not be able to assert and know for certain what value would be returned from service logic. 
5. If the current weather API were replaced with a completely different provider, which parts of your
   application would need to change? Which parts should not need to change?
   The only parts I would have to change, if I used a different weather provider would be to create the definition of the weatherProvider and have that implements the interface WeatherDataProvide, and change main to use the new provider. This provider will need to have the right implementation for getting the weatherData from correctly handling the output so it matches whats expected from the service layer. WeatherCLI and WeatherService would not need to change much.  
https://open-meteo.com/en/docs
