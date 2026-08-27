package com.ramirezeurotowersintl.alejohn.ratingapp;

import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;

public class AppPreferences {
    private static final String PREF_FIRST_LAUNCH = "first_launch";

    public static boolean isFirstLaunch(Context context) {
        SharedPreferences sharedPreferences = PreferenceManager.getDefaultSharedPreferences(context);
        return sharedPreferences.getBoolean(PREF_FIRST_LAUNCH, true);
    }

    public static void setFirstLaunch(Context context, boolean isFirstLaunch) {
        SharedPreferences sharedPreferences = PreferenceManager.getDefaultSharedPreferences(context);
        SharedPreferences.Editor editor = sharedPreferences.edit();
        editor.putBoolean(PREF_FIRST_LAUNCH, isFirstLaunch);
        editor.apply();
    }
}
