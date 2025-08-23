package p202e7;

import androidx.media3.common.util.C4212y;
import java.io.IOException;
import p037b6.C6061b;
import p037b6.C6076i0;
import p037b6.InterfaceC6078j0;
import p037b6.InterfaceC6091q;
import p037b6.InterfaceC6093r;
import p037b6.InterfaceC6095s;
import p037b6.InterfaceC6098v;
import p202e7.InterfaceC24270i0;

/* compiled from: Ac3Extractor.java */
/* renamed from: e7.b */
/* loaded from: classes12.dex */
public final class C24255b implements InterfaceC6091q {

    /* renamed from: d */
    public static final InterfaceC6098v f85797d = new InterfaceC6098v() { // from class: e7.a
        @Override // p037b6.InterfaceC6098v
        /* renamed from: d */
        public final InterfaceC6091q[] mo27002d() {
            return C24255b.m71524c();
        }
    };

    /* renamed from: a */
    public final C24257c f85798a = new C24257c();

    /* renamed from: b */
    public final C4212y f85799b = new C4212y(2786);

    /* renamed from: c */
    public boolean f85800c;

    /* renamed from: c */
    public static /* synthetic */ InterfaceC6091q[] m71524c() {
        return new InterfaceC6091q[]{new C24255b()};
    }

    @Override // p037b6.InterfaceC6091q
    /* renamed from: a */
    public void mo21118a(long j14, long j15) {
        this.f85800c = false;
        this.f85798a.mo71528b();
    }

    @Override // p037b6.InterfaceC6091q
    /* renamed from: b */
    public void mo21119b(InterfaceC6095s interfaceC6095s) {
        this.f85798a.mo71529c(interfaceC6095s, new InterfaceC24270i0.d(0, 1));
        interfaceC6095s.mo21254k();
        interfaceC6095s.mo21244a(new InterfaceC6078j0.b(-9223372036854775807L));
    }

    @Override // p037b6.InterfaceC6091q
    /* renamed from: e */
    public int mo21120e(InterfaceC6093r interfaceC6093r, C6076i0 c6076i0) throws IOException {
        int i14 = interfaceC6093r.read(this.f85799b.m19408e(), 0, 2786);
        if (i14 == -1) {
            return -1;
        }
        this.f85799b.m19401U(0);
        this.f85799b.m19400T(i14);
        if (!this.f85800c) {
            this.f85798a.mo71530d(0L, 4);
            this.f85800c = true;
        }
        this.f85798a.mo71527a(this.f85799b);
        return 0;
    }

    @Override // p037b6.InterfaceC6091q
    /* renamed from: g */
    public boolean mo21121g(InterfaceC6093r interfaceC6093r) throws IOException {
        C4212y c4212y = new C4212y(10);
        int i14 = 0;
        while (true) {
            interfaceC6093r.mo26883h(c4212y.m19408e(), 0, 10);
            c4212y.m19401U(0);
            if (c4212y.m19391K() != 4801587) {
                break;
            }
            c4212y.m19402V(3);
            int iM19387G = c4212y.m19387G();
            i14 += iM19387G + 10;
            interfaceC6093r.mo26887l(iM19387G);
        }
        interfaceC6093r.mo26885j();
        interfaceC6093r.mo26887l(i14);
        int i15 = 0;
        int i16 = i14;
        while (true) {
            interfaceC6093r.mo26883h(c4212y.m19408e(), 0, 6);
            c4212y.m19401U(0);
            if (c4212y.m19394N() != 2935) {
                interfaceC6093r.mo26885j();
                i16++;
                if (i16 - i14 >= 8192) {
                    return false;
                }
                interfaceC6093r.mo26887l(i16);
                i15 = 0;
            } else {
                i15++;
                if (i15 >= 4) {
                    return true;
                }
                int iM26896g = C6061b.m26896g(c4212y.m19408e());
                if (iM26896g == -1) {
                    return false;
                }
                interfaceC6093r.mo26887l(iM26896g - 6);
            }
        }
    }

    @Override // p037b6.InterfaceC6091q
    public void release() {
    }
}
