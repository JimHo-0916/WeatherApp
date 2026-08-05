package com.jim.weatherapp.Bean;

/**
 * 新北市區域資料
 */
public class AreaBean {


    /**
     * 行政區名稱
     */
    public String name;


    /**
     * 緯度
     */
    public double lat;


    /**
     * 經度
     */
    public double lon;


    public AreaBean(String name,
                    double lat,
                    double lon) {

        this.name = name;
        this.lat = lat;
        this.lon = lon;

    }


    @Override
    public String toString() {
        return name;
    }

}