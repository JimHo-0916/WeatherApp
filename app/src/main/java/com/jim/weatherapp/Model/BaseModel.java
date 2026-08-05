package com.jim.weatherapp.Model;

import android.content.Context;
import android.os.Environment;

import com.jim.weatherapp.Api.ApiClient;
import com.jim.weatherapp.Api.WeatherService;

public class BaseModel {
    protected WeatherService service;
    protected Context context; // 操作 ContentProvider 的物件
    protected String basicURL; // API URL
    protected final long timeout = 30;

    public BaseModel(Context context) throws Exception {

        this.context = context;

        basicURL = "https://api.openweathermap.org/data/2.5/weather";

        service = ApiClient
                .getClient()
                .create(WeatherService.class);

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