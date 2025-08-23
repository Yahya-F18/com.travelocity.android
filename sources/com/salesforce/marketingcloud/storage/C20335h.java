package com.salesforce.marketingcloud.storage;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.SharedPreferences;
import android.database.sqlite.SQLiteOpenHelper;
import androidx.annotation.NonNull;
import com.salesforce.marketingcloud.C20144g;
import com.salesforce.marketingcloud.InitializationStatus;
import com.salesforce.marketingcloud.internal.C20163l;
import com.salesforce.marketingcloud.storage.InterfaceC20301b;
import com.salesforce.marketingcloud.storage.exceptions.C20331a;
import com.salesforce.marketingcloud.storage.p158db.C20304a;
import com.salesforce.marketingcloud.storage.p158db.C20308e;
import com.salesforce.marketingcloud.storage.p158db.C20309f;
import com.salesforce.marketingcloud.storage.p158db.C20310g;
import com.salesforce.marketingcloud.storage.p158db.C20311h;
import com.salesforce.marketingcloud.storage.p158db.C20312i;
import com.salesforce.marketingcloud.storage.p158db.C20313j;
import com.salesforce.marketingcloud.storage.p158db.C20314k;
import com.salesforce.marketingcloud.storage.p158db.C20315l;
import com.salesforce.marketingcloud.storage.p158db.C20316m;
import com.salesforce.marketingcloud.util.C20349e;
import com.salesforce.marketingcloud.util.Crypto;
import java.io.File;
import java.util.Locale;

@SuppressLint({"UnknownNullness"})
/* renamed from: com.salesforce.marketingcloud.storage.h */
/* loaded from: classes11.dex */
public class C20335h extends AbstractC20339l {

    /* renamed from: w */
    private static final String f69601w = "mcsdk_cache_%s";

    /* renamed from: j */
    private final InterfaceC20301b f69602j;

    /* renamed from: k */
    private final SharedPreferences f69603k;

    /* renamed from: l */
    private final C20315l f69604l;

    /* renamed from: m */
    private final C20303d f69605m;

    /* renamed from: n */
    private C20304a f69606n;

    /* renamed from: o */
    private C20312i f69607o;

    /* renamed from: p */
    private C20313j f69608p;

    /* renamed from: q */
    private C20314k f69609q;

    /* renamed from: r */
    private C20311h f69610r;

    /* renamed from: s */
    private C20310g f69611s;

    /* renamed from: t */
    private C20309f f69612t;

    /* renamed from: u */
    private C20316m f69613u;

    /* renamed from: v */
    private InterfaceC20302c f69614v;

    public C20335h(@NonNull Context context, Crypto crypto, @NonNull String str, @NonNull String str2, @NonNull C20163l c20163l, Crypto crypto2, boolean z14) {
        super(context, crypto, str, str2);
        C20315l c20315l = new C20315l(context, crypto, this.f69621c, crypto2);
        this.f69604l = c20315l;
        c20315l.getWritableDatabase();
        this.f69602j = new InterfaceC20301b.a(context, crypto, this.f69621c, crypto2, z14);
        SharedPreferences sharedPreferences = context.getSharedPreferences(AbstractC20339l.m58991a(this.f69621c), 0);
        this.f69603k = sharedPreferences;
        this.f69605m = new C20303d(context, sharedPreferences, str, c20163l);
        if (z14) {
            try {
                C20144g.m57923a(AbstractC20339l.f69615f, "SFMC New Installation or Encryption Change detected. Resetting the SDK database.", new Object[0]);
                c20315l.m58900b();
            } catch (Exception unused) {
                C20144g.m57937e(AbstractC20339l.f69615f, "Failed to reset the SDK database.", new Object[0]);
            }
        }
        if (this.f69604l.m58899a()) {
            this.f69602j.mo58655a();
            this.f69603k.edit().clear().apply();
        }
    }

    /* renamed from: g */
    private void m58970g() throws Exception {
        File fileM58979f = m58979f();
        if (fileM58979f.exists() && fileM58979f.isDirectory()) {
            C20349e.m59048a(fileM58979f);
        }
        m58971r();
        this.f69604l.m58900b();
    }

    /* renamed from: r */
    private void m58971r() throws Exception {
        mo58976c().mo58655a();
        mo58978e().edit().clear().apply();
        m58969a(this.f69623e);
    }

    @Override // com.salesforce.marketingcloud.storage.AbstractC20339l
    /* renamed from: a */
    public final Context mo58972a() {
        return this.f69622d;
    }

    @Override // com.salesforce.marketingcloud.storage.AbstractC20339l
    /* renamed from: b */
    public Crypto mo58975b() {
        return this.f69623e;
    }

