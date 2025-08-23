package com.salesforce.marketingcloud.storage.p158db;

import android.annotation.SuppressLint;
import android.content.ContentValues;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import androidx.annotation.NonNull;
import com.salesforce.marketingcloud.C20144g;
import com.salesforce.marketingcloud.internal.C20161j;
import com.salesforce.marketingcloud.location.LatLon;
import com.salesforce.marketingcloud.messages.Message;
import com.salesforce.marketingcloud.messages.Region;
import com.salesforce.marketingcloud.storage.InterfaceC20337j;
import com.salesforce.marketingcloud.storage.p158db.C20311h;
import com.salesforce.marketingcloud.util.Crypto;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

@SuppressLint({"UnknownNullness", "Range"})
/* renamed from: com.salesforce.marketingcloud.storage.db.j */
/* loaded from: classes11.dex */
public final class C20313j extends AbstractC20305b implements InterfaceC20337j {

    /* renamed from: e */
    public static final String f69523e = "regions";

    /* renamed from: f */
    public static final String f69524f = "region_messages";

    /* renamed from: g */
    static final String f69525g = C20144g.m57918a("RegionDbStorage");

    public C20313j(SQLiteDatabase sQLiteDatabase) {
        super(sQLiteDatabase);
    }

    /* renamed from: b */
    private static void m58871b(SQLiteDatabase sQLiteDatabase) throws SQLException {
        sQLiteDatabase.execSQL("CREATE TABLE regions(id TEXT PRIMARY KEY, latitude TEXT, longitude TEXT, radius INTEGER, beacon_guid TEXT, beacon_major INTEGER, beacon_minor INTEGER, description TEXT, name TEXT, location_type INTEGER, is_inside SMALLINT);");
    }

    /* renamed from: c */
    public static void m58873c(SQLiteDatabase sQLiteDatabase) throws SQLException {
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS regions");
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS region_messages");
    }

    /* renamed from: e */
    private static boolean m58875e(SQLiteDatabase sQLiteDatabase) throws SQLException {
        try {
            sQLiteDatabase.compileStatement("SELECT region_id,message_id FROM region_messages");
            return true;
        } catch (Exception e14) {
            C20144g.m57938e(f69525g, e14, "%s is invalid", f69524f);
            return false;
        }
    }

    /* renamed from: g */
    public static boolean m58877g(SQLiteDatabase sQLiteDatabase) throws SQLException {
        boolean zM58876f = m58876f(sQLiteDatabase);
        if (!zM58876f) {
            try {
                sQLiteDatabase.execSQL("DROP TABLE IF EXISTS regions");
                m58871b(sQLiteDatabase);
                zM58876f = m58876f(sQLiteDatabase);
            } catch (Exception e14) {
                C20144g.m57928b(f69525g, e14, "Unable to recover %s", f69523e);
            }
        }
        boolean zM58875e = m58875e(sQLiteDatabase);
        if (zM58876f && !zM58875e) {
            try {
                sQLiteDatabase.execSQL("DROP TABLE IF EXISTS region_messages");
                m58870a(sQLiteDatabase);
                zM58875e = m58875e(sQLiteDatabase);
            } catch (Exception e15) {
                C20144g.m57928b(f69525g, e15, "Unable to recover %s", f69524f);
            }
        }
        return zM58876f && zM58875e;
    }

    @Override // com.salesforce.marketingcloud.storage.InterfaceC20337j
    /* renamed from: a */
    public void mo58880a(@NonNull Region region, @NonNull Crypto crypto) throws Exception {
        this.f69470c.insertWithOnConflict(f69523e, null, m58872c(region, crypto), 5);
        if (region.messages().isEmpty()) {
            return;
        }
        Iterator<Message> it = region.messages().iterator();
        while (it.hasNext()) {
            this.f69470c.insertWithOnConflict(f69524f, null, m58869a(region, it.next()), 5);
        }
    }

