package com.jim.weatherapp.Bean;

import com.google.gson.annotations.SerializedName;
import java.util.List;


/**
 * OpenWeather API 回傳 Bean
 */
public class WeatherBean {


    /**
     * 地理座標
     */
    public Coord coord;


    /**
     * 天氣資訊
     */
    public List<Weather> weather;


    /**
     * 資料來源
     */
    public String base;


    /**
     * 溫度、濕度等資訊
     */
    public Main main;


    /**
     * 能見度 (公尺)
     */
    public int visibility;


    /**
     * 風速資訊
     */
    public Wind wind;


    /**
     * 降雨資訊
     */
    public Rain rain;


    /**
     * 雲量
     */
    public Clouds clouds;


    /**
     * 資料時間 Unix Timestamp
     */
    public long dt;


    /**
     * 系統資訊
     */
    public Sys sys;


    /**
     * 城市ID
     */
    public int id;


    /**
     * 城市名稱
     */
    public String name;


    /**
     * 狀態碼
     */
    public int cod;



    // =========================
    // 座標
    // =========================
    public static class Coord {

        /** 經度 */
        public double lon;

        /** 緯度 */
        public double lat;
    }



    // =========================
    // 天氣描述
    // =========================
    public static class Weather {

        /** 天氣代碼，例如501 */
        public int id;

        /** 天氣類型 Rain / Clear */
        public String main;

        /** 天氣描述 */
        public String description;

        /** 圖示代碼 */
        public String icon;
    }



    // =========================
    // 主要天氣資訊
    // =========================
    public static class Main {


        /** 溫度 */
        public double temp;


        /** 體感溫度 */
        public double feels_like;


        /** 最低溫 */
        public double temp_min;


        /** 最高溫 */
        public double temp_max;


        /** 氣壓 hPa */
        public int pressure;


        /** 濕度 % */
        public int humidity;


        /** 海平面氣壓 */
        public int sea_level;


        /** 地面氣壓 */
        public int grnd_level;

    }



    // =========================
    // 風
    // =========================
    public static class Wind {


        /** 風速 m/s */
        public double speed;


        /** 風向 */
        public int deg;


        /** 陣風 */
        public double gust;

    }



    // =========================
    // 降雨
    // =========================
    public static class Rain {


        /**
         * 過去1小時降雨量
         * JSON名稱是 "1h"
         */
        @SerializedName("1h")
        public double oneHour;

    }



    // =========================
    // 雲量
    // =========================
    public static class Clouds {


        /** 雲量百分比 */
        public int all;

    }



    // =========================
    // 系統資料
    // =========================
    public static class Sys {


        /** 類型 */
        public int type;


        /** ID */
        public int id;


        /** 國家 */
        public String country;


        /** 日出時間 */
        public long sunrise;


        /** 日落時間 */
        public long sunset;

    }

}
