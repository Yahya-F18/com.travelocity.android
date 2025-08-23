package com.salesforce.marketingcloud.storage.p158db;

import android.annotation.SuppressLint;
import android.content.ContentValues;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import androidx.annotation.NonNull;
import java.util.Collection;
import java.util.Iterator;

@SuppressLint({"UnknownNullness"})
/* renamed from: com.salesforce.marketingcloud.storage.db.b */
/* loaded from: classes11.dex */
public abstract class AbstractC20305b {

    /* renamed from: d */
    protected static final String f69469d = "%s = ?";

    /* renamed from: c */
    protected final SQLiteDatabase f69470c;

    public AbstractC20305b(SQLiteDatabase sQLiteDatabase) {
        this.f69470c = sQLiteDatabase;
    }

    /* renamed from: a */
    public final int m58770a(String str, String[] strArr) {
        return this.f69470c.delete(mo58766o(), str, strArr);
    }

    /* renamed from: b */
    public void m58778b(String str, @NonNull Collection<String> collection) throws SQLException {
        this.f69470c.execSQL(C20306c.m58782a("DROP TABLE IF EXISTS tmp_%s;", str));
        this.f69470c.execSQL(C20306c.m58782a("CREATE TEMPORARY TABLE tmp_%s(id VARCHAR);", str));
        ContentValues contentValues = new ContentValues();
        Iterator<String> it = collection.iterator();
        while (it.hasNext()) {
            contentValues.put("id", it.next());
            this.f69470c.insert(C20306c.m58782a("tmp_%s", str), null, contentValues);
        }
    }

    /* renamed from: c */
    public final int m58779c(@NonNull Collection<String> collection) throws SQLException {
        return m58767a(mo58766o(), collection, false);
    }

    /* renamed from: h */
    public void m58780h(String str) throws SQLException {
        this.f69470c.execSQL(C20306c.m58782a("DROP TABLE IF EXISTS tmp_%s;", str));
    }

    /* renamed from: i */
    public final int m58781i(String str) {
        return m58770a(str, (String[]) null);
    }

    /* renamed from: o */
    public abstract String mo58766o();

    /* renamed from: a */
    private int m58767a(@NonNull String str, Collection<String> collection, boolean z14) {
        try {
            this.f69470c.beginTransaction();
            m58778b(str, collection);
            int iDelete = this.f69470c.delete(str, C20306c.m58782a("id IN(SELECT %1$s.id FROM %1$s LEFT JOIN tmp_%1$s ON %1$s.id = tmp_%1$s.id WHERE tmp_%1$s.id %2$s)", str, z14 ? "IS NULL" : "IS NOT NULL"), null);
            m58780h(str);
            this.f69470c.setTransactionSuccessful();
            this.f69470c.endTransaction();
            return iDelete;
        } catch (SQLException e14) {
            this.f69470c.endTransaction();
            throw e14;
        }
    }

    /* renamed from: a */
    public final int m58769a(@NonNull String str, @NonNull Collection<String> collection) throws SQLException {
        return m58767a(str, collection, true);
    }

    /* renamed from: a */
    public final long m58771a(ContentValues contentValues) {
        return this.f69470c.insert(mo58766o(), null, contentValues);
    }

    /* renamed from: a */
    public final Cursor m58772a(String str, String[] strArr, String str2, String[] strArr2) {
        return this.f69470c.query(str, strArr, str2, strArr2, null, null, null);
    }

    /* renamed from: a */
    public final Cursor m58773a(String[] strArr, String str) {
        return m58776a(strArr, str, null, null, null, null, null);
    }

    /* renamed from: a */
    public final Cursor m58774a(String[] strArr, String str, String[] strArr2) {
        return m58776a(strArr, str, strArr2, null, null, null, null);
    }

    /* renamed from: a */
    public final Cursor m58775a(String[] strArr, String str, String[] strArr2, String str2, String str3, String str4) {
        return this.f69470c.query(false, mo58766o(), strArr, str, strArr2, str2, str3, str4, null);
    }

    /* renamed from: a */
    public final Cursor m58776a(String[] strArr, String str, String[] strArr2, String str2, String str3, String str4, String str5) {
        return this.f69470c.query(false, mo58766o(), strArr, str, strArr2, str2, str3, str4, str5);
    }

    /* renamed from: a */
    public final int m58768a(ContentValues contentValues, String str, String[] strArr) {
        return this.f69470c.update(mo58766o(), contentValues, str, strArr);
    }

    /* renamed from: a */
    public final void m58777a(ContentValues contentValues, @NonNull Collection<String> collection) {
        try {
            this.f69470c.beginTransactionNonExclusive();
            m58778b(mo58766o(), collection);
            m58768a(contentValues, C20306c.m58782a("id IN(SELECT %1$s.id FROM %1$s LEFT JOIN tmp_%1$s ON %1$s.id = tmp_%1$s.id WHERE tmp_%1$s.id IS NOT NULL)", mo58766o()), (String[]) null);
            m58780h(mo58766o());
            this.f69470c.setTransactionSuccessful();
            this.f69470c.endTransaction();
        } catch (SQLException e14) {
            this.f69470c.endTransaction();
            throw e14;
        }
    }
}
