package weather.service;

import weather.exception.InvalidLocationException;
import weather.exception.WeatherApiException;
import weather.exception.WeatherDataException;
import weather.model.*;
import weather.provider.WeatherDataProvider;

import java.util.*;


public class WeatherService {
    private final WeatherDataProvider weatherDataProvider;
    private final List<Location> locations;

    public WeatherService(WeatherDataProvider weatherDataProvider, List<Location> locations){
        this.weatherDataProvider=weatherDataProvider;
        this.locations = locations;
    }

    public List<String> getAllSupportedLocations(){
        List<String> supportedNames = new ArrayList<>(List.of());
        for (Location location : locations) {
            supportedNames.add(location.getCity());
        }
        return supportedNames;
    }
    public boolean isLocationSupported(String location){
        boolean contains=false;
        for(Location locationVal:locations){
            if (location.equals(locationVal.getCity())) {
                contains = true;
                break;
            }
        }
        return contains;
    }

    public WeatherData getWeatherData(String location) throws WeatherDataException, WeatherApiException, InvalidLocationException {
        Location locationData=null;

        for (Location value : locations) {
            if (value.getCity().equals(location)) {
                locationData = value;
            }
        }
        if(locationData==null){
            throw new InvalidLocationException("Invalid Location Name, location "+location+" is not supported");
        }else{

            return weatherDataProvider.getCurrentWeatherData(locationData);
        }

    }

    public WeatherCompareResult compareLocations(String location1, String location2) throws WeatherDataException,WeatherApiException,InvalidLocationException {


        boolean ifloc1Exists=false;
        boolean ifloc2Exists=false;
        for (Location value : locations) {
            if (value.getCity().equals(location1) ) {
                ifloc1Exists=true;
            }
            if(value.getCity().equals(location2)){
                ifloc2Exists=true;
            }
        }
        if(ifloc1Exists==false || ifloc2Exists==false){
            throw new InvalidLocationException("Enter valid Locations to compare");
        }else{
            WeatherData weatherData1= getWeatherData(location1);
            WeatherData weatherData2=getWeatherData(location2);

            int windDirection=weatherData1.getWindDirection();

            double temperature=weatherData1.getTemperature();
            double apparentTemperature=weatherData1.getApparentTemp();
            double windSpeed=weatherData1.getWindSpeed();

            String windCompassResult1 ="";

            if(windDirection<=22 && windDirection>=0 || windDirection<=360 && windDirection>=338){
                windCompassResult1 ="North";
            }else if(windDirection>=23 && windDirection<=67){
                windCompassResult1 ="NorthEast";
            }else if(windDirection>=68 && windDirection<=112){
                windCompassResult1 ="East";
            }else if(windDirection>=113 && windDirection<=157){
                windCompassResult1 ="SouthEast";
            }else if(windDirection>=158 && windDirection<=202){
                windCompassResult1 ="South";
            }else if(windDirection>=203 && windDirection<=247){
                windCompassResult1 ="SouthWest";
            }else if(windDirection>=248 && windDirection<=292){
                windCompassResult1 ="West";
            }else if(windDirection>=293 && windDirection<=337){
                windCompassResult1 ="NorthWest";
            }

            windDirection=weatherData2.getWindDirection();



            String windCompassResult2="";

            if(windDirection<=22 && windDirection>=0 || windDirection<=360 && windDirection>=338){
                windCompassResult2 ="North";
            }else if(windDirection>=23 && windDirection<=67){
                windCompassResult2 ="NorthEast";
            }else if(windDirection>=68 && windDirection<=112){
                windCompassResult2 ="East";
            }else if(windDirection>=113 && windDirection<=157){
                windCompassResult2 ="SouthEast";
            }else if(windDirection>=158 && windDirection<=202){
                windCompassResult2 ="South";
            }else if(windDirection>=203 && windDirection<=247){
                windCompassResult2 ="SouthWest";
            }else if(windDirection>=248 && windDirection<=292){
                windCompassResult2 ="West";
            }else if(windDirection>=293 && windDirection<=337){
                windCompassResult2 ="NorthWest";
            }
            return new WeatherCompareResult(weatherData1,weatherData2,windCompassResult1,windCompassResult2);
        }


    }

    public WeatherSummary getSummaryDetails(String city) throws WeatherDataException, InvalidLocationException, WeatherApiException {

        WeatherData weatherData=getWeatherData(city);

        int windDirection=weatherData.getWindDirection();

        double temperature=weatherData.getTemperature();
        double apparentTemperature=weatherData.getApparentTemp();
        double windSpeed=weatherData.getWindSpeed();
        String windCompassResult="";

        if(windDirection<=22 && windDirection>=0 || windDirection<=360 && windDirection>=338){
            windCompassResult="North";
        }else if(windDirection>=23 && windDirection<=67){
            windCompassResult="NorthEast";
        }else if(windDirection>=68 && windDirection<=112){
            windCompassResult="East";
        }else if(windDirection>=113 && windDirection<=157){
            windCompassResult="SouthEast";
        }else if(windDirection>=158 && windDirection<=202){
            windCompassResult="South";
        }else if(windDirection>=203 && windDirection<=247){
            windCompassResult="SouthWest";
        }else if(windDirection>=248 && windDirection<=292){
            windCompassResult="West";
        }else if(windDirection>=293 && windDirection<=337){
            windCompassResult="NorthWest";
        }

        return new WeatherSummary(city,temperature,apparentTemperature,windSpeed,windCompassResult);

    }

    public StrongestWindResult findStrongestWind() throws WeatherDataException,WeatherApiException,InvalidLocationException{
        String city="";
        double maxWindSpeed=-1;
        int windDir=0;
        for(int i=0;i<locations.size();i++){

            WeatherData weatherData1= getWeatherData(locations.get(i).getCity());

            if(weatherData1.getWindSpeed()>maxWindSpeed){
                maxWindSpeed=weatherData1.getWindSpeed();
                city=locations.get(i).getCity();
                windDir=weatherData1.getWindDirection();
            }

        }
        return new StrongestWindResult(city,maxWindSpeed,windDir);
    }




}
