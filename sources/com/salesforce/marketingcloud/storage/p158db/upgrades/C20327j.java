package com.salesforce.marketingcloud.storage.p158db.upgrades;

import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import androidx.annotation.NonNull;
import com.salesforce.marketingcloud.C20144g;

/* renamed from: com.salesforce.marketingcloud.storage.db.upgrades.j */
/* loaded from: classes11.dex */
public class C20327j {

    /* renamed from: a */
    private static final String f69586a = C20144g.m57918a("Version8ToVersion9");

    private C20327j() {
    }

    /* renamed from: a */
    private static void m58961a(SQLiteDatabase sQLiteDatabase) {
        try {
            try {
                sQLiteDatabase.beginTransaction();
                sQLiteDatabase.execSQL("ALTER TABLE analytic_item ADD COLUMN predictive_intelligence_identifier VARCHAR DEFAULT NULL");
                sQLiteDatabase.setTransactionSuccessful();
                sQLiteDatabase.endTransaction();
            } catch (SQLException e14) {
                try {
                    C20144g.m57928b(f69586a, e14, "Unable to update analytic_item table", new Object[0]);
                    sQLiteDatabase.execSQL("DROP TABLE IF EXISTS analytic_item");
                    sQLiteDatabase.execSQL("CREATE TABLE analytic_item (id INTEGER PRIMARY KEY AUTOINCREMENT, event_date VARCHAR, analytic_product_type INTEGER, analytic_type INTEGER, value INTEGER, ready_to_send SMALLINT, object_ids VARCHAR, json_payload VARCHAR, request_id VARCHAR, predictive_intelligence_identifier VARCHAR DEFAULT NULL);");
                    sQLiteDatabase.setTransactionSuccessful();
                } catch (SQLException e15) {
                    C20144g.m57928b(f69586a, e15, "Unable to create analytic_item table", new Object[0]);
                }
                sQLiteDatabase.endTransaction();
            }
        } catch (Throwable th4) {
            sQLiteDatabase.endTransaction();
            throw th4;
        }
    }

    /* renamed from: b */
    public static void m58962b(@NonNull SQLiteDatabase sQLiteDatabase) {
        m58961a(sQLiteDatabase);
    }
}
