package com.salesforce.marketingcloud.storage.p158db.upgrades;

import android.annotation.SuppressLint;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import com.p063eg.clickstream.serde.Key;
import com.p063eg.shareduicomponents.common.typeahead.TypeaheadConstants;
import com.salesforce.marketingcloud.C20144g;
import com.salesforce.marketingcloud.storage.p158db.C20304a;
import com.salesforce.marketingcloud.storage.p158db.C20309f;
import com.salesforce.marketingcloud.storage.p158db.C20310g;
import com.salesforce.marketingcloud.storage.p158db.C20311h;
import com.salesforce.marketingcloud.storage.p158db.C20312i;
import com.salesforce.marketingcloud.storage.p158db.C20313j;
import com.salesforce.marketingcloud.storage.p158db.C20314k;
import com.salesforce.marketingcloud.util.Crypto;
import java.security.GeneralSecurityException;
import java.util.Set;
import kotlin.collections.C41080w;
import kotlin.collections.C41081x;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@SuppressLint({"Range"})
@SourceDebugExtension
/* renamed from: com.salesforce.marketingcloud.storage.db.upgrades.b */
/* loaded from: classes11.dex */
public final class C20319b {

    /* renamed from: a */
    @NotNull
    public static final C20319b f69560a = new C20319b();

    /* renamed from: b */
    @NotNull
    private static final String f69561b = C20144g.m57918a("Version11ToVersion12");

    /* renamed from: c */
    private static SQLiteDatabase f69562c;

    /* renamed from: d */
    private static Crypto f69563d;

    /* renamed from: e */
    private static Crypto f69564e;

    /* renamed from: com.salesforce.marketingcloud.storage.db.upgrades.b$a */
    public static final class a extends Lambda implements Function0<String> {

