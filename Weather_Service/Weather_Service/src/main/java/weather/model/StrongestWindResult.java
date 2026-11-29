package weather.model;

public record StrongestWindResult(
        String city,
        double windSpeed,
        int windDir
) {
}
