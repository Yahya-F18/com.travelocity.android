package p202e7;

import androidx.media3.common.C4165a;
import androidx.media3.common.util.C4176a;
import androidx.media3.common.util.C4203p;
import androidx.media3.common.util.C4212y;
import p037b6.InterfaceC6086n0;
import p037b6.InterfaceC6095s;
import p202e7.InterfaceC24270i0;

/* compiled from: Id3Reader.java */
/* renamed from: e7.r */
/* loaded from: classes12.dex */
public final class C24281r implements InterfaceC24276m {

    /* renamed from: b */
    public InterfaceC6086n0 f86083b;

    /* renamed from: c */
    public boolean f86084c;

    /* renamed from: e */
    public int f86086e;

    /* renamed from: f */
    public int f86087f;

    /* renamed from: a */
    public final C4212y f86082a = new C4212y(10);

    /* renamed from: d */
    public long f86085d = -9223372036854775807L;

    @Override // p202e7.InterfaceC24276m
    /* renamed from: a */
    public void mo71527a(C4212y c4212y) {
        C4176a.m19078i(this.f86083b);
        if (this.f86084c) {
            int iM19404a = c4212y.m19404a();
            int i14 = this.f86087f;
            if (i14 < 10) {
                int iMin = Math.min(iM19404a, 10 - i14);
                System.arraycopy(c4212y.m19408e(), c4212y.m19409f(), this.f86082a.m19408e(), this.f86087f, iMin);
                if (this.f86087f + iMin == 10) {
                    this.f86082a.m19401U(0);
                    if (73 != this.f86082a.m19388H() || 68 != this.f86082a.m19388H() || 51 != this.f86082a.m19388H()) {
                        C4203p.m19342h("Id3Reader", "Discarding invalid ID3 tag");
                        this.f86084c = false;
                        return;
                    } else {
                        this.f86082a.m19402V(3);
                        this.f86086e = this.f86082a.m19387G() + 10;
                    }
                }
            }
            int iMin2 = Math.min(iM19404a, this.f86086e - this.f86087f);
            this.f86083b.m27025b(c4212y, iMin2);
            this.f86087f += iMin2;
        }
    }

    @Override // p202e7.InterfaceC24276m
    /* renamed from: b */
    public void mo71528b() {
        this.f86084c = false;
        this.f86085d = -9223372036854775807L;
    }

    @Override // p202e7.InterfaceC24276m
    /* renamed from: c */
    public void mo71529c(InterfaceC6095s interfaceC6095s, InterfaceC24270i0.d dVar) {
        dVar.m71603a();
        InterfaceC6086n0 interfaceC6086n0Mo21255m = interfaceC6095s.mo21255m(dVar.m71605c(), 5);
        this.f86083b = interfaceC6086n0Mo21255m;
        interfaceC6086n0Mo21255m.mo21330f(new C4165a.b().m18919W(dVar.m71604b()).m18931i0("application/id3").m18904H());
    }

    @Override // p202e7.InterfaceC24276m
    /* renamed from: d */
    public void mo71530d(long j14, int i14) {
        if ((i14 & 4) == 0) {
            return;
        }
        this.f86084c = true;
        this.f86085d = j14;
        this.f86086e = 0;
        this.f86087f = 0;
    }

    @Override // p202e7.InterfaceC24276m
    /* renamed from: e */
    public void mo71531e(boolean z14) {
        int i14;
        C4176a.m19078i(this.f86083b);
        if (this.f86084c && (i14 = this.f86086e) != 0 && this.f86087f == i14) {
            C4176a.m19076g(this.f86085d != -9223372036854775807L);
            this.f86083b.mo21329e(this.f86085d, 1, this.f86086e, 0, null);
            this.f86084c = false;
        }
    }
}
