package com.salesforce.marketingcloud.storage.p158db.upgrades;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.DatabaseUtils;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.collection.C1740b;
import com.salesforce.marketingcloud.C20144g;
import com.salesforce.marketingcloud.MarketingCloudSdk;
import com.salesforce.marketingcloud.storage.p158db.C20304a;
import com.salesforce.marketingcloud.storage.p158db.C20314k;
import com.salesforce.marketingcloud.util.C20347c;
import com.salesforce.marketingcloud.util.C20350f;
import com.salesforce.marketingcloud.util.Crypto;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

/* renamed from: com.salesforce.marketingcloud.storage.db.upgrades.c */
/* loaded from: classes11.dex */
public final class C20320c {

    /* renamed from: a */
    static final String f69575a = "geofence_request";

    /* renamed from: b */
    static final String f69576b = "beacon_request";

    /* renamed from: c */
    private static final String f69577c = C20144g.m57918a("Version1ToVersion2");

    /* renamed from: com.salesforce.marketingcloud.storage.db.upgrades.c$a */
    public static class a {

        /* renamed from: a */
        final String f69578a;

        /* renamed from: b */
        final String f69579b;

        public a(String str, String str2) {
            this.f69578a = str;
            this.f69579b = str2;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            String str = this.f69578a;
            if (str == null && aVar.f69578a == null) {
                return true;
            }
            return str.equalsIgnoreCase(aVar.f69578a);
        }

        public int hashCode() {
            return this.f69578a.toLowerCase().hashCode();
        }
    }

    private C20320c() {
    }

