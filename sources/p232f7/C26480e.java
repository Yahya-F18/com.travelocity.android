package p232f7;

import androidx.media3.common.util.C4197k0;
import p037b6.C6080k0;
import p037b6.InterfaceC6078j0;

/* compiled from: WavSeekMap.java */
/* renamed from: f7.e */
/* loaded from: classes12.dex */
public final class C26480e implements InterfaceC6078j0 {

    /* renamed from: a */
    public final C26478c f96642a;

    /* renamed from: b */
    public final int f96643b;

    /* renamed from: c */
    public final long f96644c;

    /* renamed from: d */
    public final long f96645d;

    /* renamed from: e */
    public final long f96646e;

    public C26480e(C26478c c26478c, int i14, long j14, long j15) {
        this.f96642a = c26478c;
        this.f96643b = i14;
        this.f96644c = j14;
        long j16 = (j15 - j14) / c26478c.f96637e;
        this.f96645d = j16;
        this.f96646e = m78720a(j16);
    }

    /* renamed from: a */
    public final long m78720a(long j14) {
        return C4197k0.m19247d1(j14 * this.f96643b, 1000000L, this.f96642a.f96635c);
    }

    @Override // p037b6.InterfaceC6078j0
    /* renamed from: c */
    public InterfaceC6078j0.a mo26900c(long j14) {
        long jM19284q = C4197k0.m19284q((this.f96642a.f96635c * j14) / (this.f96643b * 1000000), 0L, this.f96645d - 1);
        long j15 = this.f96644c + (this.f96642a.f96637e * jM19284q);
        long jM78720a = m78720a(jM19284q);
        C6080k0 c6080k0 = new C6080k0(jM78720a, j15);
        if (jM78720a >= j14 || jM19284q == this.f96645d - 1) {
            return new InterfaceC6078j0.a(c6080k0);
        }
        long j16 = jM19284q + 1;
        return new InterfaceC6078j0.a(c6080k0, new C6080k0(m78720a(j16), this.f96644c + (this.f96642a.f96637e * j16)));
    }

    @Override // p037b6.InterfaceC6078j0
    /* renamed from: f */
    public boolean mo26901f() {
        return true;
    }

    @Override // p037b6.InterfaceC6078j0
    /* renamed from: j */
    public long mo21257j() {
        return this.f96646e;
    }
}
