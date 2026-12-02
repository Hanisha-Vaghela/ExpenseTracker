package com.example.expensetracker;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.appcompat.app.AppCompatDelegate;

public class DarkMode {

    private static final String PREF_NAME = "ExpenseTrackerSettings";
    private static final String KEY_DARK_MODE = "darkMode";

    public static void applyMode(Context context) {
        AppCompatDelegate.setDefaultNightMode(
                isDark(context) ? AppCompatDelegate.MODE_NIGHT_YES
                        : AppCompatDelegate.MODE_NIGHT_NO);
    }

    public static void setDarkMode(Context context, boolean isDark) {
        getPrefs(context).edit().putBoolean(KEY_DARK_MODE, isDark).apply();
        applyMode(context);
    }

    public static boolean isDark(Context context) {
        return getPrefs(context).getBoolean(KEY_DARK_MODE, false);
    }

    private static SharedPreferences getPrefs(Context context) {
        return context.getApplicationContext()
                .getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
    }
}