    /* renamed from: a */
    private static void m58937a(SQLiteDatabase sQLiteDatabase) {
        try {
            try {
                sQLiteDatabase.beginTransaction();
                sQLiteDatabase.execSQL("ALTER TABLE analytic_item RENAME TO old_analytic_item");
                sQLiteDatabase.execSQL("CREATE TABLE analytic_item (id INTEGER PRIMARY KEY AUTOINCREMENT, event_date VARCHAR, analytic_product_type INTEGER, analytic_types VARCHAR, value INTEGER, ready_to_send SMALLINT, object_ids VARCHAR, json_payload VARCHAR)");
                Cursor cursorRawQuery = sQLiteDatabase.rawQuery("SELECT * FROM old_analytic_item", null);
                if (cursorRawQuery != null) {
                    if (cursorRawQuery.moveToFirst()) {
                        do {
                            ContentValues contentValues = new ContentValues();
                            try {
                                contentValues.put("id", Integer.valueOf(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("id"))));
                                contentValues.put(C20304a.a.f69461c, cursorRawQuery.getString(cursorRawQuery.getColumnIndex(C20304a.a.f69461c)));
                                contentValues.put(C20304a.a.f69467i, Integer.valueOf(!TextUtils.isEmpty(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("pi_app_key"))) ? 1 : 0));
                                contentValues.put("analytic_types", cursorRawQuery.getString(cursorRawQuery.getColumnIndex("analytic_types")));
                                contentValues.put("value", Integer.valueOf(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("value"))));
                                contentValues.put(C20304a.a.f69464f, Integer.valueOf(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex(C20304a.a.f69464f))));
                                contentValues.put(C20304a.a.f69463e, cursorRawQuery.getString(cursorRawQuery.getColumnIndex(C20304a.a.f69463e)));
                                contentValues.put("json_payload", cursorRawQuery.getString(cursorRawQuery.getColumnIndex("json_payload")));
                                sQLiteDatabase.insert(C20304a.f69454e, null, contentValues);
                            } catch (Exception e14) {
                                C20144g.m57928b(f69577c, e14, "Failed to update item in Analytics local storage during upgrade.", new Object[0]);
                            }
                        } while (cursorRawQuery.moveToNext());
                    }
                    cursorRawQuery.close();
                }
                sQLiteDatabase.execSQL("DROP TABLE old_analytic_item");
                sQLiteDatabase.setTransactionSuccessful();
            } catch (SQLException e15) {
                C20144g.m57928b(f69577c, e15, "Failed to upgrade Analytics local storage.  Starting fresh.  Some analytics items may have been lost.", new Object[0]);
                try {
                    sQLiteDatabase.execSQL("CREATE TABLE analytic_item (id INTEGER PRIMARY KEY AUTOINCREMENT, event_date VARCHAR, analytic_product_type INTEGER, analytic_type INTEGER, value INTEGER, ready_to_send SMALLINT, object_ids VARCHAR, json_payload VARCHAR, request_id VARCHAR);");
                    sQLiteDatabase.setTransactionSuccessful();
                } catch (SQLException e16) {
                    C20144g.m57928b(f69577c, e16, "Failed to create local storage for Analytics.", new Object[0]);
                }
            }
        } finally {
            sQLiteDatabase.endTransaction();
        }
    }

    /* renamed from: b */
    private static void m58939b(SQLiteDatabase sQLiteDatabase) throws SQLException {
        try {
            sQLiteDatabase.execSQL("DELETE FROM messages WHERE message_type NOT IN ( 5, 3, 4 )");
        } catch (Exception e14) {
            C20144g.m57928b(f69577c, e14, "Unable to clean unused messages from db.", new Object[0]);
        }
        try {
            try {
                sQLiteDatabase.beginTransaction();
                sQLiteDatabase.execSQL("ALTER TABLE messages RENAME TO old_messages");
                sQLiteDatabase.execSQL("CREATE TABLE messages (id VARCHAR PRIMARY KEY, alert VARCHAR, sound VARCHAR, open_direct VARCHAR, start_date VARCHAR, end_date VARCHAR, message_type INTEGER, content_type INTEGER, url VARCHAR, custom VARCHAR, keys VARCHAR, period_show_count INTEGER, last_shown_date VARCHAR, next_allowed_show VARCHAR, show_count INTEGER, message_limit INTEGER, rolling_period SMALLINT, period_type INTEGER, number_of_periods INTEGER, messages_per_period INTEGER, proximity INTEGER, has_entered SMALLINT, notify_id INTEGER );");
                sQLiteDatabase.execSQL("INSERT INTO messages SELECT id, alert, sound, open_direct, start_date, end_date, message_type, content_type, url, custom, keys, period_show_count, last_shown_date, next_allowed_show, show_count, message_limit, rolling_period, period_type, number_of_periods, messages_per_period, proximity, has_entered, notify_id FROM old_messages");
                sQLiteDatabase.execSQL("DROP TABLE old_messages");
                sQLiteDatabase.setTransactionSuccessful();
            } catch (Exception e15) {
                sQLiteDatabase.endTransaction();
                try {
                    sQLiteDatabase.beginTransaction();
                    sQLiteDatabase.execSQL("DROP TABLE IF EXISTS messages");
                    sQLiteDatabase.execSQL("CREATE TABLE messages (id VARCHAR PRIMARY KEY, alert VARCHAR, sound VARCHAR, open_direct VARCHAR, start_date VARCHAR, end_date VARCHAR, message_type INTEGER, content_type INTEGER, url VARCHAR, custom VARCHAR, keys VARCHAR, period_show_count INTEGER, last_shown_date VARCHAR, next_allowed_show VARCHAR, show_count INTEGER, message_limit INTEGER, rolling_period SMALLINT, period_type INTEGER, number_of_periods INTEGER, messages_per_period INTEGER, proximity INTEGER, has_entered SMALLINT, notify_id INTEGER );");
                    sQLiteDatabase.setTransactionSuccessful();
                } catch (Exception e16) {
                    C20144g.m57928b(f69577c, e16, "Unable a create message table.", new Object[0]);
                }
                C20144g.m57928b(f69577c, e15, "Unable to update message table", new Object[0]);
            }
            sQLiteDatabase.endTransaction();
        } catch (Throwable th4) {
            sQLiteDatabase.endTransaction();
            throw th4;
        }
    }

    /* renamed from: c */
    private static void m58941c(SQLiteDatabase sQLiteDatabase) {
        try {
            try {
                sQLiteDatabase.beginTransaction();
                sQLiteDatabase.execSQL("DROP TABLE IF EXISTS regions");
                sQLiteDatabase.execSQL("CREATE TABLE regions (id VARCHAR PRIMARY KEY, latitude VARCHAR, longitude VARCHAR, radius INTEGER, beacon_guid VARCHAR, beacon_major INTEGER, beacon_minor INTEGER, description VARCHAR, name VARCHAR, location_type INTEGER );");
                sQLiteDatabase.execSQL("DELETE FROM region_message");
                sQLiteDatabase.setTransactionSuccessful();
            } catch (SQLException unused) {
                sQLiteDatabase.execSQL("DROP TABLE IF EXISTS regions");
                sQLiteDatabase.execSQL("DROP TABLE IF EXISTS region_message");
                sQLiteDatabase.execSQL("CREATE TABLE regions (id VARCHAR PRIMARY KEY, latitude VARCHAR, longitude VARCHAR, radius INTEGER, beacon_guid VARCHAR, beacon_major INTEGER, beacon_minor INTEGER, description VARCHAR, name VARCHAR, location_type INTEGER );");
                sQLiteDatabase.execSQL("CREATE TABLE region_message (id INTEGER PRIMARY KEY AUTOINCREMENT, region_id VARCHAR, message_id VARCHAR );");
                sQLiteDatabase.setTransactionSuccessful();
            }
        } finally {
            sQLiteDatabase.endTransaction();
        }
    }

    /* renamed from: d */
    private static void m58942d(SQLiteDatabase sQLiteDatabase) throws SQLException {
        try {
            try {
                sQLiteDatabase.beginTransaction();
                sQLiteDatabase.execSQL("CREATE TABLE location_table (id INTEGER PRIMARY KEY CHECK (id = 0), latitude VARCHAR, longitude VARCHAR );");
                sQLiteDatabase.setTransactionSuccessful();
            } catch (Exception e14) {
                C20144g.m57928b(f69577c, e14, "Unable to create location table", new Object[0]);
            }
            try {
                sQLiteDatabase.execSQL("DROP TABLE beacon_request");
                sQLiteDatabase.execSQL("DROP TABLE geofence_request");
            } catch (Exception e15) {
                C20144g.m57928b(f69577c, e15, "Unable to drop unused request tables", new Object[0]);
            }
        } finally {
            sQLiteDatabase.endTransaction();
        }
    }

    /* renamed from: e */
    private static void m58943e(SQLiteDatabase sQLiteDatabase) {
        try {
            try {
                sQLiteDatabase.beginTransaction();
                sQLiteDatabase.execSQL("CREATE TABLE cloud_page_messages (id VARCHAR PRIMARY KEY, start_date VARCHAR, end_date VARCHAR, message_type INTEGER, content_type INTEGER, url VARCHAR, subject VARCHAR, read SMALLINT, message_deleted SMALLINT)");
                sQLiteDatabase.execSQL("INSERT INTO cloud_page_messages SELECT id,start_date,end_date,message_type,content_type,url,subject,read,message_deleted FROM messages WHERE message_type=1 AND content_type=2");
                sQLiteDatabase.execSQL("DELETE FROM messages WHERE message_type=1 AND content_type=2");
                sQLiteDatabase.setTransactionSuccessful();
                sQLiteDatabase.endTransaction();
            } catch (SQLException e14) {
                C20144g.m57928b(f69577c, e14, "Failed to move Messages to CloudPage Messages table.", new Object[0]);
                try {
                    sQLiteDatabase.execSQL("DROP TABLE IF EXISTS cloud_page_messages");
                    sQLiteDatabase.execSQL("CREATE TABLE cloud_page_messages (id VARCHAR PRIMARY KEY, start_date VARCHAR, end_date VARCHAR, message_type INTEGER, content_type INTEGER, url VARCHAR, subject VARCHAR, read SMALLINT, message_deleted SMALLINT)");
                    sQLiteDatabase.setTransactionSuccessful();
                } catch (Exception e15) {
                    C20144g.m57928b(f69577c, e15, "Could not create cloud_page_messages table.", new Object[0]);
                }
                sQLiteDatabase.endTransaction();
            }
        } catch (Throwable th4) {
            sQLiteDatabase.endTransaction();
            throw th4;
        }
    }

    /* JADX WARN: Finally extract failed */
    /* renamed from: a */
    private static void m58938a(SQLiteDatabase sQLiteDatabase, Context context, Crypto crypto) {
        try {
            try {
                sQLiteDatabase.beginTransaction();
                sQLiteDatabase.execSQL("ALTER TABLE registration RENAME TO old_registration");
                sQLiteDatabase.execSQL("CREATE TABLE registration (id INTEGER PRIMARY KEY AUTOINCREMENT, platform VARCHAR, subscriber_key VARCHAR, et_app_id VARCHAR, badge INTEGER, timezone INTEGER, dst SMALLINT, tags VARCHAR, attributes VARCHAR, platform_version VARCHAR, push_enabled SMALLINT, location_enabled SMALLINT, hwid VARCHAR, gcm_sender_id VARCHAR, system_token VARCHAR, device_id VARCHAR, app_version VARCHAR, sdk_version VARCHAR, locale VARCHAR )");
                sQLiteDatabase.execSQL("INSERT INTO registration (id,platform,subscriber_key,et_app_id,badge,timezone,dst,tags,attributes,platform_version,push_enabled,location_enabled,hwid,gcm_sender_id,locale) SELECT id,platform,subscriber_key,et_app_id,badge,timezone,dst,tags,attributes,platform_version,push_enabled,location_enabled,hwid,gcm_sender_id,locale FROM old_registration");
                if (DatabaseUtils.queryNumEntries(sQLiteDatabase, C20314k.f69526e) > 0) {
                    ContentValues contentValues = new ContentValues(3);
                    contentValues.put(C20314k.a.f69544p, C20347c.m59001a(context, (String) null));
                    contentValues.put(C20314k.a.f69545q, C20350f.m59054a(context));
                    contentValues.put(C20314k.a.f69546r, MarketingCloudSdk.getSdkVersionName());
                    sQLiteDatabase.update(C20314k.f69526e, contentValues, null, null);
                }
                sQLiteDatabase.execSQL("DROP TABLE old_registration");
                sQLiteDatabase.setTransactionSuccessful();
            } catch (SQLException e14) {
                C20144g.m57928b(f69577c, e14, "Unable to update registration table", new Object[0]);
                try {
                    sQLiteDatabase.execSQL("DROP TABLE IF EXISTS registration");
                    sQLiteDatabase.execSQL("CREATE TABLE registration (id INTEGER PRIMARY KEY AUTOINCREMENT, platform VARCHAR, subscriber_key VARCHAR, et_app_id VARCHAR, badge INTEGER, timezone INTEGER, dst SMALLINT, tags VARCHAR, attributes VARCHAR, platform_version VARCHAR, push_enabled SMALLINT, location_enabled SMALLINT, hwid VARCHAR, gcm_sender_id VARCHAR, system_token VARCHAR, device_id VARCHAR, app_version VARCHAR, sdk_version VARCHAR, locale VARCHAR )");
                    sQLiteDatabase.setTransactionSuccessful();
                } catch (Exception e15) {
                    C20144g.m57928b(f69577c, e15, "Unable to create registration table", new Object[0]);
                }
            }
            sQLiteDatabase.endTransaction();
            try {
                sQLiteDatabase.beginTransaction();
                Cursor cursorRawQuery = sQLiteDatabase.rawQuery("SELECT id, attributes FROM registration", null);
                if (cursorRawQuery != null) {
                    if (cursorRawQuery.moveToFirst()) {
                        do {
                            try {
                                ArrayList<a> arrayListM58936a = m58936a(crypto.decString(cursorRawQuery.getString(cursorRawQuery.getColumnIndex(C20314k.a.f69536h))));
                                C1740b c1740b = new C1740b();
                                if (!arrayListM58936a.isEmpty()) {
                                    for (int size = arrayListM58936a.size() - 1; size >= 0; size--) {
                                        c1740b.add(arrayListM58936a.get(size));
                                    }
                                    ContentValues contentValues2 = new ContentValues();
                                    contentValues2.put(C20314k.a.f69536h, crypto.encString(m58935a(c1740b)));
                                    sQLiteDatabase.update(C20314k.f69526e, contentValues2, "id=?", new String[]{cursorRawQuery.getString(cursorRawQuery.getColumnIndex("id"))});
                                }
                            } catch (Exception e16) {
                                C20144g.m57927b(f69577c, "Unable to remove duplicate attributes from row", e16);
                            }
                        } while (cursorRawQuery.moveToNext());
                    }
                    cursorRawQuery.close();
                }
                sQLiteDatabase.setTransactionSuccessful();
                sQLiteDatabase.endTransaction();
            } finally {
                sQLiteDatabase.endTransaction();
            }
        } catch (Throwable th4) {
            throw th4;
        }
    }

    /* renamed from: b */
    public static void m58940b(@NonNull SQLiteDatabase sQLiteDatabase, @NonNull Context context, @NonNull Crypto crypto) {
        m58943e(sQLiteDatabase);
        m58939b(sQLiteDatabase);
        m58942d(sQLiteDatabase);
        m58941c(sQLiteDatabase);
        m58938a(sQLiteDatabase, context, crypto);
        m58937a(sQLiteDatabase);
    }

    /* renamed from: a */
    private static ArrayList<a> m58936a(String str) {
        ArrayList<a> arrayList = new ArrayList<>();
        if (!TextUtils.isEmpty(str)) {
            String[] strArrSplit = str.split("\\^\\|\\^");
            int i14 = 0;
            while (i14 < strArrSplit.length) {
                while (true) {
                    String str2 = strArrSplit[i14];
                    if (str2 != null && !str2.isEmpty()) {
                        break;
                    }
                    i14++;
                }
                int i15 = i14 + 1;
                if (i15 >= strArrSplit.length) {
                    arrayList.add(new a(strArrSplit[i14], ""));
                } else {
                    arrayList.add(new a(strArrSplit[i14], strArrSplit[i15]));
                }
                i14 += 2;
            }
        }
        return arrayList;
    }

    /* renamed from: a */
    private static synchronized String m58935a(Collection<a> collection) {
        if (collection == null) {
            return null;
        }
        try {
            ArrayList<a> arrayList = new ArrayList(collection.size());
            Iterator<a> it = collection.iterator();
            while (it.hasNext()) {
                arrayList.add(it.next());
            }
            StringBuilder sb4 = new StringBuilder();
            for (a aVar : arrayList) {
                if (aVar != null) {
                    sb4.append(aVar.f69578a);
                    sb4.append("^|^");
                    sb4.append(aVar.f69579b);
                    sb4.append("^|^");
                } else {
                    C20144g.m57937e(f69577c, "A null attribute was encountered.", new Object[0]);
                }
            }
            return sb4.toString();
        } catch (Throwable th4) {
            throw th4;
        }
    }
}
