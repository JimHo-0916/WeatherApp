package com.jim.weatherapp.Presenter;

import android.content.Context;

import com.jim.weatherapp.Bean.ForecastBean;
import com.jim.weatherapp.Bean.WeatherBean;
import com.jim.weatherapp.Contract.BaseContract;
import com.jim.weatherapp.Contract.MainContract;
import com.jim.weatherapp.Model.MainModel;

import java.util.List;

public class MainPresenter implements MainContract.Presenter {

    private MainModel _model;

    public MainPresenter(Context context) throws Exception {
        _model = new MainModel(context);
    }

    @Override
    public void getCurrentWeather(String city, BaseContract.BaseCallback<WeatherBean> callback) throws Exception {
        _model.getCurrentWeather(city,callback);
    }

    @Override
    public void getForecast(String city, BaseContract.BaseCallback<ForecastBean> callback) throws Exception {
        _model.getForecast(city, callback);
    }
}