    @Override // com.salesforce.marketingcloud.storage.InterfaceC20337j
    @NonNull
    /* renamed from: d */
    public List<String> mo58883d(int i14) {
        List<String> list = Collections.EMPTY_LIST;
        Cursor cursorRawQuery = this.f69470c.rawQuery("SELECT id FROM regions WHERE location_type=?", new String[]{String.valueOf(i14)});
        if (cursorRawQuery != null) {
            if (cursorRawQuery.moveToFirst()) {
                ArrayList arrayList = new ArrayList();
                int columnIndex = cursorRawQuery.getColumnIndex("id");
                do {
                    arrayList.add(cursorRawQuery.getString(columnIndex));
                } while (cursorRawQuery.moveToNext());
                list = arrayList;
            }
            cursorRawQuery.close();
        }
        return list;
    }

    @Override // com.salesforce.marketingcloud.storage.InterfaceC20337j
    /* renamed from: f */
    public int mo58884f(int i14) {
        return this.f69470c.delete(f69523e, "location_type=?", new String[]{String.valueOf(i14)});
    }

    @Override // com.salesforce.marketingcloud.storage.InterfaceC20337j
    /* renamed from: l */
    public void mo58885l() {
        ContentValues contentValues = new ContentValues();
        contentValues.put("is_inside", (Integer) 0);
        this.f69470c.update(f69523e, contentValues, null, null);
    }

