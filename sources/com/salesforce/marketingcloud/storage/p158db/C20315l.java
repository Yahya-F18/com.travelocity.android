package com.salesforce.marketingcloud.storage.p158db;

import android.annotation.SuppressLint;
import android.content.Context;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import com.salesforce.marketingcloud.C20144g;
import com.salesforce.marketingcloud.storage.exceptions.C20331a;
import com.salesforce.marketingcloud.storage.p158db.upgrades.C20318a;
import com.salesforce.marketingcloud.storage.p158db.upgrades.C20319b;
import com.salesforce.marketingcloud.storage.p158db.upgrades.C20320c;
import com.salesforce.marketingcloud.storage.p158db.upgrades.C20321d;
import com.salesforce.marketingcloud.storage.p158db.upgrades.C20322e;
import com.salesforce.marketingcloud.storage.p158db.upgrades.C20323f;
import com.salesforce.marketingcloud.storage.p158db.upgrades.C20324g;
import com.salesforce.marketingcloud.storage.p158db.upgrades.C20325h;
import com.salesforce.marketingcloud.storage.p158db.upgrades.C20326i;
import com.salesforce.marketingcloud.storage.p158db.upgrades.C20327j;
import com.salesforce.marketingcloud.storage.p158db.upgrades.C20328k;
import com.salesforce.marketingcloud.util.Crypto;
import java.util.Locale;

@SuppressLint({"UnknownNullness"})
/* renamed from: com.salesforce.marketingcloud.storage.db.l */
/* loaded from: classes11.dex */
public final class C20315l extends SQLiteOpenHelper {

    /* renamed from: e */
    public static final int f69548e = 12;

    /* renamed from: f */
    private static final String f69549f = "mcsdk_%s.db";

    /* renamed from: g */
    private static final String f69550g = C20144g.m57918a("StorageSqliteOpenHelper");

    /* renamed from: a */
    private final Context f69551a;

    /* renamed from: b */
    private final Crypto f69552b;

    /* renamed from: c */
    private final Crypto f69553c;

    /* renamed from: d */
    private boolean f69554d;

    public C20315l(Context context, Crypto crypto, String str) {
        this(context, crypto, m58897a(str), 12, null);
    }

    /* renamed from: a */
    public static String m58897a(String str) {
        return String.format(Locale.ENGLISH, f69549f, str);
    }

    /* renamed from: b */
    public void m58900b() throws Exception {
        SQLiteDatabase writableDatabase = getWritableDatabase();
        m58898a(writableDatabase);
        writableDatabase.execSQL("VACUUM");
        onCreate(writableDatabase);
    }

