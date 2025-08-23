package com.activeandroid;

import android.content.Context;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import com.activeandroid.Configuration;
import com.activeandroid.util.Log;

/* loaded from: classes12.dex */
public final class ActiveAndroid {
    public static void beginTransaction() {
        Cache.openDatabase().beginTransaction();
    }

    public static void clearCache() {
        Cache.clear();
    }

    public static void dispose() {
        Cache.dispose();
    }

    public static void endTransaction() {
        Cache.openDatabase().endTransaction();
    }

    public static void execSQL(String str) throws SQLException {
        Cache.openDatabase().execSQL(str);
    }

    public static SQLiteDatabase getDatabase() {
        return Cache.openDatabase();
    }

    public static boolean inTransaction() {
        return Cache.openDatabase().inTransaction();
    }

    public static void initialize(Context context) {
        initialize(new Configuration.Builder(context).create());
    }

    public static void setLoggingEnabled(boolean z14) {
        Log.setEnabled(z14);
    }

    public static void setTransactionSuccessful() {
        Cache.openDatabase().setTransactionSuccessful();
    }

    public static void execSQL(String str, Object[] objArr) throws SQLException {
        Cache.openDatabase().execSQL(str, objArr);
    }

    public static void initialize(Configuration configuration) {
        initialize(configuration, false);
    }

    public static void initialize(Context context, boolean z14) {
        initialize(new Configuration.Builder(context).create(), z14);
    }

    public static void initialize(Configuration configuration, boolean z14) {
        setLoggingEnabled(z14);
        Cache.initialize(configuration);
    }
}
