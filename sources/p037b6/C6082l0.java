package p037b6;

import androidx.media3.common.C4165a;
import androidx.media3.common.util.C4176a;
import androidx.media3.common.util.C4212y;
import java.io.IOException;

/* compiled from: SingleSampleExtractor.java */
/* renamed from: b6.l0 */
/* loaded from: classes12.dex */
public final class C6082l0 implements InterfaceC6091q {

    /* renamed from: a */
    public final int f31851a;

    /* renamed from: b */
    public final int f31852b;

    /* renamed from: c */
    public final String f31853c;

    /* renamed from: d */
    public int f31854d;

    /* renamed from: e */
    public int f31855e;

    /* renamed from: f */
    public InterfaceC6095s f31856f;

    /* renamed from: g */
    public InterfaceC6086n0 f31857g;

    public C6082l0(int i14, int i15, String str) {
        this.f31851a = i14;
        this.f31852b = i15;
        this.f31853c = str;
    }

    @Override // p037b6.InterfaceC6091q
    /* renamed from: a */
    public void mo21118a(long j14, long j15) {
        if (j14 == 0 || this.f31855e == 1) {
            this.f31855e = 1;
            this.f31854d = 0;
        }
    }

    @Override // p037b6.InterfaceC6091q
    /* renamed from: b */
    public void mo21119b(InterfaceC6095s interfaceC6095s) {
        this.f31856f = interfaceC6095s;
        m27009c(this.f31853c);
    }

    /* renamed from: c */
    public final void m27009c(String str) {
        InterfaceC6086n0 interfaceC6086n0Mo21255m = this.f31856f.mo21255m(1024, 4);
        this.f31857g = interfaceC6086n0Mo21255m;
        interfaceC6086n0Mo21255m.mo21330f(new C4165a.b().m18931i0(str).m18904H());
        this.f31856f.mo21254k();
        this.f31856f.mo21244a(new C6084m0(-9223372036854775807L));
        this.f31855e = 1;
    }

    @Override // p037b6.InterfaceC6091q
    /* renamed from: e */
    public int mo21120e(InterfaceC6093r interfaceC6093r, C6076i0 c6076i0) throws IOException {
        int i14 = this.f31855e;
        if (i14 == 1) {
            m27010f(interfaceC6093r);
            return 0;
        }
        if (i14 == 2) {
            return -1;
        }
        throw new IllegalStateException();
    }

    /* renamed from: f */
    public final void m27010f(InterfaceC6093r interfaceC6093r) throws IOException {
        int iM27026d = ((InterfaceC6086n0) C4176a.m19074e(this.f31857g)).m27026d(interfaceC6093r, 1024, true);
        if (iM27026d != -1) {
            this.f31854d += iM27026d;
            return;
        }
        this.f31855e = 2;
        this.f31857g.mo21329e(0L, 1, this.f31854d, 0, null);
        this.f31854d = 0;
    }

    @Override // p037b6.InterfaceC6091q
    /* renamed from: g */
    public boolean mo21121g(InterfaceC6093r interfaceC6093r) throws IOException {
        C4176a.m19076g((this.f31851a == -1 || this.f31852b == -1) ? false : true);
        C4212y c4212y = new C4212y(this.f31852b);
        interfaceC6093r.mo26883h(c4212y.m19408e(), 0, this.f31852b);
        return c4212y.m19394N() == this.f31851a;
    }

    @Override // p037b6.InterfaceC6091q
    public void release() {
    }
}
