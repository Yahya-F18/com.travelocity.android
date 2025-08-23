package com.quantummetric.instrument.internal;

import androidx.annotation.NonNull;
import java.io.Serializable;
import javax.crypto.Cipher;

/* renamed from: com.quantummetric.instrument.internal.du */
/* loaded from: classes11.dex */
public final class C20009du implements Serializable {

    /* renamed from: a */
    String f67699a;

    /* renamed from: e */
    long f67703e;

    /* renamed from: f */
    private int f67704f;

    /* renamed from: g */
    private int f67705g;

    /* renamed from: h */
    private int f67706h;

    /* renamed from: i */
    private long f67707i;

    /* renamed from: j */
    private long f67708j;

    /* renamed from: k */
    private final C20007ds f67709k;

    /* renamed from: l */
    private final C20006dr f67710l;

    /* renamed from: b */
    String f67700b = "";

    /* renamed from: c */
    public String f67701c = C19998dj.f67551a;

    /* renamed from: d */
    public String f67702d = C19998dj.f67552b;

    /* renamed from: m */
    private transient Cipher f67711m = C19995dg.m56899d();

    public C20009du(String str, long j14, C20007ds c20007ds, C20006dr c20006dr) {
        this.f67699a = str;
        this.f67703e = j14;
        this.f67709k = c20007ds;
        this.f67710l = c20006dr;
    }

    /* renamed from: a */
    public final String m57111a() {
        return this.f67699a;
    }

    /* renamed from: b */
    public final String m57113b() {
        return this.f67700b;
    }

    /* renamed from: c */
    public final long m57114c() {
        return this.f67703e;
    }

    /* renamed from: d */
    public final C20006dr m57115d() {
        return this.f67710l;
    }

    /* renamed from: e */
    public final C20007ds m57116e() {
        return this.f67709k;
    }

    /* renamed from: f */
    public final Cipher m57117f() {
        return this.f67711m;
    }

    /* renamed from: g */
    public final void m57118g() {
        if (!this.f67709k.isEmpty()) {
            this.f67709k.clear();
        }
        if (this.f67710l.isEmpty()) {
            return;
        }
        this.f67710l.clear();
    }

    @NonNull
    public final String toString() {
        return "{" + this.f67699a + "', id='" + this.f67700b + "', s=" + this.f67703e + ", e=" + this.f67709k.size() + ", oob=" + this.f67710l.size() + '}';
    }

    /* renamed from: a */
    public final void m57112a(C20006dr c20006dr, InterfaceC19972cl interfaceC19972cl, boolean z14, int i14) {
        long j14;
        int i15;
        if (z14) {
            i15 = this.f67704f;
            j14 = this.f67707i;
            this.f67704f = i15 + 1;
            this.f67707i = i14 + j14;
        } else {
            int i16 = this.f67705g;
            j14 = this.f67708j;
            int i17 = this.f67706h;
            this.f67706h = i17 + 1;
            c20006dr.put("P", Integer.valueOf(i17));
            if (interfaceC19972cl instanceof C20007ds) {
                C20007ds c20007ds = (C20007ds) interfaceC19972cl;
                this.f67705g += c20007ds.size();
                if (!c20007ds.isEmpty()) {
                    c20007ds.get(0).put("SN", Integer.valueOf(i16));
                }
            }
            this.f67708j += i14;
            i15 = i16;
        }
        c20006dr.put("S", Long.valueOf(j14));
        c20006dr.put("N", Integer.valueOf(i15));
    }
}
