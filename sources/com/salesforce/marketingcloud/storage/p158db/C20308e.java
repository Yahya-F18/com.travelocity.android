package com.salesforce.marketingcloud.storage.p158db;

import android.annotation.SuppressLint;
import android.content.ContentValues;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import androidx.annotation.NonNull;
import com.p063eg.clickstream.serde.Key;
import com.salesforce.marketingcloud.C20144g;
import com.salesforce.marketingcloud.analytics.stats.C20105b;
import com.salesforce.marketingcloud.analytics.stats.C20107d;
import com.salesforce.marketingcloud.storage.InterfaceC20302c;
import com.salesforce.marketingcloud.storage.p158db.C20304a;
import com.salesforce.marketingcloud.util.Crypto;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.List;

@SuppressLint({"Range"})
/* renamed from: com.salesforce.marketingcloud.storage.db.e */
/* loaded from: classes11.dex */
public class C20308e extends AbstractC20305b implements InterfaceC20302c {

    /* renamed from: e */
    static final String f69474e = "device_stats";

    /* renamed from: f */
    private static final String f69475f = C20144g.m57918a("DeviceStatsDbStorage");

    public C20308e(@NonNull SQLiteDatabase sQLiteDatabase) {
        super(sQLiteDatabase);
    }

    /* renamed from: b */
    public static void m58798b(SQLiteDatabase sQLiteDatabase) throws SQLException {
        sQLiteDatabase.execSQL("CREATE TABLE device_stats(id INTEGER PRIMARY KEY, type INTEGER, date INTEGER, event_data TEXT, in_transit INTEGER DEFAULT 0, ready_to_send INTEGER DEFAULT 0);");
    }

    @Override // com.salesforce.marketingcloud.storage.InterfaceC20302c
    /* renamed from: a */
    public void mo58741a(@NonNull C20105b c20105b, @NonNull Crypto crypto) throws Exception {
        ContentValues contentValuesM58797b = m58797b(c20105b, crypto);
        if (c20105b.m57708b() == null || m58768a(contentValuesM58797b, "id = ?", new String[]{c20105b.m57708b().toString()}) == 0) {
            m58771a(contentValuesM58797b);
        }
    }

    @Override // com.salesforce.marketingcloud.storage.InterfaceC20302c
    /* renamed from: c */
    public void mo58742c(@NonNull String[] strArr) {
        if (strArr.length > 0) {
            try {
                C20144g.m57931c(f69475f, "Deleted %d items of %d items", Integer.valueOf(strArr.length), Integer.valueOf(m58779c(Arrays.asList(strArr))));
            } catch (Exception unused) {
                C20144g.m57937e(f69475f, "Unable to clean up %s table.", mo58766o());
            }
        }
    }

    @Override // com.salesforce.marketingcloud.storage.InterfaceC20302c
    /* renamed from: d */
    public void mo58743d(@NonNull String[] strArr) {
        if (strArr.length > 0) {
            ContentValues contentValues = new ContentValues();
            contentValues.put("in_transit", (Integer) 0);
            try {
                m58777a(contentValues, Arrays.asList(strArr));
            } catch (Exception unused) {
                C20144g.m57937e(f69475f, "Unable to update %s table.", mo58766o());
            }
        }
    }

    @Override // com.salesforce.marketingcloud.storage.InterfaceC20302c
    /* renamed from: f */
    public int mo58744f() {
        return m58781i(null);
    }

    @Override // com.salesforce.marketingcloud.storage.InterfaceC20302c
    @NonNull
    /* renamed from: j */
    public List<C20105b> mo58745j(@NonNull Crypto crypto) {
        List<C20105b> list = Collections.EMPTY_LIST;
        Cursor cursorRawQuery = this.f69470c.rawQuery("SELECT * FROM device_stats WHERE ready_to_send=0", null);
        if (cursorRawQuery != null) {
            if (cursorRawQuery.moveToFirst()) {
                ArrayList arrayList = new ArrayList(cursorRawQuery.getCount());
                do {
                    arrayList.add(m58794a(cursorRawQuery, crypto));
                } while (cursorRawQuery.moveToNext());
                list = arrayList;
            }
            cursorRawQuery.close();
        }
        return list;
    }

    @Override // com.salesforce.marketingcloud.storage.InterfaceC20302c
    @NonNull
    /* renamed from: k */
    public List<C20105b> mo58746k(@NonNull Crypto crypto) {
        return m58795a(crypto, "SELECT * FROM device_stats WHERE ready_to_send=1 AND in_transit=0 AND type IN(100, 101, 102, 103, 104, 106, 107)");
    }

    @Override // com.salesforce.marketingcloud.storage.p158db.AbstractC20305b
    /* renamed from: o */
    public String mo58766o() {
        return f69474e;
    }

