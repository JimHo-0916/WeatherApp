package com.jim.weatherapp.Model;

import android.content.Context;

import com.jim.weatherapp.Network.WeatherService;
import com.jim.weatherapp.Network.WeatherConfig;

import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class BaseModel {

    private static Retrofit retrofit;

    protected WeatherService service;
    protected Context context; // ?? ContentProvider ?隞?
    protected final long timeout = 30;

    public BaseModel(Context context) throws Exception {

        this.context = context;

        service = getClient()
                .create(WeatherService.class);

    }

    protected static Retrofit getClient() {

        if (retrofit == null) {

            retrofit = new Retrofit.Builder()
                    .baseUrl(WeatherConfig.BASE_URL)
                    .addConverterFactory(GsonConverterFactory.create())
                    .build();

        }

        return retrofit;
    }

    public String getCompleteExceptionMessage(Exception ex) {

        StringBuilder sbMessage = new StringBuilder();

        sbMessage.append(ex.toString());
        sbMessage.append("\r\n");

        for (StackTraceElement stackTrace : ex.getStackTrace()) {
            sbMessage.append("\t at ");
            sbMessage.append(stackTrace);
            sbMessage.append("\r\n");
        }

        return sbMessage.toString();
    }

}