    @Override // com.salesforce.marketingcloud.storage.AbstractC20339l
    /* renamed from: c */
    public InterfaceC20301b mo58976c() {
        return this.f69602j;
    }

    @Override // com.salesforce.marketingcloud.storage.AbstractC20339l
    /* renamed from: d */
    public SQLiteOpenHelper mo58977d() {
        return this.f69604l;
    }

    @Override // com.salesforce.marketingcloud.storage.AbstractC20339l
    /* renamed from: e */
    public SharedPreferences mo58978e() {
        return this.f69603k;
    }

    /* renamed from: f */
    public File m58979f() {
        return new File(this.f69622d.getCacheDir(), String.format(Locale.ENGLISH, f69601w, this.f69621c));
    }

    /* renamed from: h */
    public InterfaceC20300a m58980h() {
        if (this.f69606n == null) {
            this.f69606n = new C20304a(this.f69604l.getWritableDatabase());
        }
        return this.f69606n;
    }

    /* renamed from: i */
    public InterfaceC20302c m58981i() {
        if (this.f69614v == null) {
            this.f69614v = new C20308e(this.f69604l.getWritableDatabase());
        }
        return this.f69614v;
    }

    /* renamed from: j */
    public C20303d m58982j() {
        return this.f69605m;
    }

    /* renamed from: k */
    public InterfaceC20330e m58983k() {
        if (this.f69612t == null) {
            this.f69612t = new C20309f(this.f69604l.getWritableDatabase());
        }
        return this.f69612t;
    }

    /* renamed from: l */
    public InterfaceC20333f m58984l() {
        if (this.f69611s == null) {
            this.f69611s = new C20310g(this.f69604l.getWritableDatabase());
        }
        return this.f69611s;
    }

    /* renamed from: m */
    public InterfaceC20334g m58985m() {
        if (this.f69610r == null) {
            this.f69610r = new C20311h(this.f69604l.getWritableDatabase());
        }
        return this.f69610r;
    }

    /* renamed from: n */
    public InterfaceC20336i m58986n() {
        if (this.f69607o == null) {
            this.f69607o = new C20312i(this.f69604l.getWritableDatabase());
        }
        return this.f69607o;
    }

    /* renamed from: o */
    public InterfaceC20337j m58987o() {
        if (this.f69608p == null) {
            this.f69608p = new C20313j(this.f69604l.getWritableDatabase());
        }
        return this.f69608p;
    }

    /* renamed from: p */
    public InterfaceC20338k m58988p() {
        if (this.f69609q == null) {
            this.f69609q = new C20314k(this.f69604l.getWritableDatabase());
        }
        return this.f69609q;
    }

    /* renamed from: q */
    public InterfaceC20340m m58989q() {
        if (this.f69613u == null) {
            this.f69613u = new C20316m(this.f69604l.getWritableDatabase());
        }
        return this.f69613u;
    }

    /* renamed from: s */
    public final void m58990s() {
        this.f69604l.close();
    }

    /* renamed from: a */
    public final void m58973a(InitializationStatus.C20051a c20051a) {
        if (!mo58974a(this.f69603k)) {
            boolean zContains = this.f69603k.contains("create_date");
            c20051a.m57519a(zContains);
            if (zContains) {
                try {
                    m58970g();
                } catch (Exception e14) {
                    c20051a.m57518a(e14);
                    c20051a.m57525f(true);
                    C20144g.m57928b(AbstractC20339l.f69615f, e14, "Failed to recover from encryption change.", new Object[0]);
                    return;
                }
            }
        }
        try {
            try {
                this.f69604l.m58901c();
            } catch (Exception e15) {
                c20051a.m57518a(e15);
                c20051a.m57525f(true);
                C20144g.m57928b(AbstractC20339l.f69615f, e15, "Failed to recover from data reset.", new Object[0]);
            }
        } catch (C20331a unused) {
            m58971r();
        } catch (IllegalStateException e16) {
            c20051a.m57518a(e16);
            c20051a.m57525f(true);
            C20144g.m57928b(AbstractC20339l.f69615f, e16, "Could not create the necessary database table(s).", new Object[0]);
        }
    }

    /* renamed from: a */
    private void m58969a(Crypto crypto) throws Exception {
        this.f69603k.edit().putString("create_date", crypto.encString(String.valueOf(System.currentTimeMillis()))).apply();
    }

    @Override // com.salesforce.marketingcloud.storage.AbstractC20339l
    /* renamed from: a */
    public boolean mo58974a(SharedPreferences sharedPreferences) {
        String string = sharedPreferences.getString("create_date", null);
        if (string != null) {
            try {
                this.f69623e.decString(string);
                return true;
            } catch (Exception e14) {
                C20144g.m57928b(AbstractC20339l.f69615f, e14, "Failed to verify existing encryption key", new Object[0]);
            }
        }
        return false;
    }
}
