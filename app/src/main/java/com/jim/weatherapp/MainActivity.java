package com.jim.weatherapp;

import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MenuItem;

import androidx.appcompat.app.AppCompatActivity;

import com.jim.weatherapp.Adapter.MainAdapter;
import com.jim.weatherapp.Bean.ForecastBean;
import com.jim.weatherapp.Bean.WeatherBean;
import com.jim.weatherapp.Contract.BaseContract;
import com.jim.weatherapp.Presenter.MainPresenter;
import com.jim.weatherapp.View.BaseActivity;
import com.jim.weatherapp.databinding.ActivityMainBinding;

public class MainActivity extends BaseActivity {

    private ActivityMainBinding _binding;
    private MainPresenter _presenter;
    private MainAdapter mainAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        _binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(_binding.getRoot());

        try {
            init();
            _presenter = new MainPresenter(this);

            String city = "Taipei";
            showProgress(getString(R.string.Loading));
            _presenter.getCurrentWeather(city, new BaseContract.BaseCallback<WeatherBean>() {
                @Override
                public void onFail(String message) {
                    closeProgress();
                    showErrMsg(false, message);
                }

                @Override
                public void onSuccess(WeatherBean weatherBean) {
                    try {
                        _presenter.getForecast(city, new BaseContract.BaseCallback<ForecastBean>() {
                            @Override
                            public void onFail(String message) {
                                closeProgress();
                                showErrMsg(false, message);
                            }

                            @Override
                            public void onSuccess(ForecastBean forecastBean) {
                                closeProgress();
                                mainAdapter.setData(forecastBean.list);
                                _binding.tvCity.setText(weatherBean.name);
                                _binding.tvTemperature.setText(String.valueOf(weatherBean.main.temp));
                                _binding.tvFeelsLike.setText(String.valueOf(weatherBean.main.feels_like));
                                _binding.tvHumidity.setText(String.valueOf(weatherBean.main.humidity));
                                _binding.tvPressure.setText(String.valueOf(weatherBean.main.pressure));
                                _binding.tvVisibility.setText(String.valueOf(weatherBean.visibility));

                            }
                        });
                    } catch (Exception e) {
                        closeProgress();
                        String ex = getCompleteExceptionMessage(e);
                        erralertDialog(ex);
                        e.printStackTrace();
                    }
                }
            });
        } catch (Exception e) {
            closeProgress();
            String ex = getCompleteExceptionMessage(e);
            erralertDialog(ex);
            e.printStackTrace();
        }
    }

    private void init() {
        setToolbar(_binding.toolbar, getString(R.string.app_name));

        mainAdapter = new MainAdapter();
        _binding.rvForecast.setAdapter(mainAdapter);
    }

    //region 返回
    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        int id = item.getItemId();
        if (id == android.R.id.home) {
            finish();
        }
        return super.onOptionsItemSelected(item);
    }

    @Override
    public boolean onKeyDown(int keyCode, KeyEvent event) {
        if (keyCode == KeyEvent.KEYCODE_BACK || keyCode == KeyEvent.KEYCODE_ESCAPE) {
            finish();
            return true;
        }
        return super.onKeyDown(keyCode, event);
    }
    //endregion
}