package p037b6;

import androidx.media3.common.util.C4176a;
import java.io.IOException;
import p037b6.InterfaceC6086n0;

/* compiled from: TrueHdSampleRechunker.java */
/* renamed from: b6.o0 */
/* loaded from: classes12.dex */
public final class C6088o0 {

    /* renamed from: a */
    public final byte[] f31882a = new byte[10];

    /* renamed from: b */
    public boolean f31883b;

    /* renamed from: c */
    public int f31884c;

    /* renamed from: d */
    public long f31885d;

    /* renamed from: e */
    public int f31886e;

    /* renamed from: f */
    public int f31887f;

    /* renamed from: g */
    public int f31888g;

    /* renamed from: a */
    public void m27027a(InterfaceC6086n0 interfaceC6086n0, InterfaceC6086n0.a aVar) {
        if (this.f31884c > 0) {
            interfaceC6086n0.mo21329e(this.f31885d, this.f31886e, this.f31887f, this.f31888g, aVar);
            this.f31884c = 0;
        }
    }

    /* renamed from: b */
    public void m27028b() {
        this.f31883b = false;
        this.f31884c = 0;
    }

    /* renamed from: c */
    public void m27029c(InterfaceC6086n0 interfaceC6086n0, long j14, int i14, int i15, int i16, InterfaceC6086n0.a aVar) {
        C4176a.m19077h(this.f31888g <= i15 + i16, "TrueHD chunk samples must be contiguous in the sample queue.");
        if (this.f31883b) {
            int i17 = this.f31884c;
            int i18 = i17 + 1;
            this.f31884c = i18;
            if (i17 == 0) {
                this.f31885d = j14;
                this.f31886e = i14;
                this.f31887f = 0;
            }
            this.f31887f += i15;
            this.f31888g = i16;
            if (i18 >= 16) {
                m27027a(interfaceC6086n0, aVar);
            }
        }
    }

    /* renamed from: d */
    public void m27030d(InterfaceC6093r interfaceC6093r) throws IOException {
        if (this.f31883b) {
            return;
        }
        interfaceC6093r.mo26883h(this.f31882a, 0, 10);
        interfaceC6093r.mo26885j();
        if (C6061b.m26899j(this.f31882a) == 0) {
            return;
        }
        this.f31883b = true;
    }
}
