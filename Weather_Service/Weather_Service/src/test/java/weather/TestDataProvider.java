package weather;

import weather.exception.WeatherApiException;
import weather.exception.WeatherDataException;
import weather.model.Location;
import weather.model.WeatherData;
import weather.provider.WeatherDataProvider;

public class TestDataProvider implements WeatherDataProvider{
    @Override
    public WeatherData getCurrentWeatherData(Location location) throws WeatherApiException, WeatherDataException {
        if(location.getCity().equals("Chicago")){
            return new WeatherData(85.00,80.00,5.5,20);

        }else if(location.getCity().equals("New York")){
            return new WeatherData(85.00,85.00,10.5,20);

        }else if(location.getCity().equals("Los Angeles")){
            return new WeatherData(84.00,90.00,15.5,20);

        }
        return new WeatherData(84.00,95.00,1.5,20);

    }
}
