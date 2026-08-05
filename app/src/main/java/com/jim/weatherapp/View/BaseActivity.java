package com.jim.weatherapp.View;

import android.app.Activity;
import android.app.ProgressDialog;
import android.app.Service;
import android.content.Context;
import android.content.DialogInterface;
import android.content.pm.PackageManager;
import android.graphics.Color;
import android.media.AudioManager;
import android.media.SoundPool;
import android.os.Bundle;
import android.os.Handler;
import android.os.Vibrator;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.util.Log;
import android.view.MenuItem;
import android.view.View;
import android.view.WindowManager;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.EditText;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

import com.jim.weatherapp.Model.BaseModel;
import com.jim.weatherapp.R;
import com.jim.weatherapp.Utils.DialogManager;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class BaseActivity extends AppCompatActivity {

    private int alertError, alertInfo;
    private SoundPool soundPool;
    private ProgressDialog progressDialog;
    private AlertDialog alertDialog;
    public DialogManager dialogManager;

    private BaseModel baseModel;

    /**
     * Dialog圖示
     */
    //錯誤標誌
    public static int errorIcon = R.drawable.ico_error;
    //提示標誌
    public static int infoIcon = R.drawable.ico_info;
    //成功標誌
    public static int successIcon = R.drawable.ico_success;
    //空標誌
    public static int emptyIcon = 0;
    public static Context _context;

    //region 確認權限

    private static final int REQUEST_EXTERNAL = 1;
    private static String[] PERMISSIONS_LIST = {

            //寫入磁區權限
            android.Manifest.permission.READ_EXTERNAL_STORAGE,
            android.Manifest.permission.WRITE_EXTERNAL_STORAGE,
            //網路權限
            android.Manifest.permission.INTERNET,
            android.Manifest.permission.ACCESS_NETWORK_STATE,
            //手機權限
            android.Manifest.permission.READ_PHONE_STATE,
            //相機權限
//            android.Manifest.permission.CAMERA,
            //網路定位
//            android.Manifest.permission.ACCESS_COARSE_LOCATION,
            //GPS權限
//            android.Manifest.permission.ACCESS_FINE_LOCATION

    };

    public static void verifyStoragePermissions(Activity activity) {

        // 確認權限
        int permission = ActivityCompat.checkSelfPermission(activity, android.Manifest.permission.WRITE_EXTERNAL_STORAGE); //寫入磁區權限
        permission += ActivityCompat.checkSelfPermission(activity, android.Manifest.permission.INTERNET);//網路權限
        permission += ActivityCompat.checkSelfPermission(activity, android.Manifest.permission.READ_PHONE_STATE);//手機權限
//        permission += ActivityCompat.checkSelfPermission(activity, android.Manifest.permission.CAMERA);//相機權限
//        permission += ActivityCompat.checkSelfPermission(activity, android.Manifest.permission.ACCESS_COARSE_LOCATION);//網路定位
//        permission += ActivityCompat.checkSelfPermission(activity, android.Manifest.permission.ACCESS_FINE_LOCATION);//GPS權限

        if (permission != PackageManager.PERMISSION_GRANTED) {
            // We don't have permission so prompt the user
            ActivityCompat.requestPermissions(
                    activity,
                    PERMISSIONS_LIST,
                    REQUEST_EXTERNAL
            );
        }
    }

    //endregion

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        verifyStoragePermissions(this);
        soundPool = new SoundPool(1, AudioManager.STREAM_MUSIC, 0);
        alertError = soundPool.load(this, R.raw.error, 1);
        alertInfo = soundPool.load(this, R.raw.info, 2);
        dialogManager = new DialogManager(this);
        _context = this;
//        // region 取得Language
//        String language = getIntent().getStringExtra("Language");
//        Locale localeLanguage = StringUtil.IsNullOrEmpty(language) ? null : new Gson().fromJson(language, Locale.class);
//        // endregion
//
//        if(localeLanguage != null) {
//            try {
//
//                Configuration config = getResources().getConfiguration();
//                config.locale = localeLanguage;
//
//                App.setAppResources(getResources());
//
//                DisplayMetrics dm = App.getAppResources().getDisplayMetrics();
//                App.getAppResources().updateConfiguration(config, dm);
//
//            } catch (Exception e) {
//                e.printStackTrace();
//            }
//        }

        //不自動彈出鍵盤
        getWindow().setSoftInputMode(WindowManager.LayoutParams.SOFT_INPUT_ADJUST_PAN);
        try {
            baseModel = new BaseModel(_context);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    /**
     * editTextfocus
     *
     * @param editText
     */
    public void delayfocus(EditText editText) {

        runOnUiThread(new Runnable() {
            @Override
            public void run() {
                Handler handler = new Handler();
                handler.postDelayed(new Runnable() {
                    @Override
                    public void run() {
                        editText.requestFocus();
                        editText.selectAll();
                    }
                }, 200);
            }
        });

    }

    public static String truncateTo2Decimal(BigDecimal value) {
        if (value == null) {
            return "0.00";
        }
        return value.setScale(2, RoundingMode.DOWN).toPlainString();
    }

    public void setTitleColor(MenuItem menuItem) {
        SpannableString spannableString = new SpannableString(menuItem.getTitle());
        spannableString.setSpan(new ForegroundColorSpan(ContextCompat.getColor(this, R.color.white)), 0, spannableString.length(), 0);
        menuItem.setTitle(spannableString);
    }

    public void setToolbar(Toolbar toolbar, String title) {
        setSupportActionBar(toolbar);
        getSupportActionBar().setHomeButtonEnabled(true); //設置返回鍵可用
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        getSupportActionBar().setTitle(title);//標題
        toolbar.setTitleTextColor(Color.WHITE);//顏色
    }

    //退出Dialog
    public void finishDialog() {
        ShowDialog(getString(R.string.Exit), getString(R.string.Exit_Job), emptyIcon, "退出", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                finish();
            }
        }, "取消", null);
    }    //退出Dialog

    public void BackDialog() {
        runOnUiThread(new Runnable() {
            @Override
            public void run() {
                dialogManager.setBaseOption(getString(R.string.Exit), emptyIcon, "您確定要返回上一頁?");
                dialogManager.setCancelable(true);
                dialogManager.setButtonCommand(getString(R.string.Cancel), null, "確認",
                        null, null,
                        (DialogManager.PositiveCommand) () -> finish());
                alertDialog = dialogManager.createDialog();
                showHintDialog(alertDialog, SOUND.NONE);
            }
        });
    }

    public void finishDialog(DialogManager.PositiveCommand positiveCommand) {
        dialogManager.setBaseOption(getString(R.string.Exit), emptyIcon, getString(R.string.Exit_Job));
        dialogManager.setCancelable(true);
        dialogManager.setButtonCommand(getString(R.string.Cancel), null, getString(R.string.Exit),
                null, null,
                positiveCommand);
        alertDialog = dialogManager.createDialog();
        showHintDialog(alertDialog, SOUND.NONE);
    }

    //多選開窗音效
    public void infoSound() {
        //通知音效
        soundPool.play(alertInfo, 1.0F, 1.0F, 0, 0, 1.0F);
    }

    //07-錯誤震動及音效
    public void setVibrateSound(int time) {
        //需加入權限- <uses-permission android:name="android.permission.VIBRATE" />
        Vibrator myVibrator = (Vibrator) getSystemService(Service.VIBRATOR_SERVICE);
        myVibrator.vibrate(time);

        //錯誤音效
        soundPool.play(alertError, 1.0F, 1.0F, 0, 0, 1.0F);
    }

    public void hideKeyboard() {


        final View view = getCurrentFocus();
//        final View view = (Utils.getActivity().findViewById(android.R.id.content));
        if (view != null) {
            new Handler().postDelayed(new Runnable() {
                @Override
                public void run() {
                    InputMethodManager imm = (InputMethodManager) getSystemService(Context.INPUT_METHOD_SERVICE);
                    imm.hideSoftInputFromWindow(view.getWindowToken(), 0);
                }
            }, 100);
        }
    }

    public void hideKeyboard(View view) {

        if (view != null) {
            new Handler().postDelayed(new Runnable() {
                @Override
                public void run() {
                    InputMethodManager imm = (InputMethodManager) getSystemService(Context.INPUT_METHOD_SERVICE);
                    imm.hideSoftInputFromWindow(view.getWindowToken(), 0);
                }
            }, 100);
        }
    }

    public void requestFocus(final EditText editText) {
        runOnUiThread(new Runnable() {
            @Override
            public void run() {
                new Handler().postDelayed(new Runnable() {
                    @Override
                    public void run() {
                        //延遲執行避免無法Focus
                        editText.requestFocus();
                        editText.selectAll();
                    }
                }, 100);
            }
        });
    }

    public void showErrMsg(final boolean needFinish, final int icon, final String title, final String msg) {

        runOnUiThread(new Runnable() {
            @Override
            public void run() {

                if (!isDestroyed()) {

                    dialogManager.setBaseOption(title, icon, msg);
                    dialogManager.setCancelable(false);
                    dialogManager.setButtonCommand(null, null, getString(R.string.Enter),
                            null, null,
                            (DialogManager.PositiveCommand) () -> {
                                if (needFinish) {
                                    finish();
                                }
                            });

                    alertDialog = showHintDialog(dialogManager.createDialog(), SOUND.ERROR);

                    Button positive = alertDialog.getButton(DialogInterface.BUTTON_POSITIVE);
                    positive.setFocusable(true);
                    positive.setFocusableInTouchMode(true);
                    positive.requestFocus();
                }
            }
        });
    }

    /**
     * 設定輸入欄位狀態
     */
    public void setEnableEdit(final EditText editText, boolean Enable, int textColor) {

        editText.setText("");
        editText.setEnabled(Enable);
        editText.setTextIsSelectable(Enable);
        editText.setTextColor(textColor);

    }

    public void showMsg(final int icon, final String title, final String msg, final DialogManager.PositiveCommand positiveCommand) {

        runOnUiThread(new Runnable() {
            @Override
            public void run() {

                if (!isDestroyed()) {

                    dialogManager.setBaseOption(title, icon, msg);
                    dialogManager.setCancelable(false);
                    dialogManager.setButtonCommand(null, null, getString(R.string.Enter), null, null, positiveCommand);

                    showHintDialog(dialogManager.createDialog(), SOUND.NONE);
                }
            }
        });
    }

    public void showErrMsg(final boolean needFinish, final String msg) {

        runOnUiThread(new Runnable() {
            @Override
            public void run() {

                if (!isDestroyed()) {

                    dialogManager.setBaseOption(getString(R.string.Error), errorIcon, msg);
                    dialogManager.setCancelable(false);
                    dialogManager.setButtonCommand(null, null, getString(R.string.Enter),
                            null, null,
                            (DialogManager.PositiveCommand) () -> {
                                if (needFinish) {

                                    finish();
                                }
                            });

                    alertDialog = showHintDialog(dialogManager.createDialog(), SOUND.ERROR);

                    Button positive = alertDialog.getButton(DialogInterface.BUTTON_POSITIVE);
                    positive.setFocusable(true);
                    positive.setFocusableInTouchMode(true);
                    positive.requestFocus();
                }
            }
        });
    }

    public void showSucMsg(final boolean needFinish, final String msg) {

        runOnUiThread(new Runnable() {
            @Override
            public void run() {

                if (!isDestroyed()) {

                    dialogManager.setBaseOption(getString(R.string.Successful), successIcon, msg);
                    dialogManager.setCancelable(false);
                    dialogManager.setButtonCommand(null, null, getString(R.string.Enter),
                            null, null,
                            (DialogManager.PositiveCommand) () -> {
                                if (needFinish) {

                                    finish();
                                }
                            });

                    alertDialog = showHintDialog(dialogManager.createDialog(), SOUND.NONE);

                    Button positive = alertDialog.getButton(DialogInterface.BUTTON_POSITIVE);
                    positive.setFocusable(true);
                    positive.setFocusableInTouchMode(true);
                    positive.requestFocus();
                }
            }
        });
    }

    public void showErrMsg(final String msg, final DialogManager.PositiveCommand positiveCommand) {

        runOnUiThread(new Runnable() {
            @Override
            public void run() {

                if (!isDestroyed()) {

                    dialogManager.setBaseOption(getString(R.string.Error), errorIcon, msg);
                    dialogManager.setCancelable(false);
                    dialogManager.setButtonCommand(null, null, getString(R.string.Enter), null, null, positiveCommand);

                    showHintDialog(dialogManager.createDialog(), SOUND.ERROR);

                }
            }
        });
    }

    public void showProgress(final String message) {
        runOnUiThread(new Runnable() {
            @Override
            public void run() {
                try {
                    if (progressDialog != null) {
                        if (progressDialog.isShowing()) {
                            progressDialog.dismiss();
                        }
                    }
                    progressDialog = new ProgressDialog(BaseActivity.this);
                    progressDialog.setMessage(message);
                    progressDialog.setCancelable(false);
                    progressDialog.show();
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
    }

    public void closeProgress() {
        runOnUiThread(new Runnable() {
            @Override
            public void run() {
                try {
                    if (progressDialog != null) {
                        if (progressDialog.isShowing())
                            progressDialog.dismiss();
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                } finally {
                    progressDialog = null;
                }
            }
        });
    }

    protected AlertDialog showHintDialog(AlertDialog alertDialog, @Nullable SOUND sound) {
        alertDialog.show();
        Log.v("LINS", "showHintDialog");
        switch (sound) {
            case ERROR:
                setVibrateSound(300);
                break;
            case ALERT:
                infoSound();
                break;
            case NONE:
                break;
        }
        return alertDialog;
    }

    public enum SOUND {
        ERROR, ALERT, NONE;
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        try {
            if (dialogManager != null) {
                dialogManager = null;
            }

            if (soundPool != null) {
                soundPool.release();
                soundPool = null;
            }

            if (progressDialog != null) {
                if (progressDialog.isShowing()) {
                    progressDialog.dismiss();
                }
                progressDialog = null;
            }
//            DBHelper.closeAll();
        } catch (Exception e) {
            e.printStackTrace();
        }
        hideKeyboard();
    }

    public String getCompleteExceptionMessage(Exception ex) {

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

    public void erralertDialog(String response) {
        ShowDialog("錯誤", response, R.drawable.ico_error, "確認", null
                , null, null, null, null);
    }

    public void erralertDialog(String response, DialogInterface.OnClickListener PositiveButtonOnclick) {
        ShowDialog("錯誤", response, R.drawable.ico_error, "確認", PositiveButtonOnclick
                , null, null, null, null);
    }

    public void ShowDialog(String title, String response, int icon, String PositiveButtonText
            , DialogInterface.OnClickListener PositiveButtonOnclick) {
        ShowDialog(title, response, icon, PositiveButtonText, PositiveButtonOnclick
                , null, null, null, null);
    }

    public void ShowDialog(String title, String response, int icon, String PositiveButtonText
            , DialogInterface.OnClickListener PositiveButtonOnclick, String NegativeButtonText
            , DialogInterface.OnClickListener NegativeButtonOnclick) {
        ShowDialog(title, response, icon, PositiveButtonText, PositiveButtonOnclick
                , NegativeButtonText, NegativeButtonOnclick, null, null);
    }

    public void ShowDialog(String title, String response, int icon, String PositiveButtonText
            , DialogInterface.OnClickListener PositiveButtonOnclick, String NegativeButtonText
            , DialogInterface.OnClickListener NegativeButtonOnclick, String NeutralButtonText
            , DialogInterface.OnClickListener NeutralButtonOnclick) {


        runOnUiThread(new Runnable() {
            @Override
            public void run() {
                AlertDialog.Builder alertDialog = new AlertDialog.Builder(BaseActivity.this);
                alertDialog.setTitle(title);
                alertDialog.setMessage(response);
                alertDialog.setIcon(icon);
                if (PositiveButtonOnclick != null || PositiveButtonText != null) {
                    alertDialog.setPositiveButton(PositiveButtonText, PositiveButtonOnclick);
                }
                if (NegativeButtonOnclick != null || NegativeButtonText != null) {
                    alertDialog.setNegativeButton(NegativeButtonText, NegativeButtonOnclick);
                }
                if (NeutralButtonOnclick != null || NeutralButtonText != null) {
                    alertDialog.setNeutralButton(NeutralButtonText, NeutralButtonOnclick);
                }
                alertDialog.setCancelable(false);
                AlertDialog dialog = alertDialog.show();
                Button pstitive = dialog.getButton(DialogInterface.BUTTON_POSITIVE);
                pstitive.setFocusable(true);
                pstitive.setFocusableInTouchMode(true);
                pstitive.requestFocus();

                return;
            }
        });
    }
}