    @Override // com.salesforce.marketingcloud.storage.InterfaceC20302c
    @NonNull
    /* renamed from: p */
    public List<C20105b> mo58747p(@NonNull Crypto crypto) {
        return m58795a(crypto, "SELECT * FROM device_stats WHERE ready_to_send=1 AND in_transit=0 AND type IN(105)");
    }

    /* renamed from: a */
    private static C20105b m58794a(Cursor cursor, Crypto crypto) {
        try {
            int i14 = cursor.getInt(cursor.getColumnIndex("id"));
            int i15 = cursor.getInt(cursor.getColumnIndex("type"));
            Date date = new Date(cursor.getLong(cursor.getColumnIndex("date")));
            C20107d c20107dM57716a = C20107d.m57716a(crypto.decString(cursor.getString(cursor.getColumnIndex(Key.EVENT_DATA))));
            boolean z14 = true;
            if (cursor.getInt(cursor.getColumnIndex(C20304a.a.f69464f)) != 1) {
                z14 = false;
            }
            return C20105b.m57703a(i14, i15, date, c20107dM57716a, z14);
        } catch (Exception e14) {
            C20144g.m57928b(f69475f, e14, "Unable to read analytic item from cursor.", new Object[0]);
            return null;
        }
    }

    /* renamed from: b */
    private static ContentValues m58797b(C20105b c20105b, Crypto crypto) throws Exception {
        ContentValues contentValues = new ContentValues();
        if (c20105b.m57708b() != null) {
            contentValues.put("id", c20105b.m57708b());
        }
        contentValues.put("type", Integer.valueOf(c20105b.m57710d()));
        contentValues.put("date", Long.valueOf(c20105b.m57705a().getTime()));
        contentValues.put(Key.EVENT_DATA, crypto.encString(c20105b.m57709c().m57739a()));
        contentValues.put(C20304a.a.f69464f, Integer.valueOf(c20105b.m57711e() ? 1 : 0));
        return contentValues;
    }

    /* renamed from: c */
    private static boolean m58799c(SQLiteDatabase sQLiteDatabase) throws SQLException {
        try {
            sQLiteDatabase.compileStatement("SELECT id,type,date,event_data,in_transit,ready_to_send FROM device_stats");
            return true;
        } catch (Exception e14) {
            C20144g.m57938e(f69475f, e14, "%s is invalid", f69474e);
            return false;
        }
    }

    /* renamed from: d */
    public static boolean m58800d(SQLiteDatabase sQLiteDatabase) throws SQLException {
        boolean zM58799c = m58799c(sQLiteDatabase);
        if (!zM58799c) {
            try {
                m58796a(sQLiteDatabase);
                m58798b(sQLiteDatabase);
                return m58799c(sQLiteDatabase);
            } catch (Exception e14) {
                C20144g.m57928b(f69475f, e14, "Unable to recover %s", f69474e);
            }
        }
        return zM58799c;
    }

    /* renamed from: a */
    public static void m58796a(SQLiteDatabase sQLiteDatabase) throws SQLException {
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS device_stats");
    }

    @NonNull
    /* renamed from: a */
    private List<C20105b> m58795a(@NonNull Crypto crypto, @NonNull String str) {
        List<C20105b> list = Collections.EMPTY_LIST;
        this.f69470c.beginTransaction();
        Cursor cursorRawQuery = this.f69470c.rawQuery(str, null);
        if (cursorRawQuery != null) {
            if (cursorRawQuery.moveToFirst()) {
                int count = cursorRawQuery.getCount();
                int columnIndex = cursorRawQuery.getColumnIndex("id");
                String[] strArr = new String[count];
                ArrayList arrayList = new ArrayList(count);
                int i14 = 0;
                while (true) {
                    arrayList.add(m58794a(cursorRawQuery, crypto));
                    strArr[i14] = cursorRawQuery.getString(columnIndex);
                    if (!cursorRawQuery.moveToNext()) {
                        break;
                    }
                    int i15 = i14 + 1;
                    if (i14 >= count) {
                        break;
                    }
                    i14 = i15;
                }
                ContentValues contentValues = new ContentValues();
                contentValues.put("in_transit", (Integer) 1);
                try {
                    m58777a(contentValues, Arrays.asList(strArr));
                    this.f69470c.setTransactionSuccessful();
                } catch (Exception unused) {
                    C20144g.m57937e(f69475f, "Unable to update %s table.", mo58766o());
                }
                list = arrayList;
            }
            cursorRawQuery.close();
            this.f69470c.endTransaction();
        }
        return list;
    }

    @Override // com.salesforce.marketingcloud.storage.InterfaceC20302c
    /* renamed from: a */
    public int mo58740a() {
        try {
            return m58770a("(type = ? OR type = ?) AND in_transit = 0 AND date <= ?", new String[]{String.valueOf(106), String.valueOf(107), String.valueOf(System.currentTimeMillis() - 1209600000)});
        } catch (Exception e14) {
            C20144g.m57928b(f69475f, e14, "Unable to purge old debug/telemetry data.", new Object[0]);
            return 0;
        }
    }
}
