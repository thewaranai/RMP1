package com.example.myapplication;

import android.content.Context;
import android.widget.Toast;
import android.view.Gravity;

public class SimpleToastManager {
    public static void showShort(Context context, String message) {
       Toast toast = Toast.makeText(context, message, Toast.LENGTH_SHORT);
        toast.show();
    }
    public static void showCustom(Context context, String message, int durationMills) {
        Toast toast = Toast.makeText(context, message, durationMills);
        toast.show();
    }
    public static void showCenter(Context context, String message) {
        Toast toast = Toast.makeText(context, message, Toast.LENGTH_LONG);
        toast.setGravity(Gravity.TOP | Gravity.CENTER, 0, 100);
        toast.show();
    }
}
