package com.salesforce.marketingcloud.storage.p158db;

import android.annotation.SuppressLint;
import android.content.ContentValues;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteStatement;
import androidx.annotation.NonNull;
import com.salesforce.marketingcloud.C20144g;
import com.salesforce.marketingcloud.events.C20130h;
import com.salesforce.marketingcloud.storage.InterfaceC20340m;
import com.salesforce.marketingcloud.storage.p158db.C20312i;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

@SuppressLint({"UnknownNullness", "Range"})
/* renamed from: com.salesforce.marketingcloud.storage.db.m */
/* loaded from: classes11.dex */
public class C20316m extends AbstractC20305b implements InterfaceC20340m {

    /* renamed from: g */
    public static final String f69555g = "triggers";

    /* renamed from: h */
    private static final String f69556h = C20144g.m57918a("TriggerDbStorage");

    /* renamed from: e */
    private final SQLiteStatement f69557e;

    /* renamed from: f */
    private final SQLiteStatement f69558f;

    public C20316m(SQLiteDatabase sQLiteDatabase) {
        super(sQLiteDatabase);
        this.f69557e = sQLiteDatabase.compileStatement("UPDATE triggers SET app_open_count = app_open_count + 1 WHERE (start_date IS NULL OR start_date < ?)");
        this.f69558f = sQLiteDatabase.compileStatement("SELECT app_open_count FROM triggers WHERE id = ?");
    }

