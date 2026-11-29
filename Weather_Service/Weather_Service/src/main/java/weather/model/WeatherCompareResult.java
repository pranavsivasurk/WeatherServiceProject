package weather.model;

public record WeatherCompareResult(

            WeatherData weatherData1,
            WeatherData weatherData2,
            String windDirection1,
            String windDirection2){

}