    /* renamed from: c */
    public void m58901c() throws IllegalStateException, C20331a {
        SQLiteDatabase writableDatabase = getWritableDatabase();
        if (!C20314k.m58891c(writableDatabase)) {
            C20144g.m57937e(f69550g, "Database table %s was not initialized properly and will be dropped and recreated.  Some data may be lost.", C20314k.f69526e);
            try {
                m58900b();
                if (!C20314k.m58891c(writableDatabase)) {
                    throw new IllegalStateException(String.format(Locale.ENGLISH, "%s could not be initialized.", C20314k.f69526e));
                }
                throw new C20331a();
            } catch (Exception e14) {
                throw new IllegalStateException(e14.getMessage(), e14);
            }
        }
        if (!C20310g.m58832d(writableDatabase)) {
            throw new IllegalStateException(String.format(Locale.ENGLISH, "%s could not be initialized.", C20310g.f69482e));
        }
        if (!C20304a.m58763d(writableDatabase)) {
            throw new IllegalStateException(String.format(Locale.ENGLISH, "%s could not be initialized.", C20304a.f69454e));
        }
        if (!C20313j.m58877g(writableDatabase)) {
            throw new IllegalStateException(String.format(Locale.ENGLISH, "%s could not be initialized.", C20313j.f69523e));
        }
        if (!C20312i.m58861d(writableDatabase)) {
            throw new IllegalStateException(String.format(Locale.ENGLISH, "%s could not be initialized.", C20312i.f69494e));
        }
        if (!C20311h.m58851d(writableDatabase)) {
            throw new IllegalStateException(String.format(Locale.ENGLISH, "%s could not be initialized.", C20311h.f69487e));
        }
        if (!C20316m.m58907d(writableDatabase)) {
            throw new IllegalStateException(String.format(Locale.ENGLISH, "%s could not be initialized.", C20316m.f69555g));
        }
        if (!C20309f.m58816m(writableDatabase)) {
            throw new IllegalStateException(String.format(Locale.ENGLISH, "%s could not be initialized.", C20309f.f69476e));
        }
        if (!C20308e.m58800d(writableDatabase)) {
            throw new IllegalStateException(String.format(Locale.ENGLISH, "%s could not be initialized.", "device_stats"));
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.beginTransaction();
        try {
            C20314k.m58889b(sQLiteDatabase);
            C20310g.m58828b(sQLiteDatabase);
            C20304a.m58760b(sQLiteDatabase);
            C20313j.m58874d(sQLiteDatabase);
            C20312i.m58859b(sQLiteDatabase);
            C20311h.m58849b(sQLiteDatabase);
            C20309f.m58812i(sQLiteDatabase);
            C20316m.m58904b(sQLiteDatabase);
            C20308e.m58798b(sQLiteDatabase);
            sQLiteDatabase.setTransactionSuccessful();
        } finally {
            sQLiteDatabase.endTransaction();
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onDowngrade(SQLiteDatabase sQLiteDatabase, int i14, int i15) {
        C20144g.m57937e(f69550g, "SQLite database being downgraded from %d to %d", Integer.valueOf(i15), Integer.valueOf(i14));
        this.f69554d = true;
        m58898a(sQLiteDatabase);
        onCreate(sQLiteDatabase);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onOpen(SQLiteDatabase sQLiteDatabase) throws SQLException {
        super.onOpen(sQLiteDatabase);
        if (sQLiteDatabase.isReadOnly()) {
            return;
        }
        sQLiteDatabase.execSQL("PRAGMA foreign_keys=ON");
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i14, int i15) throws Throwable {
        if (i14 < 2) {
            Crypto crypto = this.f69553c;
            if (crypto == null) {
                throw new IllegalStateException("Null crypto. Could not upgrade DB schema to 2.");
            }
            C20320c.m58940b(sQLiteDatabase, this.f69551a, crypto);
        }
        if (i14 < 3) {
            C20321d.m58950f(sQLiteDatabase);
        }
        if (i14 < 4) {
            C20322e.m58953c(sQLiteDatabase);
        }
        if (i14 < 5) {
            C20323f.m58955b(sQLiteDatabase);
        }
        if (i14 < 6) {
            C20324g.m58957b(sQLiteDatabase);
        }
        if (i14 < 7) {
            C20325h.m58959b(sQLiteDatabase);
        }
        if (i14 < 8) {
            C20326i.m58960a(sQLiteDatabase);
        }
        if (i14 < 9) {
            C20327j.m58962b(sQLiteDatabase);
        }
        if (i14 < 10) {
            Crypto crypto2 = this.f69553c;
            if (crypto2 == null) {
                throw new IllegalStateException("Null crypto. Could not upgrade DB schema to 10.");
            }
            C20328k.m58966b(sQLiteDatabase, crypto2);
        }
        if (i14 < 11) {
            Crypto crypto3 = this.f69553c;
            if (crypto3 == null) {
                throw new IllegalStateException("Null crypto. Could not upgrade DB schema to 11.");
            }
            C20318a.m58916b(sQLiteDatabase, crypto3);
        }
        if (i14 < 12) {
            C20319b.m58920a(sQLiteDatabase, this.f69552b, this.f69553c);
        }
    }

    public C20315l(Context context, Crypto crypto, String str, int i14, Crypto crypto2) {
        super(context, str, (SQLiteDatabase.CursorFactory) null, i14);
        this.f69551a = context;
        this.f69552b = crypto;
        this.f69553c = crypto2;
    }

    /* renamed from: a */
    private void m58898a(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.beginTransaction();
        try {
            C20314k.m58888a(sQLiteDatabase);
            C20310g.m58827a(sQLiteDatabase);
            C20304a.m58758a(sQLiteDatabase);
            C20313j.m58873c(sQLiteDatabase);
            C20312i.m58857a(sQLiteDatabase);
            C20311h.m58848a(sQLiteDatabase);
            C20309f.m58808e(sQLiteDatabase);
            C20316m.m58903a(sQLiteDatabase);
            C20308e.m58796a(sQLiteDatabase);
            sQLiteDatabase.setTransactionSuccessful();
        } finally {
            sQLiteDatabase.endTransaction();
        }
    }

    public C20315l(Context context, Crypto crypto, String str, Crypto crypto2) {
        this(context, crypto, m58897a(str), 12, crypto2);
    }

    /* renamed from: a */
    public boolean m58899a() {
        return this.f69554d;
    }
}
