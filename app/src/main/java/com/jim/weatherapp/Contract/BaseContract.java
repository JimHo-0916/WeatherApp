package com.jim.weatherapp.Contract;

public interface BaseContract<T> {

    interface BaseCallback<T> {

        void onFail(String message);

        void onSuccess(T t);

        default void onFail(int stringID, Object... message) {
        }

        default void onFail(int focusUI, String message) {
        }

        default void onFail(String errCode, Object data) {}

    }
}
