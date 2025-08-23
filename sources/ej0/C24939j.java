package ej0;

import fj0.C27340a;

/* compiled from: DD64bTraceId.java */
/* renamed from: ej0.j */
/* loaded from: classes17.dex */
public class C24939j extends AbstractC24941l {

    /* renamed from: f */
    public static final C24939j f89672f = new C24939j(-1, "18446744073709551615");

    /* renamed from: c */
    public final long f89673c;

    /* renamed from: d */
    public String f89674d;

    /* renamed from: e */
    public String f89675e;

    public C24939j(long j14, String str) {
        this.f89673c = j14;
        this.f89674d = str;
    }

    /* renamed from: e */
    public static C24939j m74060e(long j14, String str) {
        AbstractC24941l abstractC24941l;
        return (j14 != 0 || (abstractC24941l = AbstractC24941l.f89676a) == null) ? j14 == -1 ? f89672f : new C24939j(j14, str) : (C24939j) abstractC24941l;
    }

    /* renamed from: f */
    public static C24939j m74061f(long j14) {
        return m74060e(j14, null);
    }

    @Override // ej0.AbstractC24941l
    /* renamed from: b */
    public String mo74057b() {
        String str = this.f89675e;
        if (str != null) {
            return str;
        }
        String strM81263e = C27340a.m81263e(this.f89673c, 32);
        this.f89675e = strM81263e;
        return strM81263e;
    }

    @Override // ej0.AbstractC24941l
    /* renamed from: c */
    public long mo74058c() {
        return 0L;
    }

    @Override // ej0.AbstractC24941l
    /* renamed from: d */
    public long mo74059d() {
        return this.f89673c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C24939j) && this.f89673c == ((C24939j) obj).f89673c;
    }

    public int hashCode() {
        long j14 = this.f89673c;
        return (int) (j14 ^ (j14 >>> 32));
    }

    public String toString() {
        String str = this.f89674d;
        if (str != null) {
            return str;
        }
        String unsignedString = Long.toUnsignedString(this.f89673c);
        this.f89674d = unsignedString;
        return unsignedString;
    }
}
