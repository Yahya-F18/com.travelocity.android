package p202e7;

import androidx.media3.common.C4165a;
import androidx.media3.common.util.C4176a;
import androidx.media3.common.util.C4185e0;
import androidx.media3.common.util.C4197k0;
import androidx.media3.common.util.C4212y;
import p037b6.InterfaceC6086n0;
import p037b6.InterfaceC6095s;
import p202e7.InterfaceC24270i0;

/* compiled from: PassthroughSectionPayloadReader.java */
/* renamed from: e7.v */
/* loaded from: classes12.dex */
public final class C24285v implements InterfaceC24256b0 {

    /* renamed from: a */
    public C4165a f86128a;

    /* renamed from: b */
    public C4185e0 f86129b;

    /* renamed from: c */
    public InterfaceC6086n0 f86130c;

    public C24285v(String str) {
        this.f86128a = new C4165a.b().m18931i0(str).m18904H();
    }

    @Override // p202e7.InterfaceC24256b0
    /* renamed from: a */
    public void mo71525a(C4212y c4212y) {
        m71684b();
        long jM19136e = this.f86129b.m19136e();
        long jM19137f = this.f86129b.m19137f();
        if (jM19136e == -9223372036854775807L || jM19137f == -9223372036854775807L) {
            return;
        }
        C4165a c4165a = this.f86128a;
        if (jM19137f != c4165a.f22780p) {
            C4165a c4165aM18904H = c4165a.m18866a().m18935m0(jM19137f).m18904H();
            this.f86128a = c4165aM18904H;
            this.f86130c.mo21330f(c4165aM18904H);
        }
        int iM19404a = c4212y.m19404a();
        this.f86130c.m27025b(c4212y, iM19404a);
        this.f86130c.mo21329e(jM19136e, 1, iM19404a, 0, null);
    }

    /* renamed from: b */
    public final void m71684b() {
        C4176a.m19078i(this.f86129b);
        C4197k0.m19260i(this.f86130c);
    }

    @Override // p202e7.InterfaceC24256b0
    /* renamed from: c */
    public void mo71526c(C4185e0 c4185e0, InterfaceC6095s interfaceC6095s, InterfaceC24270i0.d dVar) {
        this.f86129b = c4185e0;
        dVar.m71603a();
        InterfaceC6086n0 interfaceC6086n0Mo21255m = interfaceC6095s.mo21255m(dVar.m71605c(), 5);
        this.f86130c = interfaceC6086n0Mo21255m;
        interfaceC6086n0Mo21255m.mo21330f(this.f86128a);
    }
}
