package p371k5;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import androidx.media3.common.util.C4176a;
import androidx.media3.database.DatabaseIOException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import p310i5.C33656c;
import p310i5.InterfaceC33654a;

/* compiled from: CacheFileMetadataIndex.java */
/* renamed from: k5.b */
/* loaded from: classes.dex */
public final class C38693b {

    /* renamed from: c */
    public static final String[] f149627c = {"name", "length", "last_touch_timestamp"};

    /* renamed from: a */
    public final InterfaceC33654a f149628a;

    /* renamed from: b */
    public String f149629b;

    public C38693b(InterfaceC33654a interfaceC33654a) {
        this.f149628a = interfaceC33654a;
    }

    /* renamed from: a */
    public static void m115671a(SQLiteDatabase sQLiteDatabase, String str) throws SQLException {
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS " + str);
    }

    /* renamed from: d */
    public static String m115672d(String str) {
        return "ExoPlayerCacheFileMetadata" + str;
    }

    /* renamed from: b */
    public Map<String, C38692a> m115673b() throws DatabaseIOException {
        try {
            Cursor cursorM115674c = m115674c();
            try {
                HashMap map = new HashMap(cursorM115674c.getCount());
                while (cursorM115674c.moveToNext()) {
                    map.put((String) C4176a.m19074e(cursorM115674c.getString(0)), new C38692a(cursorM115674c.getLong(1), cursorM115674c.getLong(2)));
                }
                cursorM115674c.close();
                return map;
            } finally {
            }
        } catch (SQLException e14) {
            throw new DatabaseIOException(e14);
        }
    }

    /* renamed from: c */
    public final Cursor m115674c() {
        C4176a.m19074e(this.f149629b);
        return this.f149628a.getReadableDatabase().query(this.f149629b, f149627c, null, null, null, null, null);
    }

    /* renamed from: e */
    public void m115675e(long j14) throws DatabaseIOException {
        try {
            String hexString = Long.toHexString(j14);
            this.f149629b = m115672d(hexString);
            if (C33656c.m99840b(this.f149628a.getReadableDatabase(), 2, hexString) != 1) {
                SQLiteDatabase writableDatabase = this.f149628a.getWritableDatabase();
                writableDatabase.beginTransactionNonExclusive();
                try {
                    C33656c.m99842d(writableDatabase, 2, hexString, 1);
                    m115671a(writableDatabase, this.f149629b);
                    writableDatabase.execSQL("CREATE TABLE " + this.f149629b + " (name TEXT PRIMARY KEY NOT NULL,length INTEGER NOT NULL,last_touch_timestamp INTEGER NOT NULL)");
                    writableDatabase.setTransactionSuccessful();
                } finally {
                    writableDatabase.endTransaction();
                }
            }
        } catch (SQLException e14) {
            throw new DatabaseIOException(e14);
        }
    }

    /* renamed from: f */
    public void m115676f(String str) throws DatabaseIOException {
        C4176a.m19074e(this.f149629b);
        try {
            this.f149628a.getWritableDatabase().delete(this.f149629b, "name = ?", new String[]{str});
        } catch (SQLException e14) {
            throw new DatabaseIOException(e14);
        }
    }

    /* renamed from: g */
    public void m115677g(Set<String> set) throws DatabaseIOException {
        C4176a.m19074e(this.f149629b);
        try {
            SQLiteDatabase writableDatabase = this.f149628a.getWritableDatabase();
            writableDatabase.beginTransactionNonExclusive();
            try {
                Iterator<String> it = set.iterator();
                while (it.hasNext()) {
                    writableDatabase.delete(this.f149629b, "name = ?", new String[]{it.next()});
                }
                writableDatabase.setTransactionSuccessful();
                writableDatabase.endTransaction();
            } catch (Throwable th4) {
                writableDatabase.endTransaction();
                throw th4;
            }
        } catch (SQLException e14) {
            throw new DatabaseIOException(e14);
        }
    }

    /* renamed from: h */
    public void m115678h(String str, long j14, long j15) throws DatabaseIOException, SQLException {
        C4176a.m19074e(this.f149629b);
        try {
            SQLiteDatabase writableDatabase = this.f149628a.getWritableDatabase();
            ContentValues contentValues = new ContentValues();
            contentValues.put("name", str);
            contentValues.put("length", Long.valueOf(j14));
            contentValues.put("last_touch_timestamp", Long.valueOf(j15));
            writableDatabase.replaceOrThrow(this.f149629b, null, contentValues);
        } catch (SQLException e14) {
            throw new DatabaseIOException(e14);
        }
    }
}
