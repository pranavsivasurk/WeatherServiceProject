package weather.model;

import weather.exception.WeatherDataException;

public class WeatherData {

    private final Double temperature;
    private final Double apparentTemp;
    private final Double windSpeed;
    private final Integer windDirection;

    public WeatherData(Double temperature, Double apparentTemp, Double windSpeed, Integer windDirection) throws WeatherDataException {

        if(temperature==null){
            throw new WeatherDataException("Temperature is null");
        }
        if(apparentTemp==null){
            throw new WeatherDataException("Apparent Temperature is null");
        }
        if(windSpeed==null){
            throw new WeatherDataException("Wind Speed is null");
        }
        if(windSpeed<0){
            throw new WeatherDataException("Wind Speed is Invalid");
        }
        if(windDirection==null){
            throw new WeatherDataException("Wind direction is null");
        }
        if(windDirection < 0 || windDirection > 360){
            throw new WeatherDataException("Wind Direction is Invalid");
        }

        this.temperature = temperature;
        this.apparentTemp = apparentTemp;
        this.windSpeed=windSpeed;
        this.windDirection = windDirection;

    }


    public Double getTemperature() {
        return temperature;
    }

    public Double getApparentTemp() {
        return apparentTemp;
    }

    public Double getWindSpeed() {
        return windSpeed;
    }

    public Integer getWindDirection() {
        return windDirection;
    }


}
