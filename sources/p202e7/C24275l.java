package p202e7;

import androidx.media3.common.C4165a;
import androidx.media3.common.util.C4176a;
import androidx.media3.common.util.C4212y;
import java.util.Collections;
import java.util.List;
import p037b6.InterfaceC6086n0;
import p037b6.InterfaceC6095s;
import p202e7.InterfaceC24270i0;

/* compiled from: DvbSubtitleReader.java */
/* renamed from: e7.l */
/* loaded from: classes12.dex */
public final class C24275l implements InterfaceC24276m {

    /* renamed from: a */
    public final List<InterfaceC24270i0.a> f85951a;

    /* renamed from: b */
    public final InterfaceC6086n0[] f85952b;

    /* renamed from: c */
    public boolean f85953c;

    /* renamed from: d */
    public int f85954d;

    /* renamed from: e */
    public int f85955e;

    /* renamed from: f */
    public long f85956f = -9223372036854775807L;

    public C24275l(List<InterfaceC24270i0.a> list) {
        this.f85951a = list;
        this.f85952b = new InterfaceC6086n0[list.size()];
    }

    @Override // p202e7.InterfaceC24276m
    /* renamed from: a */
    public void mo71527a(C4212y c4212y) {
        if (this.f85953c) {
            if (this.f85954d != 2 || m71623f(c4212y, 32)) {
                if (this.f85954d != 1 || m71623f(c4212y, 0)) {
                    int iM19409f = c4212y.m19409f();
                    int iM19404a = c4212y.m19404a();
                    for (InterfaceC6086n0 interfaceC6086n0 : this.f85952b) {
                        c4212y.m19401U(iM19409f);
                        interfaceC6086n0.m27025b(c4212y, iM19404a);
                    }
                    this.f85955e += iM19404a;
                }
            }
        }
    }

    @Override // p202e7.InterfaceC24276m
    /* renamed from: b */
    public void mo71528b() {
        this.f85953c = false;
        this.f85956f = -9223372036854775807L;
    }

    @Override // p202e7.InterfaceC24276m
    /* renamed from: c */
    public void mo71529c(InterfaceC6095s interfaceC6095s, InterfaceC24270i0.d dVar) {
        for (int i14 = 0; i14 < this.f85952b.length; i14++) {
            InterfaceC24270i0.a aVar = this.f85951a.get(i14);
            dVar.m71603a();
            InterfaceC6086n0 interfaceC6086n0Mo21255m = interfaceC6095s.mo21255m(dVar.m71605c(), 3);
            interfaceC6086n0Mo21255m.mo21330f(new C4165a.b().m18919W(dVar.m71604b()).m18931i0("application/dvbsubs").m18920X(Collections.singletonList(aVar.f85920c)).m18922Z(aVar.f85918a).m18904H());
            this.f85952b[i14] = interfaceC6086n0Mo21255m;
        }
    }

    @Override // p202e7.InterfaceC24276m
    /* renamed from: d */
    public void mo71530d(long j14, int i14) {
        if ((i14 & 4) == 0) {
            return;
        }
        this.f85953c = true;
        this.f85956f = j14;
        this.f85955e = 0;
        this.f85954d = 2;
    }

    @Override // p202e7.InterfaceC24276m
    /* renamed from: e */
    public void mo71531e(boolean z14) {
        if (this.f85953c) {
            C4176a.m19076g(this.f85956f != -9223372036854775807L);
            for (InterfaceC6086n0 interfaceC6086n0 : this.f85952b) {
                interfaceC6086n0.mo21329e(this.f85956f, 1, this.f85955e, 0, null);
            }
            this.f85953c = false;
        }
    }

    /* renamed from: f */
    public final boolean m71623f(C4212y c4212y, int i14) {
        if (c4212y.m19404a() == 0) {
            return false;
        }
        if (c4212y.m19388H() != i14) {
            this.f85953c = false;
        }
        this.f85954d--;
        return this.f85953c;
    }
}
