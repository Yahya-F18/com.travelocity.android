package com.salesforce.marketingcloud.storage.p158db;

import android.annotation.SuppressLint;
import android.content.ContentValues;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.salesforce.marketingcloud.internal.C20162k;
import com.salesforce.marketingcloud.registration.Registration;
import com.salesforce.marketingcloud.storage.InterfaceC20338k;
import com.salesforce.marketingcloud.util.C20354j;
import com.salesforce.marketingcloud.util.Crypto;
import java.util.Locale;

@SuppressLint({"UnknownNullness"})
/* renamed from: com.salesforce.marketingcloud.storage.db.k */
/* loaded from: classes11.dex */
public final class C20314k extends AbstractC20305b implements InterfaceC20338k {

    /* renamed from: e */
    public static final String f69526e = "registration";

    /* renamed from: f */
    private static final String[] f69527f = {"id", a.f69530b, a.f69531c, a.f69532d, a.f69533e, a.f69534f, a.f69535g, a.f69536h, a.f69537i, a.f69538j, a.f69539k, a.f69540l, a.f69541m, a.f69543o, a.f69544p, a.f69545q, a.f69546r, a.f69547s, a.f69542n};

    /* renamed from: g */
    private static final String f69528g = "CREATE TABLE registration (id INTEGER PRIMARY KEY AUTOINCREMENT, platform VARCHAR, subscriber_key VARCHAR, et_app_id VARCHAR, timezone INTEGER, dst SMALLINT, tags VARCHAR, attributes VARCHAR, platform_version VARCHAR, push_enabled SMALLINT, location_enabled SMALLINT, proximity_enabled SMALLINT, hwid VARCHAR, system_token VARCHAR, device_id VARCHAR, app_version VARCHAR, sdk_version VARCHAR, signed_string VARCHAR, locale VARCHAR );";

    /* renamed from: com.salesforce.marketingcloud.storage.db.k$a */
    public static class a {

        /* renamed from: a */
        public static final String f69529a = "id";

        /* renamed from: b */
        public static final String f69530b = "platform";

        /* renamed from: c */
        public static final String f69531c = "subscriber_key";

        /* renamed from: d */
        public static final String f69532d = "et_app_id";

        /* renamed from: e */
        public static final String f69533e = "timezone";

        /* renamed from: f */
        public static final String f69534f = "dst";

        /* renamed from: g */
        public static final String f69535g = "tags";

        /* renamed from: h */
        public static final String f69536h = "attributes";

        /* renamed from: i */
        public static final String f69537i = "platform_version";

        /* renamed from: j */
        public static final String f69538j = "push_enabled";

        /* renamed from: k */
        public static final String f69539k = "location_enabled";

        /* renamed from: l */
        public static final String f69540l = "proximity_enabled";

        /* renamed from: m */
        public static final String f69541m = "hwid";

        /* renamed from: n */
        public static final String f69542n = "locale";

        /* renamed from: o */
        public static final String f69543o = "system_token";

        /* renamed from: p */
        public static final String f69544p = "device_id";

        /* renamed from: q */
        public static final String f69545q = "app_version";

        /* renamed from: r */
        public static final String f69546r = "sdk_version";

        /* renamed from: s */
        public static final String f69547s = "signed_string";
    }

    public C20314k(SQLiteDatabase sQLiteDatabase) {
        super(sQLiteDatabase);
    }

    /* renamed from: b */
    public static void m58889b(SQLiteDatabase sQLiteDatabase) throws SQLException {
        sQLiteDatabase.execSQL(f69528g);
    }

    @Override // com.salesforce.marketingcloud.storage.InterfaceC20338k
    /* renamed from: a */
    public void mo58892a(Registration registration, @NonNull Crypto crypto) throws Exception {
        C20162k.m58115a(registration, (int) m58771a(m58890c(registration, crypto)));
    }

    @Override // com.salesforce.marketingcloud.storage.InterfaceC20338k
    /* renamed from: c */
    public int mo58894c() {
        return m58781i(m58887a("%1$s NOT IN ( SELECT %1$s FROM ( SELECT %1$s FROM %2$s ORDER BY %1$s DESC LIMIT 1))", "id", mo58766o()));
    }

    @Override // com.salesforce.marketingcloud.storage.InterfaceC20338k
    /* renamed from: l */
    public Registration mo58895l(@NonNull Crypto crypto) throws Exception {
        Cursor cursorM58776a = m58776a(f69527f, null, null, null, null, m58887a("%s DESC", "id"), "1");
        if (cursorM58776a != null) {
            registrationM58790d = cursorM58776a.moveToFirst() ? C20307d.m58790d(cursorM58776a, crypto) : null;
            cursorM58776a.close();
        }
        return registrationM58790d;
    }

    @Override // com.salesforce.marketingcloud.storage.InterfaceC20338k
    /* renamed from: n */
    public int mo58896n() {
        return m58781i(null);
    }

    @Override // com.salesforce.marketingcloud.storage.p158db.AbstractC20305b
    /* renamed from: o */
    public String mo58766o() {
        return f69526e;
    }

    /* renamed from: a */
    public static void m58888a(SQLiteDatabase sQLiteDatabase) throws SQLException {
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS registration");
    }

    /* renamed from: c */
    public static boolean m58891c(SQLiteDatabase sQLiteDatabase) throws SQLException {
        try {
            sQLiteDatabase.compileStatement(m58887a("SELECT %s FROM %s", TextUtils.join(",", f69527f), f69526e));
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    @Override // com.salesforce.marketingcloud.storage.InterfaceC20338k
    /* renamed from: b */
    public int mo58893b(Registration registration, @NonNull Crypto crypto) throws Exception {
        return m58768a(m58890c(registration, crypto), m58887a("%s = ?", "id"), new String[]{String.valueOf(C20162k.m58113a(registration))});
    }

    /* renamed from: a */
    private static String m58887a(String str, Object... objArr) {
        return String.format(Locale.ENGLISH, str, objArr);
    }

    /* renamed from: c */
    private static ContentValues m58890c(Registration registration, @NonNull Crypto crypto) throws Exception {
        ContentValues contentValues = new ContentValues();
        contentValues.put(a.f69531c, crypto.encString(registration.contactKey()));
        contentValues.put(a.f69547s, crypto.encString(registration.signedString()));
        contentValues.put(a.f69532d, crypto.encString(registration.appId()));
        contentValues.put(a.f69543o, crypto.encString(registration.systemToken()));
        contentValues.put(a.f69535g, crypto.encString(C20354j.m59073a(registration.tags())));
        contentValues.put(a.f69536h, crypto.encString(C20354j.m59072a(registration.attributes())));
        contentValues.put(a.f69544p, registration.deviceId());
        contentValues.put(a.f69530b, registration.platform());
        contentValues.put(a.f69533e, Integer.valueOf(registration.timeZone()));
        contentValues.put(a.f69534f, Integer.valueOf(registration.dst() ? 1 : 0));
        contentValues.put(a.f69537i, registration.platformVersion());
        contentValues.put(a.f69538j, Integer.valueOf(registration.pushEnabled() ? 1 : 0));
        contentValues.put(a.f69539k, Integer.valueOf(registration.locationEnabled() ? 1 : 0));
        contentValues.put(a.f69540l, Integer.valueOf(registration.proximityEnabled() ? 1 : 0));
        contentValues.put(a.f69541m, registration.hwid());
        contentValues.put(a.f69542n, registration.locale());
        contentValues.put(a.f69545q, registration.appVersion());
        contentValues.put(a.f69546r, registration.sdkVersion());
        return contentValues;
    }
}
