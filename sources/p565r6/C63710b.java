package p565r6;

import androidx.media3.common.util.C4197k0;
import androidx.media3.common.util.C4204q;
import p037b6.C6080k0;
import p037b6.InterfaceC6078j0;

/* compiled from: IndexSeeker.java */
/* renamed from: r6.b */
/* loaded from: classes12.dex */
public final class C63710b implements InterfaceC63715g {

    /* renamed from: a */
    public final long f254148a;

    /* renamed from: b */
    public final C4204q f254149b;

    /* renamed from: c */
    public final C4204q f254150c;

    /* renamed from: d */
    public long f254151d;

    public C63710b(long j14, long j15, long j16) {
        this.f254151d = j14;
        this.f254148a = j16;
        C4204q c4204q = new C4204q();
        this.f254149b = c4204q;
        C4204q c4204q2 = new C4204q();
        this.f254150c = c4204q2;
        c4204q.m19348a(0L);
        c4204q2.m19348a(j15);
    }

    /* renamed from: a */
    public boolean m198292a(long j14) {
        C4204q c4204q = this.f254149b;
        return j14 - c4204q.m19349b(c4204q.m19350c() - 1) < 100000;
    }

    /* renamed from: b */
    public void m198293b(long j14, long j15) {
        if (m198292a(j14)) {
            return;
        }
        this.f254149b.m19348a(j14);
        this.f254150c.m19348a(j15);
    }

    @Override // p037b6.InterfaceC6078j0
    /* renamed from: c */
    public InterfaceC6078j0.a mo26900c(long j14) {
        int iM19248e = C4197k0.m19248e(this.f254149b, j14, true, true);
        C6080k0 c6080k0 = new C6080k0(this.f254149b.m19349b(iM19248e), this.f254150c.m19349b(iM19248e));
        if (c6080k0.f31827a == j14 || iM19248e == this.f254149b.m19350c() - 1) {
            return new InterfaceC6078j0.a(c6080k0);
        }
        int i14 = iM19248e + 1;
        return new InterfaceC6078j0.a(c6080k0, new C6080k0(this.f254149b.m19349b(i14), this.f254150c.m19349b(i14)));
    }

    /* renamed from: d */
    public void m198294d(long j14) {
        this.f254151d = j14;
    }

    @Override // p037b6.InterfaceC6078j0
    /* renamed from: f */
    public boolean mo26901f() {
        return true;
    }

    @Override // p565r6.InterfaceC63715g
    /* renamed from: h */
    public long mo198290h() {
        return this.f254148a;
    }

    @Override // p565r6.InterfaceC63715g
    /* renamed from: i */
    public long mo198291i(long j14) {
        return this.f254149b.m19349b(C4197k0.m19248e(this.f254150c, j14, true, true));
    }

    @Override // p037b6.InterfaceC6078j0
    /* renamed from: j */
    public long mo21257j() {
        return this.f254151d;
    }
}
