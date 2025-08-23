package p231f6;

import androidx.media3.common.Metadata;
import androidx.media3.common.util.C4176a;
import androidx.media3.common.util.C4197k0;
import androidx.media3.common.util.C4212y;
import java.io.IOException;
import p037b6.C6076i0;
import p037b6.C6099w;
import p037b6.C6100x;
import p037b6.C6101y;
import p037b6.C6102z;
import p037b6.InterfaceC6078j0;
import p037b6.InterfaceC6086n0;
import p037b6.InterfaceC6091q;
import p037b6.InterfaceC6093r;
import p037b6.InterfaceC6095s;
import p037b6.InterfaceC6098v;

/* compiled from: FlacExtractor.java */
/* renamed from: f6.d */
/* loaded from: classes12.dex */
public final class C26428d implements InterfaceC6091q {

    /* renamed from: o */
    public static final InterfaceC6098v f96351o = new InterfaceC6098v() { // from class: f6.c
        @Override // p037b6.InterfaceC6098v
        /* renamed from: d */
        public final InterfaceC6091q[] mo27002d() {
            return C26428d.m78609c();
        }
    };

    /* renamed from: a */
    public final byte[] f96352a;

    /* renamed from: b */
    public final C4212y f96353b;

    /* renamed from: c */
    public final boolean f96354c;

    /* renamed from: d */
    public final C6099w.a f96355d;

    /* renamed from: e */
    public InterfaceC6095s f96356e;

    /* renamed from: f */
    public InterfaceC6086n0 f96357f;

    /* renamed from: g */
    public int f96358g;

    /* renamed from: h */
    public Metadata f96359h;

    /* renamed from: i */
    public C6102z f96360i;

    /* renamed from: j */
    public int f96361j;

    /* renamed from: k */
    public int f96362k;

    /* renamed from: l */
    public C26426b f96363l;

    /* renamed from: m */
    public int f96364m;

    /* renamed from: n */
    public long f96365n;

    public C26428d() {
        this(0);
    }

    /* renamed from: c */
    public static /* synthetic */ InterfaceC6091q[] m78609c() {
        return new InterfaceC6091q[]{new C26428d()};
    }

    @Override // p037b6.InterfaceC6091q
    /* renamed from: a */
    public void mo21118a(long j14, long j15) {
        if (j14 == 0) {
            this.f96358g = 0;
        } else {
            C26426b c26426b = this.f96363l;
            if (c26426b != null) {
                c26426b.m26921h(j15);
            }
        }
        this.f96365n = j15 != 0 ? -1L : 0L;
        this.f96364m = 0;
        this.f96353b.m19397Q(0);
    }

    @Override // p037b6.InterfaceC6091q
    /* renamed from: b */
    public void mo21119b(InterfaceC6095s interfaceC6095s) {
        this.f96356e = interfaceC6095s;
        this.f96357f = interfaceC6095s.mo21255m(0, 1);
        interfaceC6095s.mo21254k();
    }

    @Override // p037b6.InterfaceC6091q
    /* renamed from: e */
    public int mo21120e(InterfaceC6093r interfaceC6093r, C6076i0 c6076i0) throws IOException {
        int i14 = this.f96358g;
        if (i14 == 0) {
            m78616m(interfaceC6093r);
            return 0;
        }
        if (i14 == 1) {
            m78613j(interfaceC6093r);
            return 0;
        }
        if (i14 == 2) {
            m78618o(interfaceC6093r);
            return 0;
        }
        if (i14 == 3) {
            m78617n(interfaceC6093r);
            return 0;
        }
        if (i14 == 4) {
            m78611h(interfaceC6093r);
            return 0;
        }
        if (i14 == 5) {
            return m78615l(interfaceC6093r, c6076i0);
        }
        throw new IllegalStateException();
    }

    /* renamed from: f */
    public final long m78610f(C4212y c4212y, boolean z14) {
        boolean zM27062d;
        C4176a.m19074e(this.f96360i);
        int iM19409f = c4212y.m19409f();
        while (iM19409f <= c4212y.m19410g() - 16) {
            c4212y.m19401U(iM19409f);
            if (C6099w.m27062d(c4212y, this.f96360i, this.f96362k, this.f96355d)) {
                c4212y.m19401U(iM19409f);
                return this.f96355d.f31913a;
            }
            iM19409f++;
        }
        if (!z14) {
            c4212y.m19401U(iM19409f);
            return -1L;
        }
        while (iM19409f <= c4212y.m19410g() - this.f96361j) {
            c4212y.m19401U(iM19409f);
            try {
                zM27062d = C6099w.m27062d(c4212y, this.f96360i, this.f96362k, this.f96355d);
            } catch (IndexOutOfBoundsException unused) {
                zM27062d = false;
            }
            if (c4212y.m19409f() <= c4212y.m19410g() ? zM27062d : false) {
                c4212y.m19401U(iM19409f);
                return this.f96355d.f31913a;
            }
            iM19409f++;
        }
        c4212y.m19401U(c4212y.m19410g());
        return -1L;
    }

    @Override // p037b6.InterfaceC6091q
    /* renamed from: g */
    public boolean mo21121g(InterfaceC6093r interfaceC6093r) throws Throwable {
        C6100x.m27071c(interfaceC6093r, false);
        return C6100x.m27069a(interfaceC6093r);
    }