    @Override // com.salesforce.marketingcloud.storage.InterfaceC20337j
    /* renamed from: m */
    public Region mo58886m(@NonNull Crypto crypto) {
        Cursor cursorRawQuery = this.f69470c.rawQuery("SELECT * FROM regions WHERE id=?", new String[]{Region.MAGIC_REGION_ID});
        Region regionM58107a = null;
        if (cursorRawQuery != null) {
            if (cursorRawQuery.moveToFirst()) {
                try {
                    regionM58107a = C20161j.m58107a(new LatLon(Double.valueOf(crypto.decString(cursorRawQuery.getString(cursorRawQuery.getColumnIndex(C20311h.a.f69492b)))).doubleValue(), Double.valueOf(crypto.decString(cursorRawQuery.getString(cursorRawQuery.getColumnIndex(C20311h.a.f69493c)))).doubleValue()), cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("radius")));
                } catch (Exception e14) {
                    C20144g.m57928b(f69525g, e14, "Unable to read magic region from DB.", new Object[0]);
                }
            }
            cursorRawQuery.close();
        }
        return regionM58107a;
    }

    @Override // com.salesforce.marketingcloud.storage.p158db.AbstractC20305b
    /* renamed from: o */
    public String mo58766o() {
        return f69523e;
    }

    /* renamed from: a */
    private static void m58870a(SQLiteDatabase sQLiteDatabase) throws SQLException {
        sQLiteDatabase.execSQL("CREATE TABLE region_messages (region_id TEXT,  message_id TEXT, FOREIGN KEY (region_id) REFERENCES regions(id) ON DELETE CASCADE, PRIMARY KEY (region_id, message_id));");
    }

    /* renamed from: d */
    public static void m58874d(SQLiteDatabase sQLiteDatabase) throws SQLException {
        m58871b(sQLiteDatabase);
        m58870a(sQLiteDatabase);
    }

    /* renamed from: f */
    private static boolean m58876f(SQLiteDatabase sQLiteDatabase) throws SQLException {
        try {
            sQLiteDatabase.compileStatement("SELECT id,latitude,longitude,radius,beacon_guid,beacon_major,beacon_minor,description,name,location_type,is_inside FROM regions");
            return true;
        } catch (Exception e14) {
            C20144g.m57938e(f69525g, e14, "%s is invalid", f69523e);
            return false;
        }
    }

    @Override // com.salesforce.marketingcloud.storage.InterfaceC20337j
    @NonNull
    /* renamed from: c */
    public List<String> mo58882c(@NonNull String str, int i14) {
        ArrayList arrayList;
        Cursor cursorRawQuery = this.f69470c.rawQuery("SELECT message_id FROM region_messages INNER JOIN messages on region_messages.message_id = messages.id WHERE region_id = ? AND messages.message_type = ?", new String[]{str, String.valueOf(i14)});
        if (cursorRawQuery.moveToFirst()) {
            arrayList = new ArrayList(cursorRawQuery.getCount());
            int columnIndex = cursorRawQuery.getColumnIndex("message_id");
            do {
                arrayList.add(cursorRawQuery.getString(columnIndex));
            } while (cursorRawQuery.moveToNext());
        } else {
            arrayList = null;
        }
        cursorRawQuery.close();
        return arrayList != null ? arrayList : Collections.EMPTY_LIST;
    }

    /* renamed from: c */
    private static ContentValues m58872c(Region region, @NonNull Crypto crypto) throws Exception {
        ContentValues contentValues = new ContentValues();
        contentValues.put("id", region.m58355id());
        contentValues.put(C20311h.a.f69492b, crypto.encString(String.valueOf(region.center().latitude())));
        contentValues.put(C20311h.a.f69493c, crypto.encString(String.valueOf(region.center().longitude())));
        contentValues.put("radius", Integer.valueOf(region.radius()));
        contentValues.put("beacon_guid", crypto.encString(region.proximityUuid()));
        contentValues.put("beacon_major", Integer.valueOf(region.major()));
        contentValues.put("beacon_minor", Integer.valueOf(region.minor()));
        contentValues.put("description", crypto.encString(region.description()));
        contentValues.put("name", crypto.encString(region.name()));
        contentValues.put("location_type", Integer.valueOf(region.regionType()));
        contentValues.put("is_inside", Integer.valueOf(C20161j.m58109a(region) ? 1 : 0));
        return contentValues;
    }

    @Override // com.salesforce.marketingcloud.storage.InterfaceC20337j
    /* renamed from: a */
    public Region mo58878a(String str, @NonNull Crypto crypto) {
        Cursor cursorRawQuery = this.f69470c.rawQuery("SELECT * FROM regions WHERE id=?", new String[]{str});
        if (cursorRawQuery != null) {
            regionM58789c = cursorRawQuery.moveToFirst() ? C20307d.m58789c(cursorRawQuery, crypto) : null;
            cursorRawQuery.close();
        }
        return regionM58789c;
    }

    @Override // com.salesforce.marketingcloud.storage.InterfaceC20337j
    @NonNull
    /* renamed from: a */
    public List<Region> mo58879a(int i14, Crypto crypto) {
        List<Region> list = Collections.EMPTY_LIST;
        Cursor cursorRawQuery = this.f69470c.rawQuery("SELECT * FROM regions WHERE location_type=?", new String[]{String.valueOf(i14)});
        if (cursorRawQuery != null) {
            if (cursorRawQuery.moveToFirst()) {
                ArrayList arrayList = new ArrayList(cursorRawQuery.getCount());
                do {
                    Region regionM58789c = C20307d.m58789c(cursorRawQuery, crypto);
                    if (regionM58789c != null) {
                        arrayList.add(regionM58789c);
                    }
                } while (cursorRawQuery.moveToNext());
                list = arrayList;
            }
            cursorRawQuery.close();
        }
        return list;
    }

    /* renamed from: a */
    private static ContentValues m58869a(Region region, Message message) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("region_id", region.m58355id());
        contentValues.put("message_id", message.m58349id());
        return contentValues;
    }

    @Override // com.salesforce.marketingcloud.storage.InterfaceC20337j
    /* renamed from: a */
    public void mo58881a(@NonNull String str, boolean z14) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("is_inside", Integer.valueOf(z14 ? 1 : 0));
        this.f69470c.update(f69523e, contentValues, "id=?", new String[]{str});
    }
}
