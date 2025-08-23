package com.salesforce.marketingcloud.storage.p158db;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import java.util.Locale;

/* renamed from: com.salesforce.marketingcloud.storage.db.c */
/* loaded from: classes11.dex */
class C20306c {
    private C20306c() {
    }

    /* renamed from: a */
    public static String m58782a(String str, Object... objArr) {
        return String.format(Locale.ENGLISH, str, objArr);
    }

    /* renamed from: a */
    public static boolean m58783a(SQLiteDatabase sQLiteDatabase, String str, String str2) {
        Cursor cursorRawQuery = sQLiteDatabase.rawQuery(String.format(Locale.ENGLISH, "SELECT EXISTS(SELECT 1 FROM sqlite_master WHERE type='%s' and name='%s')", str, str2), null);
        boolean z14 = false;
        if (cursorRawQuery.moveToFirst() && cursorRawQuery.getInt(0) == 0) {
            z14 = true;
        }
        cursorRawQuery.close();
        return z14;
    }
}
