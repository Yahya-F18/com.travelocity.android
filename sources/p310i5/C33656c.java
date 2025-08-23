package p310i5;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import androidx.media3.common.util.C4197k0;
import androidx.media3.database.DatabaseIOException;
import p200e5.C24024u;

/* compiled from: VersionTable.java */
/* renamed from: i5.c */
/* loaded from: classes.dex */
public final class C33656c {
    static {
        C24024u.m70747a("media3.database");
    }

    /* renamed from: a */
    public static String[] m99839a(int i14, String str) {
        return new String[]{Integer.toString(i14), str};
    }

    /* renamed from: b */
    public static int m99840b(SQLiteDatabase sQLiteDatabase, int i14, String str) throws DatabaseIOException {
        try {
            if (!C4197k0.m19283p1(sQLiteDatabase, "ExoPlayerVersions")) {
                return -1;
            }
            Cursor cursorQuery = sQLiteDatabase.query("ExoPlayerVersions", new String[]{"version"}, "feature = ? AND instance_uid = ?", m99839a(i14, str), null, null, null);
            try {
                if (cursorQuery.getCount() == 0) {
                    cursorQuery.close();
                    return -1;
                }
                cursorQuery.moveToNext();
                int i15 = cursorQuery.getInt(0);
                cursorQuery.close();
                return i15;
            } finally {
            }
        } catch (SQLException e14) {
            throw new DatabaseIOException(e14);
        }
    }

    /* renamed from: c */
    public static void m99841c(SQLiteDatabase sQLiteDatabase, int i14, String str) throws DatabaseIOException {
        try {
            if (C4197k0.m19283p1(sQLiteDatabase, "ExoPlayerVersions")) {
                sQLiteDatabase.delete("ExoPlayerVersions", "feature = ? AND instance_uid = ?", m99839a(i14, str));
            }
        } catch (SQLException e14) {
            throw new DatabaseIOException(e14);
        }
    }

    /* renamed from: d */
    public static void m99842d(SQLiteDatabase sQLiteDatabase, int i14, String str, int i15) throws DatabaseIOException, SQLException {
        try {
            sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS ExoPlayerVersions (feature INTEGER NOT NULL,instance_uid TEXT NOT NULL,version INTEGER NOT NULL,PRIMARY KEY (feature, instance_uid))");
            ContentValues contentValues = new ContentValues();
            contentValues.put("feature", Integer.valueOf(i14));
            contentValues.put("instance_uid", str);
            contentValues.put("version", Integer.valueOf(i15));
            sQLiteDatabase.replaceOrThrow("ExoPlayerVersions", null, contentValues);
        } catch (SQLException e14) {
            throw new DatabaseIOException(e14);
        }
    }
}
