package com.salesforce.marketingcloud.storage.p158db;

import android.annotation.SuppressLint;
import android.content.ContentValues;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.salesforce.marketingcloud.C20144g;
import com.salesforce.marketingcloud.location.LatLon;
import com.salesforce.marketingcloud.storage.InterfaceC20334g;
import com.salesforce.marketingcloud.util.Crypto;
import java.util.Locale;

@SuppressLint({"UnknownNullness", "Range"})
/* renamed from: com.salesforce.marketingcloud.storage.db.h */
/* loaded from: classes11.dex */
public final class C20311h extends AbstractC20305b implements InterfaceC20334g {

    /* renamed from: e */
    public static final String f69487e = "location_table";

    /* renamed from: f */
    private static final String f69488f = "CREATE TABLE location_table (id INTEGER PRIMARY KEY CHECK (id = 0), latitude VARCHAR, longitude VARCHAR );";

    /* renamed from: g */
    private static final String[] f69489g = {"id", a.f69492b, a.f69493c};

    /* renamed from: h */
    private static final String f69490h = C20144g.m57918a("LocationDbStorage");

    /* renamed from: com.salesforce.marketingcloud.storage.db.h$a */
    public static class a {

        /* renamed from: a */
        public static final String f69491a = "id";

        /* renamed from: b */
        public static final String f69492b = "latitude";

        /* renamed from: c */
        public static final String f69493c = "longitude";
    }

    public C20311h(SQLiteDatabase sQLiteDatabase) {
        super(sQLiteDatabase);
    }

    /* renamed from: a */
    public static void m58848a(SQLiteDatabase sQLiteDatabase) throws SQLException {
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS location_table");
    }

    /* renamed from: b */
    public static void m58849b(SQLiteDatabase sQLiteDatabase) throws SQLException {
        sQLiteDatabase.execSQL(f69488f);
    }

    /* renamed from: c */
    private static boolean m58850c(SQLiteDatabase sQLiteDatabase) throws SQLException {
        try {
            sQLiteDatabase.compileStatement(C20306c.m58782a("SELECT %s FROM %s", TextUtils.join(",", f69489g), f69487e));
            return true;
        } catch (Exception e14) {
            C20144g.m57938e(f69490h, e14, "%s is invalid", f69487e);
            return false;
        }
    }

    /* renamed from: d */
    public static boolean m58851d(SQLiteDatabase sQLiteDatabase) throws SQLException {
        boolean zM58850c = m58850c(sQLiteDatabase);
        if (!zM58850c) {
            try {
                m58848a(sQLiteDatabase);
                m58849b(sQLiteDatabase);
                return m58850c(sQLiteDatabase);
            } catch (Exception e14) {
                C20144g.m57928b(f69490h, e14, "Unable to recover %s", f69487e);
            }
        }
        return zM58850c;
    }

    @Override // com.salesforce.marketingcloud.storage.InterfaceC20334g
    /* renamed from: f */
    public LatLon mo58853f(@NonNull Crypto crypto) {
        Cursor cursorM58774a = m58774a(f69489g, String.format(Locale.ENGLISH, "%s = ?", "id"), new String[]{"0"});
        LatLon latLon = null;
        if (cursorM58774a != null) {
            if (cursorM58774a.moveToFirst()) {
                try {
                    latLon = new LatLon(Double.valueOf(crypto.decString(cursorM58774a.getString(cursorM58774a.getColumnIndex(a.f69492b)))).doubleValue(), Double.valueOf(crypto.decString(cursorM58774a.getString(cursorM58774a.getColumnIndex(a.f69493c)))).doubleValue());
                } catch (Exception e14) {
                    C20144g.m57928b(f69490h, e14, "Unable to read location from database.", new Object[0]);
                }
            }
            cursorM58774a.close();
        }
        return latLon;
    }

    @Override // com.salesforce.marketingcloud.storage.InterfaceC20334g
    /* renamed from: g */
    public int mo58854g() {
        return m58781i(null);
    }

    @Override // com.salesforce.marketingcloud.storage.p158db.AbstractC20305b
    /* renamed from: o */
    public String mo58766o() {
        return f69487e;
    }

    @Override // com.salesforce.marketingcloud.storage.InterfaceC20334g
    /* renamed from: a */
    public void mo58852a(@NonNull LatLon latLon, @NonNull Crypto crypto) throws Exception {
        ContentValues contentValues = new ContentValues();
        contentValues.put("id", (Integer) 0);
        contentValues.put(a.f69492b, crypto.encString(Double.toString(latLon.latitude())));
        contentValues.put(a.f69493c, crypto.encString(Double.toString(latLon.longitude())));
        if (m58768a(contentValues, String.format(Locale.ENGLISH, "%s = ?", "id"), new String[]{"0"}) == 0) {
            m58771a(contentValues);
        }
    }
}
