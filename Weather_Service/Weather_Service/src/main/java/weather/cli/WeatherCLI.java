package weather.cli;

import weather.exception.InvalidLocationException;
import weather.exception.WeatherApiException;
import weather.exception.WeatherDataException;
import weather.model.StrongestWindResult;
import weather.model.WeatherCompareResult;
import weather.model.WeatherData;
import weather.model.WeatherSummary;
import weather.service.WeatherService;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

import static java.lang.IO.println;

public class WeatherCLI {
    private final WeatherService weatherService;

    public WeatherCLI(WeatherService weatherService){
        this.weatherService=weatherService;
    }

    private List<String> parseCommand(String input){
        input=input.trim();

        List<String> paramList=new ArrayList<>();

        if(input.contains("\"")){
            String inputCopy=input;
            String param="";
            boolean enteredQuotes=false;

            for(int i=0;i<input.length();i++) {
                char charAtIndex = input.charAt(i);

                if (charAtIndex == '"') {

                    enteredQuotes = !enteredQuotes;

                } else if (charAtIndex == ' ' && !enteredQuotes) {

                    if (!param.isEmpty()) {

                        paramList.add(param);
                        param = "";

                    }
                } else {
                    param = param + charAtIndex;
                }
            }
            if(! param.isEmpty()){
                paramList.add(param);
            }


        }else{

            String[] paramSingleSpace= input.split(" ");

            paramList.addAll(Arrays.asList(paramSingleSpace));

        }


        return paramList;
    }

    private void help(){
        System.out.println("All Commands Supported Include The Following:");
        System.out.println("help : Lists All Commands & What Actions They Perform");
        System.out.println("locations : Lists All Locations That Are Supported By The Application");
        System.out.println("strongestwind : Prints the city with the strongest wind speeds.");
        System.out.println("current <location> : Current takes a location/City Name & Displays The Weather Statistics");
        System.out.println("compare <location1> <location2> : Compares 2 Locations & compares the Weather Statistics Between Them");
        System.out.println("summary <location> : Creates A Readable Sentence Or Short Description Of The Weather Conditions");
        System.out.println("quit : Correctly Exits The Application");
    }
    private void locations(){
        List<String> locations=weatherService.getAllSupportedLocations();

        for (String location : locations) {
            System.out.println(location);
        }

    }
    private void current(String location) throws WeatherDataException, InvalidLocationException, WeatherApiException {
        WeatherData weatherData=weatherService.getWeatherData(location);
        double temp=weatherData.getTemperature();
        double appTemp=weatherData.getApparentTemp();
        double windSpeed=weatherData.getWindSpeed();
        int winDir=weatherData.getWindDirection();


                renderBar(location,"Temperature           |",temp,"°F ");
                renderBar(location,"Apparent Temperature  |",appTemp,"°F ");
                renderBar(location,"Wind Speed            |",windSpeed,"mph");

        System.out.print(location+"         | Wind Direction        |  ");

        if(winDir<=22 && winDir>=0 || winDir<=360 && winDir>=338){
            System.out.println("North Direction  ]");
        }else if(winDir>=23 && winDir<=67){
            System.out.println("NorthEast Direction  ]");

        }else if(winDir>=68 && winDir<=112){
            System.out.println("East Direction  ]");

        }else if(winDir>=113 && winDir<=157){

            System.out.println("SouthEast Direction  ]");
        }else if(winDir>=158 && winDir<=202){

            System.out.println("South Direction  ]");
        }else if(winDir>=203 && winDir<=247){

            System.out.println("SouthWest Direction  ]");
        }else if(winDir>=248 && winDir<=292){

            System.out.println("West Direction  ]");
        }else if(winDir>=293 && winDir<=337){

            System.out.println("NorthWest Direction  ]");
        }



    }
    private void summary(String location) throws WeatherDataException, InvalidLocationException, WeatherApiException {
        WeatherSummary weatherSummary=weatherService.getSummaryDetails(location);
        double temp=weatherSummary.temperature();
        double appTemp=weatherSummary.apparentTemperature();
        String city =weatherSummary.city();
        double windSpeed=weatherSummary.windSpeed();
        String windDirection=weatherSummary.windDirection();
        System.out.println("The "+city +" has Temperature of "+temp+"°F. The temperature feels like "+appTemp+" °F.");
        System.out.println("The "+city +" has wind speeds of "+windSpeed+" miles per hour, wind is moving in the "+windDirection+" direction.");
    }
    private void compare(String location1, String location2) throws WeatherDataException, InvalidLocationException, WeatherApiException {
        WeatherCompareResult weatherCompareResult=weatherService.compareLocations(location1,location2);
        WeatherData weatherData1=weatherCompareResult.weatherData1();
        WeatherData weatherData2=weatherCompareResult.weatherData2();

        renderBar(location1,"Temperature           |",weatherData1.getTemperature(),"°F ");
        renderBar(location2,"Temperature           |",weatherData2.getTemperature(),"°F ");

        System.out.println();

        renderBar(location1,"Apparent Temperature  |",weatherData1.getApparentTemp(),"°F ");
        renderBar(location2,"Apparent Temperature  |",weatherData2.getApparentTemp(),"°F ");

        System.out.println();

        renderBar(location1,"Wind Speed            |",weatherData1.getWindSpeed(),"mph");
        renderBar(location2,"Wind Speed            |",weatherData2.getWindSpeed(),"mph");

        System.out.println();

        System.out.println(location1+"         | Wind Direction        |  "+ weatherCompareResult.windDirection1()+"  ]");
        System.out.println(location2+"         | Wind Direction        |  "+ weatherCompareResult.windDirection2()+"  ]");
    }
    private void strongestWinds() throws WeatherDataException, InvalidLocationException, WeatherApiException {
        StrongestWindResult result=weatherService.findStrongestWind();

        System.out.println("The city with the strongest winds is "+result.city());
        System.out.println("With wind speeds reaching "+result.windSpeed()+" mph");
    }

