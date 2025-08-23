package ej0;

import fj0.C27340a;

/* compiled from: DD128bTraceId.java */
/* renamed from: ej0.i */
/* loaded from: classes17.dex */
public class C24938i extends AbstractC24941l {

    /* renamed from: g */
    public static final C24938i f89667g = new C24938i(0, 0, "00000000000000000000000000000000");

    /* renamed from: c */
    public final long f89668c;

    /* renamed from: d */
    public final long f89669d;

    /* renamed from: e */
    public String f89670e;

    /* renamed from: f */
    public String f89671f;

    public C24938i(long j14, long j15, String str) {
        this.f89668c = j14;
        this.f89669d = j15;
        this.f89670e = str;
    }

    /* renamed from: e */
    public static C24938i m74056e(long j14, long j15) {
        return new C24938i(j14, j15, null);
    }

    @Override // ej0.AbstractC24941l
    /* renamed from: b */
    public String mo74057b() {
        String str = this.f89670e;
        if (str != null) {
            return str;
        }
        String strM81264f = C27340a.m81264f(this.f89668c, this.f89669d, 32);
        this.f89670e = strM81264f;
        return strM81264f;
    }

    @Override // ej0.AbstractC24941l
    /* renamed from: c */
    public long mo74058c() {
        return this.f89668c;
    }

    @Override // ej0.AbstractC24941l
    /* renamed from: d */
    public long mo74059d() {
        return this.f89669d;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C24938i)) {
            return false;
        }
        C24938i c24938i = (C24938i) obj;
        return this.f89668c == c24938i.f89668c && this.f89669d == c24938i.f89669d;
    }

    public int hashCode() {
        long j14 = this.f89668c;
        long j15 = j14 ^ (j14 >>> 32);
        long j16 = this.f89669d;
        return (int) ((j15 ^ j16) ^ (j16 >>> 32));
    }

    public String toString() {
        String str = this.f89671f;
        if (str != null) {
            return str;
        }
        String unsignedString = Long.toUnsignedString(this.f89669d);
        this.f89671f = unsignedString;
        return unsignedString;
    }
}
