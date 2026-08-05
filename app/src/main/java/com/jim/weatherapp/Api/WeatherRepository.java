package com.jim.weatherapp.Api;

import com.jim.weatherapp.Bean.ForecastBean;
import com.jim.weatherapp.Bean.WeatherBean;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/**
 * 天氣資料 Repository
 * <p>
 * 負責取得天氣資料，不讓 Presenter 直接接觸 Retrofit。
 */
public class WeatherRepository {

    private final WeatherService service;

    public WeatherRepository() {

        service = ApiClient
                .getClient()
                .create(WeatherService.class);

    }

    /**
     * 查詢目前天氣
     */
    public void getCurrentWeather(String city,
                                  WeatherCallback callback) {

        Call<WeatherBean> call =
                service.getCurrentWeather(
                        city,
                        ApiConstant.API_KEY,
                        ApiConstant.UNIT,
                        ApiConstant.LANGUAGE);

        call.enqueue(new Callback<WeatherBean>() {

            @Override
            public void onResponse(Call<WeatherBean> call,
                                   Response<WeatherBean> response) {

                if (response.isSuccessful()
                        && response.body() != null) {

                    callback.onSuccess(response.body());

                } else {

                    callback.onError("取得資料失敗");

                }

            }

            @Override
            public void onFailure(Call<WeatherBean> call,
                                  Throwable t) {

                callback.onError(t.getMessage());

            }

        });

    }

    /**
     * 查詢天氣預報
     */
    public void getForecast(String city,
                            ForecastCallback callback) {

        Call<ForecastBean> call =
                service.getForecast(
                        city,
                        ApiConstant.API_KEY,
                        ApiConstant.UNIT,
                        ApiConstant.LANGUAGE);

        call.enqueue(new Callback<ForecastBean>() {

            @Override
            public void onResponse(Call<ForecastBean> call,
                                   Response<ForecastBean> response) {

                if (response.isSuccessful()
                        && response.body() != null) {

                    callback.onSuccess(response.body());

                } else {

                    callback.onError("取得預報資料失敗");

                }

            }

            @Override
            public void onFailure(Call<ForecastBean> call,
                                  Throwable t) {

                callback.onError(t.getMessage());

            }

        });

    }

    /**
     * Weather Repository Callback
     */
    public interface WeatherCallback {

        void onSuccess(WeatherBean response);

        void onError(String msg);

    }

    /**
     * Forecast Repository Callback
     */
    public interface ForecastCallback {

        void onSuccess(ForecastBean response);

        void onError(String msg);

    }
}