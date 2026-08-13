package com.jim.weatherapp.Model;

import android.content.Context;

import com.jim.weatherapp.Bean.ForecastBean;
import com.jim.weatherapp.Bean.WeatherBean;
import com.jim.weatherapp.Contract.BaseContract;
import com.jim.weatherapp.Contract.MainContract;
import com.jim.weatherapp.Network.WeatherConfig;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class MainModel extends BaseModel implements MainContract.Model {

    public MainModel(Context context) throws Exception {
        super(context);
    }

    @Override
    public void getCurrentWeather(String city, BaseContract.BaseCallback<WeatherBean> callback) throws Exception {

        Call<WeatherBean> call =
                service.getCurrentWeather(
                        city,
                        WeatherConfig.API_KEY,
                        WeatherConfig.UNIT,
                        WeatherConfig.LANGUAGE);

        call.enqueue(new Callback<WeatherBean>() {

            @Override
            public void onResponse(Call<WeatherBean> call,
                                   Response<WeatherBean> response) {

                if (response.isSuccessful()
                        && response.body() != null) {

                    callback.onSuccess(response.body());

                } else {

                    callback.onFail("取得資料失敗");

                }

            }

            @Override
            public void onFailure(Call<WeatherBean> call,
                                  Throwable t) {

                callback.onFail(t.getMessage());

            }

        });

    }

    @Override
    public void getForecast(String city, BaseContract.BaseCallback<ForecastBean> callback) throws Exception {

        Call<ForecastBean> call =
                service.getForecast(
                        city,
                        WeatherConfig.API_KEY,
                        WeatherConfig.UNIT,
                        WeatherConfig.LANGUAGE);

        call.enqueue(new Callback<ForecastBean>() {

            @Override
            public void onResponse(Call<ForecastBean> call,
                                   Response<ForecastBean> response) {

                if (response.isSuccessful()
                        && response.body() != null) {

                    callback.onSuccess(response.body());

                } else {

                    callback.onFail("取得預報資料失敗");

                }

            }

            @Override
            public void onFailure(Call<ForecastBean> call,
                                  Throwable t) {

                callback.onFail(t.getMessage());

            }

        });

    }
}
