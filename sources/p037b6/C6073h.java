package p037b6;

import p037b6.InterfaceC6078j0;

/* compiled from: ConstantBitrateSeekMap.java */
/* renamed from: b6.h */
/* loaded from: classes12.dex */
public class C6073h implements InterfaceC6078j0 {

    /* renamed from: a */
    public final long f31807a;

    /* renamed from: b */
    public final long f31808b;

    /* renamed from: c */
    public final int f31809c;

    /* renamed from: d */
    public final long f31810d;

    /* renamed from: e */
    public final int f31811e;

    /* renamed from: f */
    public final long f31812f;

    /* renamed from: g */
    public final boolean f31813g;

    public C6073h(long j14, long j15, int i14, int i15, boolean z14) {
        this.f31807a = j14;
        this.f31808b = j15;
        this.f31809c = i15 == -1 ? 1 : i15;
        this.f31811e = i14;
        this.f31813g = z14;
        if (j14 == -1) {
            this.f31810d = -1L;
            this.f31812f = -9223372036854775807L;
        } else {
            this.f31810d = j14 - j15;
            this.f31812f = m26973d(j14, j15, i14);
        }
    }

    /* renamed from: d */
    public static long m26973d(long j14, long j15, int i14) {
        return (Math.max(0L, j14 - j15) * 8000000) / i14;
    }

    /* renamed from: a */
    public final long m26974a(long j14) {
        int i14 = this.f31809c;
        long jMin = (((j14 * this.f31811e) / 8000000) / i14) * i14;
        long j15 = this.f31810d;
        if (j15 != -1) {
            jMin = Math.min(jMin, j15 - i14);
        }
        return this.f31808b + Math.max(jMin, 0L);
    }

    /* renamed from: b */
    public long m26975b(long j14) {
        return m26973d(j14, this.f31808b, this.f31811e);
    }

    @Override // p037b6.InterfaceC6078j0
    /* renamed from: c */
    public InterfaceC6078j0.a mo26900c(long j14) {
        if (this.f31810d == -1 && !this.f31813g) {
            return new InterfaceC6078j0.a(new C6080k0(0L, this.f31808b));
        }
        long jM26974a = m26974a(j14);
        long jM26975b = m26975b(jM26974a);
        C6080k0 c6080k0 = new C6080k0(jM26975b, jM26974a);
        if (this.f31810d != -1 && jM26975b < j14) {
            int i14 = this.f31809c;
            if (i14 + jM26974a < this.f31807a) {
                long j15 = jM26974a + i14;
                return new InterfaceC6078j0.a(c6080k0, new C6080k0(m26975b(j15), j15));
            }
        }
        return new InterfaceC6078j0.a(c6080k0);
    }

    @Override // p037b6.InterfaceC6078j0
    /* renamed from: f */
    public boolean mo26901f() {
        return this.f31810d != -1 || this.f31813g;
    }

    @Override // p037b6.InterfaceC6078j0
    /* renamed from: j */
    public long mo21257j() {
        return this.f31812f;
    }
}