    /* renamed from: h */
    public final void m78611h(InterfaceC6093r interfaceC6093r) throws IOException {
        this.f96362k = C6100x.m27070b(interfaceC6093r);
        ((InterfaceC6095s) C4197k0.m19260i(this.f96356e)).mo21244a(m78612i(interfaceC6093r.getPosition(), interfaceC6093r.getLength()));
        this.f96358g = 5;
    }

    /* renamed from: i */
    public final InterfaceC6078j0 m78612i(long j14, long j15) {
        C4176a.m19074e(this.f96360i);
        C6102z c6102z = this.f96360i;
        if (c6102z.f31927k != null) {
            return new C6101y(c6102z, j14);
        }
        if (j15 == -1 || c6102z.f31926j <= 0) {
            return new InterfaceC6078j0.b(c6102z.m27086f());
        }
        C26426b c26426b = new C26426b(c6102z, this.f96362k, j14, j15);
        this.f96363l = c26426b;
        return c26426b.m26915b();
    }

    /* renamed from: j */
    public final void m78613j(InterfaceC6093r interfaceC6093r) throws IOException {
        byte[] bArr = this.f96352a;
        interfaceC6093r.mo26883h(bArr, 0, bArr.length);
        interfaceC6093r.mo26885j();
        this.f96358g = 2;
    }

    /* renamed from: k */
    public final void m78614k() {
        ((InterfaceC6086n0) C4197k0.m19260i(this.f96357f)).mo21329e((this.f96365n * 1000000) / ((C6102z) C4197k0.m19260i(this.f96360i)).f31921e, 1, this.f96364m, 0, null);
    }

    /* renamed from: l */
    public final int m78615l(InterfaceC6093r interfaceC6093r, C6076i0 c6076i0) throws IOException {
        boolean z14;
        C4176a.m19074e(this.f96357f);
        C4176a.m19074e(this.f96360i);
        C26426b c26426b = this.f96363l;
        if (c26426b != null && c26426b.m26917d()) {
            return this.f96363l.m26916c(interfaceC6093r, c6076i0);
        }
        if (this.f96365n == -1) {
            this.f96365n = C6099w.m27067i(interfaceC6093r, this.f96360i);
            return 0;
        }
        int iM19410g = this.f96353b.m19410g();
        if (iM19410g < 32768) {
            int i14 = interfaceC6093r.read(this.f96353b.m19408e(), iM19410g, 32768 - iM19410g);
            z14 = i14 == -1;
            if (!z14) {
                this.f96353b.m19400T(iM19410g + i14);
            } else if (this.f96353b.m19404a() == 0) {
                m78614k();
                return -1;
            }
        } else {
            z14 = false;
        }
        int iM19409f = this.f96353b.m19409f();
        int i15 = this.f96364m;
        int i16 = this.f96361j;
        if (i15 < i16) {
            C4212y c4212y = this.f96353b;
            c4212y.m19402V(Math.min(i16 - i15, c4212y.m19404a()));
        }
        long jM78610f = m78610f(this.f96353b, z14);
        int iM19409f2 = this.f96353b.m19409f() - iM19409f;
        this.f96353b.m19401U(iM19409f);
        this.f96357f.m27025b(this.f96353b, iM19409f2);
        this.f96364m += iM19409f2;
        if (jM78610f != -1) {
            m78614k();
            this.f96364m = 0;
            this.f96365n = jM78610f;
        }
        if (this.f96353b.m19404a() < 16) {
            int iM19404a = this.f96353b.m19404a();
            System.arraycopy(this.f96353b.m19408e(), this.f96353b.m19409f(), this.f96353b.m19408e(), 0, iM19404a);
            this.f96353b.m19401U(0);
            this.f96353b.m19400T(iM19404a);
        }
        return 0;
    }

    /* renamed from: m */
    public final void m78616m(InterfaceC6093r interfaceC6093r) throws IOException {
        this.f96359h = C6100x.m27072d(interfaceC6093r, !this.f96354c);
        this.f96358g = 1;
    }

    /* renamed from: n */
    public final void m78617n(InterfaceC6093r interfaceC6093r) throws IOException {
        C6100x.a aVar = new C6100x.a(this.f96360i);
        boolean zM27073e = false;
        while (!zM27073e) {
            zM27073e = C6100x.m27073e(interfaceC6093r, aVar);
            this.f96360i = (C6102z) C4197k0.m19260i(aVar.f31914a);
        }
        C4176a.m19074e(this.f96360i);
        this.f96361j = Math.max(this.f96360i.f31919c, 6);
        ((InterfaceC6086n0) C4197k0.m19260i(this.f96357f)).mo21330f(this.f96360i.m27087g(this.f96352a, this.f96359h));
        this.f96358g = 4;
    }

    /* renamed from: o */
    public final void m78618o(InterfaceC6093r interfaceC6093r) throws IOException {
        C6100x.m27077i(interfaceC6093r);
        this.f96358g = 3;
    }

    public C26428d(int i14) {
        this.f96352a = new byte[42];
        this.f96353b = new C4212y(new byte[32768], 0);
        this.f96354c = (i14 & 1) != 0;
        this.f96355d = new C6099w.a();
        this.f96358g = 0;
    }

    @Override // p037b6.InterfaceC6091q
    public void release() {
    }
}