    public void startInterface() {
        println("🌤️ Initializing Real-Time Multi-City Weather Service...");
        Scanner scanner=new Scanner(System.in);

        System.out.println("Weather Information Service");

        while(true) {

            System.out.print("weather> ");
            String lineInput = scanner.nextLine();
            List<String> paramsList = parseCommand(lineInput);
            try {


                switch (paramsList.size()) {
                    case 1:
                        if (paramsList.getFirst().equals("help")) {
                            help();
                        } else if (paramsList.getFirst().equals("locations")) {
                            locations();
                        } else if (paramsList.getFirst().equals("strongestwind")) {
                            strongestWinds();
                        } else if (paramsList.getFirst().equals("quit")) {
                            System.out.println("Exiting Weather Information Service...");
                            scanner.close();
                            return;
                        } else {
                            System.out.println("Unknown Command, use Help for supported Commands");
                        }
                        break;
                    case 2:
                        if (paramsList.getFirst().equals("current") ) {
                            current(paramsList.get(1));
                        } else if (paramsList.getFirst().equals("summary") ) {
                            summary(paramsList.get(1));
                        } else {
                            System.out.println("Unknown Command, use Help for supported Commands");
                        }
                        break;
                    case 3:
                        if (paramsList.getFirst().equals("compare") ) {
                            compare(paramsList.get(1), paramsList.get(2));
                        } else {
                            System.out.println("Unknown Command, use Help for supported Commands");
                        }
                        break;
                    default:
                        System.out.println("Invalid Number of Arguments");
                        break;
                }

            }catch(WeatherDataException e){
                System.out.println("Weather Data Error Occurred: "+e.getMessage());
            }catch(WeatherApiException e){
                System.out.println("Weather API Error Occurred: "+e.getMessage());
            }catch(InvalidLocationException e){
                System.out.println("Location Data Error Occurred: "+e.getMessage());
            }
        }

    }





    static void renderBar(String city,String valueName, double value, String units) {
        System.out.printf("%-15s | %s %5.1f%s [", city, valueName, value , units);
        int barLength = (int) Math.max(0, value / 2);

        for (int j = 0; j < barLength; j++) {
            System.out.print("■");
        }
        for (int j = barLength; j < 40; j++) {
            System.out.print(" ");
        }
        println("]");
    }
}

