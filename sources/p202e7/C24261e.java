package p202e7;

import androidx.media3.common.util.C4212y;
import java.io.IOException;
import okhttp3.internal.http2.Http2;
import p037b6.C6063c;
import p037b6.C6076i0;
import p037b6.InterfaceC6078j0;
import p037b6.InterfaceC6091q;
import p037b6.InterfaceC6093r;
import p037b6.InterfaceC6095s;
import p037b6.InterfaceC6098v;
import p202e7.InterfaceC24270i0;

/* compiled from: Ac4Extractor.java */
/* renamed from: e7.e */
/* loaded from: classes12.dex */
public final class C24261e implements InterfaceC6091q {

    /* renamed from: d */
    public static final InterfaceC6098v f85822d = new InterfaceC6098v() { // from class: e7.d
        @Override // p037b6.InterfaceC6098v
        /* renamed from: d */
        public final InterfaceC6091q[] mo27002d() {
            return C24261e.m71540c();
        }
    };

    /* renamed from: a */
    public final C24263f f85823a = new C24263f();

    /* renamed from: b */
    public final C4212y f85824b = new C4212y(Http2.INITIAL_MAX_FRAME_SIZE);

    /* renamed from: c */
    public boolean f85825c;

    /* renamed from: c */
    public static /* synthetic */ InterfaceC6091q[] m71540c() {
        return new InterfaceC6091q[]{new C24261e()};
    }

    @Override // p037b6.InterfaceC6091q
    /* renamed from: a */
    public void mo21118a(long j14, long j15) {
        this.f85825c = false;
        this.f85823a.mo71528b();
    }

    @Override // p037b6.InterfaceC6091q
    /* renamed from: b */
    public void mo21119b(InterfaceC6095s interfaceC6095s) {
        this.f85823a.mo71529c(interfaceC6095s, new InterfaceC24270i0.d(0, 1));
        interfaceC6095s.mo21254k();
        interfaceC6095s.mo21244a(new InterfaceC6078j0.b(-9223372036854775807L));
    }

    @Override // p037b6.InterfaceC6091q
    /* renamed from: e */
    public int mo21120e(InterfaceC6093r interfaceC6093r, C6076i0 c6076i0) throws IOException {
        int i14 = interfaceC6093r.read(this.f85824b.m19408e(), 0, Http2.INITIAL_MAX_FRAME_SIZE);
        if (i14 == -1) {
            return -1;
        }
        this.f85824b.m19401U(0);
        this.f85824b.m19400T(i14);
        if (!this.f85825c) {
            this.f85823a.mo71530d(0L, 4);
            this.f85825c = true;
        }
        this.f85823a.mo71527a(this.f85824b);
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
            interfaceC6093r.mo26883h(c4212y.m19408e(), 0, 7);
            c4212y.m19401U(0);
            int iM19394N = c4212y.m19394N();
            if (iM19394N == 44096 || iM19394N == 44097) {
                i15++;
                if (i15 >= 4) {
                    return true;
                }
                int iM26906e = C6063c.m26906e(c4212y.m19408e(), iM19394N);
                if (iM26906e == -1) {
                    return false;
                }
                interfaceC6093r.mo26887l(iM26906e - 7);
            } else {
                interfaceC6093r.mo26885j();
                i16++;
                if (i16 - i14 >= 8192) {
                    return false;
                }
                interfaceC6093r.mo26887l(i16);
                i15 = 0;
            }
        }
    }

    @Override // p037b6.InterfaceC6091q
    public void release() {
    }
}
