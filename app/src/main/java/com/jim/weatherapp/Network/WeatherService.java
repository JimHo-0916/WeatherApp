package com.jim.weatherapp.Network;

import com.jim.weatherapp.Bean.ForecastBean;
import com.jim.weatherapp.Bean.WeatherBean;

import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Query;

public interface WeatherService {

    @GET("data/2.5/weather")
    Call<WeatherBean> getCurrentWeather(

            @Query("q") String city,

            @Query("appid") String key,

            @Query("units") String units,

            @Query("lang") String language

    );

    @GET("data/2.5/forecast")
    Call<ForecastBean> getForecast(

            @Query("q") String city,

            @Query("appid") String key,

            @Query("units") String units,

            @Query("lang") String language

    );

}
