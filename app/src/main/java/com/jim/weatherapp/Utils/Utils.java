package com.jim.weatherapp.Utils;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Handler;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;

import androidx.appcompat.app.AlertDialog;

import com.jim.weatherapp.R;

import java.lang.reflect.Field;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Map;
import java.util.TimeZone;

public class Utils {

    public static String PDAID, EmpId, DeviceId, Department, DeviceType = "PDA";
    private static long lastClickTime = 0;
    private static final long INTERVAL = 600; // 600ms 內算重複點擊

    public static boolean isFastClick() {
        long now = System.currentTimeMillis();
        if (now - lastClickTime < INTERVAL) {
            return true; // 快速連點
        }
        lastClickTime = now;
        return false;
    }

    public static String getCompleteExceptionMessage(Exception ex) {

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

    public static String convertGs1Date(String gs1Date) {
        if (gs1Date == null || gs1Date.length() != 6) {
            return gs1Date;
        }

        try {
            int yy = Integer.parseInt(gs1Date.substring(0, 2));
            int mm = Integer.parseInt(gs1Date.substring(2, 4));
            int dd = Integer.parseInt(gs1Date.substring(4, 6));

            // 取當前年份的 century (例如 2025 -> 20)
            int currentYear = Calendar.getInstance().get(Calendar.YEAR);
            int century = currentYear / 100;  // 20

            int fullYear = century * 100 + yy; // 拼接完整年份

            return String.format("%04d/%02d/%02d", fullYear, mm, dd);
        } catch (NumberFormatException e) {
            return gs1Date;
        }
    }

    public static String safeText(String value) {
        if (value == null || "null".equalsIgnoreCase(value.trim())) {
            return "";
        }
        return value;
    }

    public static boolean isValidDateWithFormat(String date, String datetype) {
        SimpleDateFormat sdf = new SimpleDateFormat(datetype);
        sdf.setLenient(false); // 禁止寬鬆解析，確保日期嚴格符合格式
        try {
            sdf.parse(date); // 嘗試解析日期
            return true;
        } catch (ParseException e) {
            return false;
        }
    }

    public static String addDays(String date, int days) throws ParseException {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMdd");
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(sdf.parse(date)); // 將字串轉換為日期
        calendar.add(Calendar.DAY_OF_MONTH, days); // 加減天數
        SimpleDateFormat sdf1 = new SimpleDateFormat("yyyy/MM/dd");
        return sdf1.format(calendar.getTime()); // 返回新日期的字串格式
    }

    public static String monthToHex(int month) {
        if (month < 1 || month > 12) {
            throw new IllegalArgumentException("月份必須在 1~12 之間");
        }
        return Integer.toHexString(month).toUpperCase(); // 轉 16 進制並轉大寫
    }

    /**
     * 取得目前時間
     * 24小時 大寫H  / 12小時 小寫h
     *
     * @param Format 時間格式 ex: "HH:mm:ss" 日期格式 ex: "yyyyMMdd"
     * @return
     */
    public static String getNowTime(String Format) {
        //取得目前時間  ex: "HH:mm:ss"
        //24小時 大寫H  / 12小時 小寫h
        try {
            @SuppressLint("SimpleDateFormat") SimpleDateFormat formatter = new SimpleDateFormat(Format);
            formatter.setTimeZone(TimeZone.getTimeZone("GMT+8:00"));
            Date curTime = new Date(System.currentTimeMillis());
            return formatter.format(curTime);
        } catch (Exception e) {
            e.printStackTrace();
            throw e;
        }
    }

    public static void hideInputManager(Context context, View view) {
        InputMethodManager imm = (InputMethodManager) context.getSystemService(Context.INPUT_METHOD_SERVICE);
        if (view != null && imm != null) {
            imm.hideSoftInputFromWindow(view.getWindowToken(), 0); //强制隐藏
        }
    }

    private static ProgressDialog progressDialog;

    public static void showProgress(final String message, Context context) {
        ((Activity) context).runOnUiThread(new Runnable() {
            @Override
            public void run() {
                try {
                    if (progressDialog != null) {
                        if (progressDialog.isShowing()) {
                            progressDialog.dismiss();
                        }
                    }
                    progressDialog = new ProgressDialog(context);
                    progressDialog.setMessage(message);
                    progressDialog.setCancelable(false);
                    progressDialog.show();
                } catch (Exception e) {
                    String ex = Utils.getCompleteExceptionMessage(e);
                    Utils.erralertDialog(ex, context);
                    e.printStackTrace();
                }
            }
        });
    }

    public static void closeProgress(Context context) {
        ((Activity) context).runOnUiThread(new Runnable() {
            @Override
            public void run() {
                try {
                    if (progressDialog != null) {
                        if (progressDialog.isShowing())
                            progressDialog.dismiss();
                    }
                } catch (Exception e) {
                    String ex = Utils.getCompleteExceptionMessage(e);
                    Utils.erralertDialog(ex, context);
                    e.printStackTrace();
                    return;
                } finally {
                    progressDialog = null;
                }
            }
        });
    }

    public static String normalizeDate(String inputDate) throws ParseException {
        if (inputDate == null || inputDate.trim().isEmpty()) {
            return null;
        }

        String[] patterns = {"yyyy/MM/dd"};
        for (String pattern : patterns) {
            SimpleDateFormat parser = new SimpleDateFormat(pattern);
            parser.setLenient(false); // 嚴格比對格式
            Date date = parser.parse(inputDate);

            // 輸出格式 yyyy-MM-dd
            SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
            return formatter.format(date);

        }

        // 全部失敗
        return inputDate;
    }

    /**
     * editTextfocus
     *
     * @param editText
     */
    public static void delayfocus(EditText editText) {

        Handler handler = new Handler();
        handler.postDelayed(new Runnable() {
            @Override
            public void run() {
                editText.requestFocus();
                editText.selectAll();
            }
        }, 200);
    }

    /**
     * 錯誤訊息Dialog
     *
     * @param response
     * @param context
     */
    public static void erralertDialog(String response, Context context) {


        ((Activity) context).runOnUiThread(new Runnable() {
            @Override
            public void run() {
                AlertDialog.Builder alertDialog = new AlertDialog.Builder(context);
                alertDialog.setTitle("錯誤");
                alertDialog.setMessage(response);
                alertDialog.setIcon(R.drawable.ico_error);
                alertDialog.setPositiveButton("確定", null);
                alertDialog.setCancelable(false);
                alertDialog.show();
            }
        });
    }

    public static void Dialog(String title, String response, Context context, int icon, DialogInterface.OnClickListener onClickListeneryes, DialogInterface.OnClickListener onClickListenerno) {
        ((Activity) context).runOnUiThread(new Runnable() {
            @Override
            public void run() {
                AlertDialog.Builder alertDialog = new AlertDialog.Builder(context);
                alertDialog.setTitle("錯誤");
                alertDialog.setMessage(response);
                alertDialog.setIcon(icon);
                alertDialog.setPositiveButton("確定", onClickListeneryes);
                alertDialog.setNegativeButton("取消", onClickListenerno);
                alertDialog.setCancelable(false);
                alertDialog.show();
            }
        });
    }

    public static void Dialogbutton1(String title, String response, Context context, int icon, DialogInterface.OnClickListener onClickListeneryes) {
        ((Activity) context).runOnUiThread(new Runnable() {
            @Override
            public void run() {
                AlertDialog.Builder alertDialog = new AlertDialog.Builder(context);
                alertDialog.setTitle(title);
                alertDialog.setMessage(response);
                alertDialog.setIcon(icon);
                alertDialog.setPositiveButton("確定", onClickListeneryes);
                alertDialog.setCancelable(false);
                alertDialog.show();
            }
        });
    }

    public static void Dialogbutton2(String title, String response, Context context, int icon, DialogInterface.OnClickListener onClickListeneryes, DialogInterface.OnClickListener onClickListenerno) {
        ((Activity) context).runOnUiThread(new Runnable() {
            @Override
            public void run() {
                AlertDialog.Builder alertDialog = new AlertDialog.Builder(context);
                alertDialog.setTitle(title);
                alertDialog.setMessage(response);
                alertDialog.setIcon(icon);
                alertDialog.setPositiveButton("確定", onClickListeneryes);
                alertDialog.setNegativeButton("取消", onClickListenerno);
                alertDialog.setCancelable(false);
                alertDialog.show();
            }
        });
    }

    public static Activity getActivity() {
        try {
            Class activityThreadClass = Class.forName("android.app.ActivityThread");
            Object activityThread = activityThreadClass.getMethod("currentActivityThread").invoke(null);
            Field activitiesField = activityThreadClass.getDeclaredField("mActivities");
            activitiesField.setAccessible(true);

            Map<Object, Object> activities = (Map<Object, Object>) activitiesField.get(activityThread);

            for (Object activityRecord : activities.values()) {
                try {
                    Class activityRecordClass = activityRecord.getClass();
                    Field pausedField = activityRecordClass.getDeclaredField("paused");
                    pausedField.setAccessible(true);

                    boolean paused = pausedField.getBoolean(activityRecord);

                    Field activityField = activityRecordClass.getDeclaredField("activity");
                    activityField.setAccessible(true);
                    Activity activity = (Activity) activityField.get(activityRecord);

                    if (!paused) {
                        return activity;
                    }
                } catch (Throwable e) {
                    e.printStackTrace();
                }
            }
        } catch (Throwable e) {
            e.printStackTrace();
        }
        return null;
    }
}
