package com.salesforce.marketingcloud.storage.p158db.upgrades;

import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import androidx.annotation.NonNull;
import com.salesforce.marketingcloud.C20144g;
import com.salesforce.marketingcloud.storage.p158db.C20312i;

/* renamed from: com.salesforce.marketingcloud.storage.db.upgrades.f */
/* loaded from: classes11.dex */
public class C20323f {

    /* renamed from: a */
    private static final String f69582a = C20144g.m57918a("Version4ToVersion5");

    private C20323f() {
    }

    /* renamed from: a */
    private static void m58954a(SQLiteDatabase sQLiteDatabase) {
        try {
            try {
                sQLiteDatabase.beginTransaction();
                sQLiteDatabase.execSQL("ALTER TABLE cloud_page_messages ADD COLUMN custom VARCHAR;");
                sQLiteDatabase.execSQL("ALTER TABLE cloud_page_messages ADD COLUMN keys VARCHAR;");
                sQLiteDatabase.execSQL("ALTER TABLE cloud_page_messages ADD COLUMN title VARCHAR;");
                sQLiteDatabase.execSQL("ALTER TABLE cloud_page_messages ADD COLUMN alert VARCHAR;");
                sQLiteDatabase.execSQL("ALTER TABLE cloud_page_messages ADD COLUMN sound VARCHAR;");
                sQLiteDatabase.execSQL("ALTER TABLE cloud_page_messages ADD COLUMN mediaUrl VARCHAR;");
                sQLiteDatabase.execSQL("ALTER TABLE cloud_page_messages ADD COLUMN mediaAlt VARCHAR;");
                sQLiteDatabase.setTransactionSuccessful();
                sQLiteDatabase.endTransaction();
            } catch (SQLException e14) {
                try {
                    sQLiteDatabase.execSQL("DROP TABLE IF EXISTS cloud_page_messages");
                    sQLiteDatabase.execSQL("CREATE TABLE cloud_page_messages (id VARCHAR PRIMARY KEY, start_date VARCHAR, end_date VARCHAR, message_type INTEGER, content_type INTEGER, url VARCHAR, subject VARCHAR, read SMALLINT, message_deleted SMALLINT, custom VARCHAR, keys VARCHAR, title VARCHAR, alert VARCHAR, sound VARCHAR, mediaUrl VARCHAR, mediaAlt VARCHAR, message_hash VARCHAR, request_id VARCHAR);");
                    sQLiteDatabase.setTransactionSuccessful();
                    C20144g.m57928b(f69582a, e14, "Unable to update cloud_page_messages table", new Object[0]);
                } catch (SQLException e15) {
                    C20144g.m57928b(f69582a, e15, "Unable to create cloud_page_messages table", new Object[0]);
                }
                sQLiteDatabase.endTransaction();
            }
        } catch (Throwable th4) {
            sQLiteDatabase.endTransaction();
            throw th4;
        }
    }

    /* renamed from: b */
    public static void m58955b(@NonNull SQLiteDatabase sQLiteDatabase) {
        try {
            Cursor cursorQuery = sQLiteDatabase.query("cloud_page_messages", null, null, null, null, null, null);
            if (cursorQuery != null) {
                if (cursorQuery.getColumnIndex(C20312i.a.f69510m) == -1) {
                    m58954a(sQLiteDatabase);
                }
                cursorQuery.close();
            }
        } catch (Exception unused) {
            C20144g.m57927b(f69582a, "Failed to update cloud_page_messages table.", new Object[0]);
        }
    }
}