        /* renamed from: a */
        final /* synthetic */ String f69565a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str) {
            super(0);
            this.f69565a = str;
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "Attempting to migrate " + this.f69565a + " ...";
        }
    }

    /* renamed from: com.salesforce.marketingcloud.storage.db.upgrades.b$b */
    public static final class b extends Lambda implements Function0<String> {

        /* renamed from: a */
        final /* synthetic */ String f69566a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(String str) {
            super(0);
            this.f69566a = str;
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "Migration required for " + this.f69566a + " ...";
        }
    }

    /* renamed from: com.salesforce.marketingcloud.storage.db.upgrades.b$c */
    public static final class c extends Lambda implements Function0<String> {

        /* renamed from: a */
        final /* synthetic */ String f69567a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(String str) {
            super(0);
            this.f69567a = str;
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "Failed to migrate row from " + this.f69567a + ". Removing row and continuing ...";
        }
    }

    /* renamed from: com.salesforce.marketingcloud.storage.db.upgrades.b$d */
    public static final class d extends Lambda implements Function0<String> {

        /* renamed from: a */
        final /* synthetic */ String f69568a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(String str) {
            super(0);
            this.f69568a = str;
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "Migration NOT required for " + this.f69568a + TypeaheadConstants.DOT_VALUE;
        }
    }

    /* renamed from: com.salesforce.marketingcloud.storage.db.upgrades.b$e */
    public static final class e extends Lambda implements Function0<String> {

        /* renamed from: a */
        final /* synthetic */ String f69569a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(String str) {
            super(0);
            this.f69569a = str;
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "Migration complete for " + this.f69569a + TypeaheadConstants.DOT_VALUE;
        }
    }

    /* renamed from: com.salesforce.marketingcloud.storage.db.upgrades.b$f */
    public static final class f extends Lambda implements Function0<String> {

        /* renamed from: a */
        final /* synthetic */ String f69570a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(String str) {
            super(0);
            this.f69570a = str;
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "Failed to migrate " + this.f69570a + ". Dropping table ...";
        }
    }

    /* renamed from: com.salesforce.marketingcloud.storage.db.upgrades.b$g */
    public static final class g extends Lambda implements Function0<String> {

        /* renamed from: a */
        final /* synthetic */ String f69571a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(String str) {
            super(0);
            this.f69571a = str;
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return this.f69571a + " ready.";
        }
    }

    /* renamed from: com.salesforce.marketingcloud.storage.db.upgrades.b$h */
    public static final class h extends Lambda implements Function0<String> {

        /* renamed from: a */
        public static final h f69572a = new h();

        public h() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "Migrating from legacyCrypto to SFMC encryption";
        }
    }

    /* renamed from: com.salesforce.marketingcloud.storage.db.upgrades.b$i */
    public static final class i extends Lambda implements Function0<String> {

        /* renamed from: a */
        public static final i f69573a = new i();

        public i() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "The data migration cannot be executed due to the unavailability of the legacyCrypto reference.";
        }
    }

    /* renamed from: com.salesforce.marketingcloud.storage.db.upgrades.b$j */
    public static final class j extends Lambda implements Function0<String> {

        /* renamed from: a */
        final /* synthetic */ Exception f69574a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(Exception exc) {
            super(0);
            this.f69574a = exc;
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return String.valueOf(this.f69574a.getMessage());
        }
    }

    private C20319b() {
    }

    /* renamed from: a */
    private final void m58919a() {
        SQLiteDatabase sQLiteDatabase = f69562c;
        SQLiteDatabase sQLiteDatabase2 = null;
        if (sQLiteDatabase == null) {
            Intrinsics.m123828w("database");
            sQLiteDatabase = null;
        }
        sQLiteDatabase.beginTransaction();
        try {
            SQLiteDatabase sQLiteDatabase3 = f69562c;
            if (sQLiteDatabase3 == null) {
                Intrinsics.m123828w("database");
                sQLiteDatabase3 = null;
            }
            sQLiteDatabase3.execSQL("DELETE FROM inbox_messages;");
            SQLiteDatabase sQLiteDatabase4 = f69562c;
            if (sQLiteDatabase4 == null) {
                Intrinsics.m123828w("database");
                sQLiteDatabase4 = null;
            }
            sQLiteDatabase4.execSQL("DELETE FROM messages;");
            SQLiteDatabase sQLiteDatabase5 = f69562c;
            if (sQLiteDatabase5 == null) {
                Intrinsics.m123828w("database");
                sQLiteDatabase5 = null;
            }
            sQLiteDatabase5.execSQL("DELETE FROM registration;");
            SQLiteDatabase sQLiteDatabase6 = f69562c;
            if (sQLiteDatabase6 == null) {
                Intrinsics.m123828w("database");
                sQLiteDatabase6 = null;
            }
            sQLiteDatabase6.execSQL("DELETE FROM device_stats;");
            SQLiteDatabase sQLiteDatabase7 = f69562c;
            if (sQLiteDatabase7 == null) {
                Intrinsics.m123828w("database");
                sQLiteDatabase7 = null;
            }
            sQLiteDatabase7.execSQL("DELETE FROM in_app_messages;");
            SQLiteDatabase sQLiteDatabase8 = f69562c;
            if (sQLiteDatabase8 == null) {
                Intrinsics.m123828w("database");
                sQLiteDatabase8 = null;
            }
            sQLiteDatabase8.execSQL("DELETE FROM analytic_item;");
            SQLiteDatabase sQLiteDatabase9 = f69562c;
            if (sQLiteDatabase9 == null) {
                Intrinsics.m123828w("database");
                sQLiteDatabase9 = null;
            }
            sQLiteDatabase9.execSQL("DELETE FROM regions;");
            SQLiteDatabase sQLiteDatabase10 = f69562c;
            if (sQLiteDatabase10 == null) {
                Intrinsics.m123828w("database");
                sQLiteDatabase10 = null;
            }
            sQLiteDatabase10.execSQL("DELETE FROM location_table;");
            SQLiteDatabase sQLiteDatabase11 = f69562c;
            if (sQLiteDatabase11 == null) {
                Intrinsics.m123828w("database");
                sQLiteDatabase11 = null;
            }
            sQLiteDatabase11.setTransactionSuccessful();
            SQLiteDatabase sQLiteDatabase12 = f69562c;
            if (sQLiteDatabase12 == null) {
                Intrinsics.m123828w("database");
            } else {
                sQLiteDatabase2 = sQLiteDatabase12;
            }
            sQLiteDatabase2.endTransaction();
        } catch (Throwable th4) {
            SQLiteDatabase sQLiteDatabase13 = f69562c;
            if (sQLiteDatabase13 == null) {
                Intrinsics.m123828w("database");
            } else {
                sQLiteDatabase2 = sQLiteDatabase13;
            }
            sQLiteDatabase2.endTransaction();
            throw th4;
        }
    }

    /* renamed from: b */
    private final String m58924b(String str, Crypto crypto) {
        return crypto.encString(str);
    }

    /* renamed from: a */
    private final String m58918a(String str, Crypto crypto) {
        return crypto.decString(str);
    }

    /* renamed from: a */
    private final String m58917a(String str) throws GeneralSecurityException {
        try {
            Crypto crypto = f69564e;
            Crypto crypto2 = null;
            if (crypto == null) {
                Intrinsics.m123828w("legacyCrypto");
                crypto = null;
            }
            String strM58918a = m58918a(str, crypto);
            if (strM58918a == null) {
                return null;
            }
            C20319b c20319b = f69560a;
            Crypto crypto3 = f69563d;
            if (crypto3 == null) {
                Intrinsics.m123828w("crypto");
            } else {
                crypto2 = crypto3;
            }
            return c20319b.m58924b(strM58918a, crypto2);
        } catch (Exception unused) {
            throw new GeneralSecurityException("Failed to migrate data.");
        }
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00a0  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void m58922a(java.lang.String r12, java.lang.String r13, java.lang.String[] r14, java.util.Set<java.lang.String> r15) throws android.database.SQLException {
        /*
            Method dump skipped, instructions count: 328
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.salesforce.marketingcloud.storage.p158db.upgrades.C20319b.m58922a(java.lang.String, java.lang.String, java.lang.String[], java.util.Set):void");
    }

    /* renamed from: a */
    public static /* synthetic */ void m58921a(C20319b c20319b, String str, String str2, String[] strArr, Set set, int i14, Object obj) throws SQLException {
        if ((i14 & 4) != 0) {
            strArr = null;
        }
        c20319b.m58922a(str, str2, strArr, set);
    }

    /* renamed from: a */
    private final boolean m58923a(Set<String> set) {
        try {
            Crypto crypto = f69563d;
            if (crypto == null) {
                Intrinsics.m123828w("crypto");
                crypto = null;
            }
            return crypto.decString((String) CollectionsKt.m123359u0(set)) == null;
        } catch (Exception unused) {
            return true;
        }
    }

    @JvmStatic
    /* renamed from: a */
    public static final void m58920a(@NotNull SQLiteDatabase sQLiteDatabase, @NotNull Crypto crypto, Crypto crypto2) {
        SQLiteDatabase sQLiteDatabase2;
        SQLiteDatabase db4 = sQLiteDatabase;
        Intrinsics.checkNotNullParameter(db4, "db");
        Intrinsics.checkNotNullParameter(crypto, "crypto");
        C20144g c20144g = C20144g.f68663a;
        String str = f69561b;
        C20144g.m57930c(c20144g, str, null, h.f69572a, 2, null);
        f69562c = db4;
        if (crypto2 == null) {
            C20144g.m57926b(c20144g, str, null, i.f69573a, 2, null);
            f69560a.m58919a();
            return;
        }
        f69563d = crypto;
        f69564e = crypto2;
        SQLiteDatabase sQLiteDatabase3 = null;
        try {
            if (db4 == null) {
                try {
                    Intrinsics.m123828w("database");
                    db4 = null;
                } catch (Exception e14) {
                    C20144g.f68663a.m57944b(f69561b, e14, new j(e14));
                    sQLiteDatabase2 = f69562c;
                    if (sQLiteDatabase2 == null) {
                    }
                    sQLiteDatabase3.endTransaction();
                }
            }
            db4.beginTransaction();
            C20319b c20319b = f69560a;
            m58921a(c20319b, C20310g.f69482e, "SELECT * FROM inbox_messages;", null, C41080w.m123628d("message_json"), 4, null);
            m58921a(c20319b, C20312i.f69494e, "SELECT * FROM messages;", null, C41081x.m123634j("title", "alert", C20312i.a.f69502e, C20312i.a.f69503f, "url", C20312i.a.f69510m, C20312i.a.f69504g, C20312i.a.f69511n), 4, null);
            m58921a(c20319b, C20314k.f69526e, "SELECT * FROM registration;", null, C41081x.m123634j(C20314k.a.f69531c, C20314k.a.f69547s, C20314k.a.f69532d, C20314k.a.f69543o, C20314k.a.f69535g, C20314k.a.f69536h), 4, null);
            m58921a(c20319b, "device_stats", "SELECT * FROM device_stats;", null, C41080w.m123628d(Key.EVENT_DATA), 4, null);
            m58921a(c20319b, C20309f.f69476e, "SELECT * FROM in_app_messages;", null, C41081x.m123634j("media_url", "message_json"), 4, null);
            m58921a(c20319b, C20304a.f69454e, "SELECT * FROM analytic_item;", null, C41081x.m123634j(C20304a.a.f69465g, "predictive_intelligence_identifier", C20304a.a.f69466h), 4, null);
            m58921a(c20319b, C20313j.f69523e, "SELECT * FROM regions;", null, C41081x.m123634j(C20311h.a.f69492b, C20311h.a.f69493c, "beacon_guid", "description", "name"), 4, null);
            m58921a(c20319b, C20311h.f69487e, "SELECT * FROM location_table;", null, C41081x.m123634j(C20311h.a.f69492b, C20311h.a.f69493c), 4, null);
            SQLiteDatabase sQLiteDatabase4 = f69562c;
            if (sQLiteDatabase4 == null) {
                Intrinsics.m123828w("database");
                sQLiteDatabase4 = null;
            }
            sQLiteDatabase4.setTransactionSuccessful();
            sQLiteDatabase2 = f69562c;
            if (sQLiteDatabase2 == null) {
                Intrinsics.m123828w("database");
            } else {
                sQLiteDatabase3 = sQLiteDatabase2;
            }
            sQLiteDatabase3.endTransaction();
        } catch (Throwable th4) {
            SQLiteDatabase sQLiteDatabase5 = f69562c;
            if (sQLiteDatabase5 == null) {
                Intrinsics.m123828w("database");
            } else {
                sQLiteDatabase3 = sQLiteDatabase5;
            }
            sQLiteDatabase3.endTransaction();
            throw th4;
        }
    }
}