    /* renamed from: c */
    private static boolean m58906c(SQLiteDatabase sQLiteDatabase) throws SQLException {
        try {
            sQLiteDatabase.compileStatement("SELECT id,_key,start_date,_trigger,app_open_count FROM triggers");
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    /* renamed from: d */
    public static boolean m58907d(SQLiteDatabase sQLiteDatabase) throws SQLException {
        boolean zM58906c = m58906c(sQLiteDatabase);
        if (!zM58906c) {
            try {
                m58903a(sQLiteDatabase);
                m58904b(sQLiteDatabase);
                return m58906c(sQLiteDatabase);
            } catch (Exception e14) {
                C20144g.m57928b(f69556h, e14, "Unable to recover %s", f69555g);
            }
        }
        return zM58906c;
    }

    @Override // com.salesforce.marketingcloud.storage.InterfaceC20340m
    /* renamed from: a */
    public void mo58908a(@NonNull C20130h c20130h) throws Exception {
        ContentValues contentValuesM58905c = m58905c(c20130h);
        if (m58768a(contentValuesM58905c, "id = ?", new String[]{c20130h.m57901h()}) == 0) {
            m58771a(contentValuesM58905c);
        }
    }

    @Override // com.salesforce.marketingcloud.storage.InterfaceC20340m
    /* renamed from: b */
    public int mo58909b(@NonNull C20130h c20130h) {
        if (c20130h == null) {
            return 0;
        }
        try {
            this.f69558f.bindString(1, c20130h.m57901h());
            return (int) this.f69558f.simpleQueryForLong();
        } catch (Exception unused) {
            return 0;
        }
    }

    @Override // com.salesforce.marketingcloud.storage.InterfaceC20340m
    @NonNull
    /* renamed from: g */
    public List<C20130h> mo58912g(@NonNull String str) {
        ArrayList arrayList;
        Cursor cursorM58774a = m58774a(new String[]{"_trigger"}, "lower(_key) = lower(?) AND (start_date IS NULL OR start_date < ?)", new String[]{str, String.valueOf(System.currentTimeMillis())});
        try {
            if (cursorM58774a.moveToFirst()) {
                arrayList = new ArrayList(cursorM58774a.getCount());
                do {
                    arrayList.add(m58902a(cursorM58774a));
                } while (cursorM58774a.moveToNext());
            } else {
                arrayList = null;
            }
            return arrayList != null ? arrayList : Collections.EMPTY_LIST;
        } finally {
            cursorM58774a.close();
        }
    }

    @Override // com.salesforce.marketingcloud.storage.InterfaceC20340m
    /* renamed from: k */
    public void mo58913k() {
        this.f69557e.bindString(1, String.valueOf(System.currentTimeMillis()));
        this.f69557e.execute();
    }

    @Override // com.salesforce.marketingcloud.storage.InterfaceC20340m
    @NonNull
    /* renamed from: m */
    public JSONArray mo58914m() {
        JSONArray jSONArray = new JSONArray();
        Cursor cursorM58773a = m58773a(new String[]{"_trigger", "app_open_count"}, (String) null);
        if (cursorM58773a == null) {
            return jSONArray;
        }
        try {
            if (cursorM58773a.moveToFirst()) {
                int columnIndex = cursorM58773a.getColumnIndex("_trigger");
                int columnIndex2 = cursorM58773a.getColumnIndex("app_open_count");
                do {
                    try {
                        JSONObject jSONObject = new JSONObject(cursorM58773a.getString(columnIndex));
                        jSONObject.put("appOpenCount", cursorM58773a.getInt(columnIndex2));
                        jSONArray.put(jSONObject);
                    } catch (JSONException e14) {
                        C20144g.m57928b(f69556h, e14, "Unable to read trigger information from cursor.", new Object[0]);
                    }
                } while (cursorM58773a.moveToNext());
            }
            return jSONArray;
        } finally {
            cursorM58773a.close();
        }
    }

    @Override // com.salesforce.marketingcloud.storage.p158db.AbstractC20305b
    /* renamed from: o */
    public String mo58766o() {
        return f69555g;
    }

    /* renamed from: a */
    private static C20130h m58902a(@NonNull Cursor cursor) {
        try {
            return new C20130h(new JSONObject(cursor.getString(cursor.getColumnIndex("_trigger"))));
        } catch (Exception e14) {
            C20144g.m57928b(f69556h, e14, "Unable to read trigger from DB", new Object[0]);
            return null;
        }
    }

    /* renamed from: c */
    private static ContentValues m58905c(C20130h c20130h) throws Exception {
        ContentValues contentValues = new ContentValues();
        contentValues.put("id", c20130h.m57901h());
        contentValues.put("_key", c20130h.m57902i());
        contentValues.put(C20312i.a.f69505h, c20130h.m57905l() != null ? Long.valueOf(c20130h.m57905l().getTime()) : null);
        contentValues.put("_trigger", c20130h.m57906m().toString());
        return contentValues;
    }

    @Override // com.salesforce.marketingcloud.storage.InterfaceC20340m
    /* renamed from: b */
    public C20130h mo58911b(@NonNull String str) {
        Cursor cursorM58774a = m58774a(new String[]{"_trigger"}, "id = ?", new String[]{str});
        if (cursorM58774a != null) {
            c20130hM58902a = cursorM58774a.moveToFirst() ? m58902a(cursorM58774a) : null;
            cursorM58774a.close();
        }
        return c20130hM58902a;
    }

    /* renamed from: a */
    public static void m58903a(SQLiteDatabase sQLiteDatabase) throws SQLException {
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS triggers");
    }

    /* renamed from: b */
    public static void m58904b(SQLiteDatabase sQLiteDatabase) throws SQLException {
        sQLiteDatabase.execSQL("CREATE TABLE triggers(id TEXT PRIMARY KEY, _key TEXT, start_date INTEGER DEFAULT NULL, _trigger TEXT, app_open_count INTEGER DEFAULT 0);");
    }

    @Override // com.salesforce.marketingcloud.storage.InterfaceC20340m
    /* renamed from: b */
    public int mo58910b(@NonNull Collection<String> collection) {
        if (collection.size() == 0) {
            return m58781i(null);
        }
        try {
            return m58769a(mo58766o(), collection);
        } catch (Exception unused) {
            C20144g.m57937e(f69556h, "Unable to clean up %s table.", this.mo58766o());
            return 0;
        }
    }
}
