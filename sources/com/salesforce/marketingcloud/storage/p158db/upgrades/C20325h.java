package com.salesforce.marketingcloud.storage.p158db.upgrades;

import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import androidx.annotation.NonNull;
import com.salesforce.marketingcloud.C20144g;

/* renamed from: com.salesforce.marketingcloud.storage.db.upgrades.h */
/* loaded from: classes11.dex */
public class C20325h {

    /* renamed from: a */
    private static final String f69584a = C20144g.m57918a("Version6ToVersion7");

    /* renamed from: a */
    private static void m58958a(SQLiteDatabase sQLiteDatabase) {
        try {
            try {
                sQLiteDatabase.beginTransaction();
                sQLiteDatabase.execSQL("ALTER TABLE registration ADD COLUMN signed_string VARCHAR DEFAULT NULL");
                sQLiteDatabase.setTransactionSuccessful();
                sQLiteDatabase.endTransaction();
            } catch (SQLException e14) {
                try {
                    C20144g.m57928b(f69584a, e14, "Unable to update registration table", new Object[0]);
                    sQLiteDatabase.execSQL("DROP TABLE IF EXISTS registration");
                    sQLiteDatabase.execSQL("CREATE TABLE registration (id INTEGER PRIMARY KEY AUTOINCREMENT, platform VARCHAR, subscriber_key VARCHAR, et_app_id VARCHAR, timezone INTEGER, dst SMALLINT, tags VARCHAR, attributes VARCHAR, platform_version VARCHAR, push_enabled SMALLINT, location_enabled SMALLINT, proximity_enabled SMALLINT, hwid VARCHAR, system_token VARCHAR, device_id VARCHAR, app_version VARCHAR, sdk_version VARCHAR, signed_string VARCHAR, locale VARCHAR );");
                    sQLiteDatabase.setTransactionSuccessful();
                } catch (SQLException e15) {
                    C20144g.m57928b(f69584a, e15, "Unable to create registration table", new Object[0]);
                }
                sQLiteDatabase.endTransaction();
            }
        } catch (Throwable th4) {
            sQLiteDatabase.endTransaction();
            throw th4;
        }
    }

    /* renamed from: b */
    public static void m58959b(@NonNull SQLiteDatabase sQLiteDatabase) {
        m58958a(sQLiteDatabase);
    }
}
