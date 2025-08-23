package com.expedia.bookings.androidcommon.utils;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import androidx.annotation.NonNull;
import java.util.Collections;
import java.util.Set;

/* loaded from: classes3.dex */
public class SettingUtils {
    public static boolean contains(Context context, int i14) {
        return contains(context, context.getString(i14));
    }

    public static boolean get(Context context, int i14, boolean z14) {
        return get(context, context.getString(i14), z14);
    }

    @NonNull
    public static Set<String> getStringSet(Context context, String str) {
        return PreferenceManager.getDefaultSharedPreferences(context).getStringSet(str, Collections.EMPTY_SET);
    }

    public static void remove(Context context, int i14) {
        remove(context, context.getString(i14));
    }

    public static void save(Context context, int i14, boolean z14) {
        save(context, context.getString(i14), z14);
    }

    public static void saveStringSet(Context context, String str, Set<String> set) {
        SharedPreferences.Editor editorEdit = PreferenceManager.getDefaultSharedPreferences(context).edit();
        editorEdit.putStringSet(str, set);
        editorEdit.apply();
    }

    @SuppressLint({"ApplySharedPref"})
    public static void saveSynchronously(Context context, String str, String str2) {
        SharedPreferences.Editor editorEdit = PreferenceManager.getDefaultSharedPreferences(context).edit();
        editorEdit.putString(str, str2);
        editorEdit.commit();
    }

    public static boolean contains(Context context, String str) {
        return PreferenceManager.getDefaultSharedPreferences(context).contains(str);
    }

    public static boolean get(Context context, String str, boolean z14) {
        return PreferenceManager.getDefaultSharedPreferences(context).getBoolean(str, z14);
    }

    public static void remove(Context context, String str) {
        SharedPreferences.Editor editorEdit = PreferenceManager.getDefaultSharedPreferences(context).edit();
        editorEdit.remove(str);
        editorEdit.apply();
    }

    public static void save(Context context, String str, boolean z14) {
        SharedPreferences.Editor editorEdit = PreferenceManager.getDefaultSharedPreferences(context).edit();
        editorEdit.putBoolean(str, z14);
        editorEdit.apply();
    }

    public static float get(Context context, int i14, float f14) {
        return get(context, context.getString(i14), f14);
    }

    public static float get(Context context, String str, float f14) {
        return PreferenceManager.getDefaultSharedPreferences(context).getFloat(str, f14);
    }

    @SuppressLint({"ApplySharedPref"})
    public static void saveSynchronously(Context context, String str, Boolean bool) {
        SharedPreferences.Editor editorEdit = PreferenceManager.getDefaultSharedPreferences(context).edit();
        editorEdit.putBoolean(str, bool.booleanValue());
        editorEdit.commit();
    }

    public static void save(Context context, int i14, float f14) {
        save(context, context.getString(i14), f14);
    }

    public static int get(Context context, int i14, int i15) {
        return get(context, context.getString(i14), i15);
    }

    public static void save(Context context, String str, float f14) {
        SharedPreferences.Editor editorEdit = PreferenceManager.getDefaultSharedPreferences(context).edit();
        editorEdit.putFloat(str, f14);
        editorEdit.apply();
    }

    public static int get(Context context, String str, int i14) {
        SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(context);
        try {
            return defaultSharedPreferences.getInt(str, i14);
        } catch (ClassCastException unused) {
            String string = defaultSharedPreferences.getString(str, "");
            int i15 = 10;
            if (string.startsWith("@")) {
                string = string.substring(1);
            } else if (string.startsWith("0x")) {
                string = string.substring(2);
                i15 = 16;
            }
            return Integer.valueOf(string, i15).intValue();
        }
    }

    public static void save(Context context, int i14, int i15) {
        save(context, context.getString(i14), i15);
    }

    public static void save(Context context, String str, int i14) {
        SharedPreferences.Editor editorEdit = PreferenceManager.getDefaultSharedPreferences(context).edit();
        editorEdit.putInt(str, i14);
        editorEdit.apply();
    }

    public static long get(Context context, int i14, long j14) {
        return get(context, context.getString(i14), j14);
    }

    public static void save(Context context, int i14, long j14) {
        save(context, context.getString(i14), j14);
    }

    public static long get(Context context, String str, long j14) {
        return PreferenceManager.getDefaultSharedPreferences(context).getLong(str, j14);
    }

    public static void save(Context context, String str, long j14) {
        SharedPreferences.Editor editorEdit = PreferenceManager.getDefaultSharedPreferences(context).edit();
        editorEdit.putLong(str, j14);
        editorEdit.apply();
    }

    public static String get(Context context, int i14, String str) {
        return get(context, context.getString(i14), str);
    }

    public static String get(Context context, String str, String str2) {
        return PreferenceManager.getDefaultSharedPreferences(context).getString(str, str2);
    }

    public static void save(Context context, int i14, String str) {
        save(context, context.getString(i14), str);
    }

    public static void save(Context context, String str, String str2) {
        SharedPreferences.Editor editorEdit = PreferenceManager.getDefaultSharedPreferences(context).edit();
        editorEdit.putString(str, str2);
        editorEdit.apply();
    }
}
