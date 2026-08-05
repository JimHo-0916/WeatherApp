package com.jim.weatherapp.Bean;

import com.google.gson.annotations.SerializedName;

import java.util.List;


/**
 * OpenWeather Forecast API Bean
 * API:
 * /data/2.5/forecast
 */
public class ForecastBean {


    /**
     * API 狀態碼
     */
    public String cod;


    /**
     * 資料筆數
     */
    public int cnt;


    /**
     * 城市資訊
     */
    public City city;


    /**
     * 預報列表
     * 每3小時一筆
     */
    public List<ForecastItem> list;



    // ==========================
    // 每筆預報資料
    // ==========================
    public static class ForecastItem {


        /**
         * Unix timestamp
         */
        public long dt;


        /**
         * 溫度、濕度等資訊
         */
        public Main main;


        /**
         * 天氣資訊
         */
        public List<Weather> weather;


        /**
         * 雲量
         */
        public Clouds clouds;


        /**
         * 風
         */
        public Wind wind;


        /**
         * 降雨量
         */
        public Rain rain;


        /**
         * 預報時間
         * 例如:
         * 2026-08-04 15:00:00
         */
        @SerializedName("dt_txt")
        public String dateTime;

    }



    // ==========================
    // 溫度資訊
    // ==========================
    public static class Main {


        /**
         * 溫度 °C
         */
        public double temp;


        /**
         * 體感溫度
         */
        @SerializedName("feels_like")
        public double feelsLike;


        /**
         * 最低溫
         */
        @SerializedName("temp_min")
        public double tempMin;


        /**
         * 最高溫
         */
        @SerializedName("temp_max")
        public double tempMax;


        /**
         * 氣壓 hPa
         */
        public int pressure;


        /**
         * 濕度 %
         */
        public int humidity;

    }



    // ==========================
    // 天氣
    // ==========================
    public static class Weather {


        /**
         * 天氣代碼
         */
        public int id;


        /**
         * 天氣類型
         */
        public String main;


        /**
         * 天氣描述
         */
        public String description;


        /**
         * icon代碼
         */
        public String icon;

    }



    // ==========================
    // 雲量
    // ==========================
    public static class Clouds {


        /**
         * 雲量 %
         */
        public int all;

    }



    // ==========================
    // 風
    // ==========================
    public static class Wind {


        /**
         * 風速 m/s
         */
        public double speed;


        /**
         * 風向
         */
        public int deg;

    }



    // ==========================
    // 降雨
    // ==========================
    public static class Rain {


        /**
         * 3小時降雨量(mm)
         */
        @SerializedName("3h")
        public double threeHour;

    }



    // ==========================
    // 城市資訊
    // ==========================
    public static class City {


        /**
         * 城市ID
         */
        public int id;


        /**
         * 城市名稱
         */
        public String name;


        /**
         * 國家
         */
        public String country;


        /**
         * 時區
         */
        public int timezone;

    }

}