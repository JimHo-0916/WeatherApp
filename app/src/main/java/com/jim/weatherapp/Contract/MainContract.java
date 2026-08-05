package com.jim.weatherapp.Contract;

import com.jim.weatherapp.Bean.ForecastBean;
import com.jim.weatherapp.Bean.WeatherBean;

public interface MainContract {

    interface Model {

        /**
         * 查詢目前天氣
         */
        void getCurrentWeather(String city, BaseContract.BaseCallback<WeatherBean> callback) throws Exception;

        /**
         * 查詢七天天氣
         */
        void getForecast(String city, BaseContract.BaseCallback<ForecastBean> callback) throws Exception;

    }

    interface View {

    }

    interface Presenter {

        /**
         * 查詢目前天氣
         */
        void getCurrentWeather(String city, BaseContract.BaseCallback<WeatherBean> callback) throws Exception;

        /**
         * 查詢七天天氣
         */
        void getForecast(String city, BaseContract.BaseCallback<ForecastBean> callback) throws Exception;

    }

}