package p202e7;

import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import androidx.media3.common.ParserException;
import androidx.media3.common.util.C4176a;
import androidx.media3.common.util.C4185e0;
import androidx.media3.common.util.C4197k0;
import androidx.media3.common.util.C4211x;
import androidx.media3.common.util.C4212y;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import okio.Segment;
import p037b6.C6076i0;
import p037b6.InterfaceC6078j0;
import p037b6.InterfaceC6091q;
import p037b6.InterfaceC6093r;
import p037b6.InterfaceC6095s;
import p037b6.InterfaceC6098v;
import p202e7.InterfaceC24270i0;
import p664v6.C77311t;
import p664v6.InterfaceC77309r;

/* compiled from: TsExtractor.java */
/* renamed from: e7.h0 */
/* loaded from: classes12.dex */
public final class C24268h0 implements InterfaceC6091q {

    /* renamed from: v */
    @Deprecated
    public static final InterfaceC6098v f85866v = new InterfaceC6098v() { // from class: e7.g0
        @Override // p037b6.InterfaceC6098v
        /* renamed from: d */
        public final InterfaceC6091q[] mo27002d() {
            return C24268h0.m71560c();
        }
    };

    /* renamed from: a */
    public final int f85867a;

    /* renamed from: b */
    public final int f85868b;

    /* renamed from: c */
    public final int f85869c;

    /* renamed from: d */
    public final List<C4185e0> f85870d;

    /* renamed from: e */
    public final C4212y f85871e;

    /* renamed from: f */
    public final SparseIntArray f85872f;

    /* renamed from: g */
    public final InterfaceC24270i0.c f85873g;

    /* renamed from: h */
    public final InterfaceC77309r.a f85874h;

    /* renamed from: i */
    public final SparseArray<InterfaceC24270i0> f85875i;

    /* renamed from: j */
    public final SparseBooleanArray f85876j;

    /* renamed from: k */
    public final SparseBooleanArray f85877k;

    /* renamed from: l */
    public final C24264f0 f85878l;

    /* renamed from: m */
    public C24262e0 f85879m;

    /* renamed from: n */
    public InterfaceC6095s f85880n;

    /* renamed from: o */
    public int f85881o;

    /* renamed from: p */
    public boolean f85882p;

    /* renamed from: q */
    public boolean f85883q;

    /* renamed from: r */
    public boolean f85884r;

    /* renamed from: s */
    public InterfaceC24270i0 f85885s;

    /* renamed from: t */
    public int f85886t;

    /* renamed from: u */
    public int f85887u;

    public C24268h0(int i14, InterfaceC77309r.a aVar) {
        this(1, i14, aVar, new C4185e0(0L), new C24271j(0), 112800);
    }

    /* renamed from: c */
    public static /* synthetic */ InterfaceC6091q[] m71560c() {
        return new InterfaceC6091q[]{new C24268h0(1, InterfaceC77309r.a.f314111a)};
    }

    /* renamed from: l */
    public static /* synthetic */ int m71566l(C24268h0 c24268h0) {
        int i14 = c24268h0.f85881o;
        c24268h0.f85881o = i14 + 1;
        return i14;
    }

    /* renamed from: x */
    private void m71576x(long j14) {
        if (this.f85883q) {
            return;
        }
        this.f85883q = true;
        if (this.f85878l.m71546b() == -9223372036854775807L) {
            this.f85880n.mo21244a(new InterfaceC6078j0.b(this.f85878l.m71546b()));
            return;
        }
        C24262e0 c24262e0 = new C24262e0(this.f85878l.m71547c(), this.f85878l.m71546b(), j14, this.f85887u, this.f85869c);
        this.f85879m = c24262e0;
        this.f85880n.mo21244a(c24262e0.m26915b());
    }

    @Override // p037b6.InterfaceC6091q
    /* renamed from: a */
    public void mo21118a(long j14, long j15) {
        C24262e0 c24262e0;
        C4176a.m19076g(this.f85867a != 2);
        int size = this.f85870d.size();
        for (int i14 = 0; i14 < size; i14++) {
            C4185e0 c4185e0 = this.f85870d.get(i14);
            boolean z14 = c4185e0.m19137f() == -9223372036854775807L;
            if (!z14) {
                long jM19135d = c4185e0.m19135d();
                z14 = (jM19135d == -9223372036854775807L || jM19135d == 0 || jM19135d == j15) ? false : true;
            }
            if (z14) {
                c4185e0.m19139i(j15);
            }
        }
        if (j15 != 0 && (c24262e0 = this.f85879m) != null) {
            c24262e0.m26921h(j15);
        }
        this.f85871e.m19397Q(0);
        this.f85872f.clear();
        for (int i15 = 0; i15 < this.f85875i.size(); i15++) {
            this.f85875i.valueAt(i15).mo71536b();
        }
        this.f85886t = 0;
    }

    @Override // p037b6.InterfaceC6091q
    /* renamed from: b */
    public void mo21119b(InterfaceC6095s interfaceC6095s) {
        if ((this.f85868b & 1) == 0) {
            interfaceC6095s = new C77311t(interfaceC6095s, this.f85874h);
        }
        this.f85880n = interfaceC6095s;
    }

    @Override // p037b6.InterfaceC6091q
    /* renamed from: e */
    public int mo21120e(InterfaceC6093r interfaceC6093r, C6076i0 c6076i0) throws IOException {
        long j14;
        long length = interfaceC6093r.getLength();
        if (this.f85882p) {
            if (length != -1 && this.f85867a != 2 && !this.f85878l.m71548d()) {
                return this.f85878l.m71549e(interfaceC6093r, c6076i0, this.f85887u);
            }
            m71576x(length);
            if (this.f85884r) {
                this.f85884r = false;
                mo21118a(0L, 0L);
                if (interfaceC6093r.getPosition() != 0) {
                    c6076i0.f31821a = 0L;
                    return 1;
                }
            }
            C24262e0 c24262e0 = this.f85879m;
            if (c24262e0 != null && c24262e0.m26917d()) {
                return this.f85879m.m26916c(interfaceC6093r, c6076i0);
            }
        }
        if (!m71577v(interfaceC6093r)) {
            for (int i14 = 0; i14 < this.f85875i.size(); i14++) {
                InterfaceC24270i0 interfaceC24270i0ValueAt = this.f85875i.valueAt(i14);
                if (interfaceC24270i0ValueAt instanceof C24286w) {
                    interfaceC24270i0ValueAt.mo71535a(new C4212y(), 1);
                }
            }
            return -1;
        }
        int iM71578w = m71578w();
        int iM19410g = this.f85871e.m19410g();
        if (iM71578w > iM19410g) {
            return 0;
        }
        int iM19420q = this.f85871e.m19420q();
        if ((8388608 & iM19420q) != 0) {
            this.f85871e.m19401U(iM71578w);
            return 0;
        }
        int i15 = (4194304 & iM19420q) != 0 ? 1 : 0;
        int i16 = (2096896 & iM19420q) >> 8;
        boolean z14 = (iM19420q & 32) != 0;
        InterfaceC24270i0 interfaceC24270i0 = (iM19420q & 16) != 0 ? this.f85875i.get(i16) : null;
        if (interfaceC24270i0 == null) {
            this.f85871e.m19401U(iM71578w);
            return 0;
        }
        if (this.f85867a != 2) {
            int i17 = iM19420q & 15;
            j14 = -1;
            int i18 = this.f85872f.get(i16, i17 - 1);
            this.f85872f.put(i16, i17);
            if (i18 == i17) {
                this.f85871e.m19401U(iM71578w);
                return 0;
            }
            if (i17 != ((i18 + 1) & 15)) {
                interfaceC24270i0.mo71536b();
            }
        } else {
            j14 = -1;
        }
        if (z14) {
            int iM19388H = this.f85871e.m19388H();
            i15 |= (this.f85871e.m19388H() & 64) != 0 ? 2 : 0;
            this.f85871e.m19402V(iM19388H - 1);
        }
        boolean z15 = this.f85882p;
        if (m71580z(i16)) {
            this.f85871e.m19400T(iM71578w);
            interfaceC24270i0.mo71535a(this.f85871e, i15);
            this.f85871e.m19400T(iM19410g);
        }
        if (this.f85867a != 2 && !z15 && this.f85882p && length != j14) {
            this.f85884r = true;
        }
        this.f85871e.m19401U(iM71578w);
        return 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x001e, code lost:
    
        r0 = r0 + 1;
     */
    @Override // p037b6.InterfaceC6091q
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean mo21121g(p037b6.InterfaceC6093r r6) throws java.io.IOException {
        /*
            r5 = this;
            androidx.media3.common.util.y r5 = r5.f85871e
            byte[] r5 = r5.m19408e()
            r0 = 940(0x3ac, float:1.317E-42)
            r1 = 0
            r6.mo26883h(r5, r1, r0)
            r0 = r1
        Ld:
            r2 = 188(0xbc, float:2.63E-43)
            if (r0 >= r2) goto L29
            r2 = r1
        L12:
            r3 = 5
            if (r2 >= r3) goto L24
            int r3 = r2 * 188
            int r3 = r3 + r0
            r3 = r5[r3]
            r4 = 71
            if (r3 == r4) goto L21
            int r0 = r0 + 1
            goto Ld
        L21:
            int r2 = r2 + 1
            goto L12
        L24:
            r6.mo26888m(r0)
            r5 = 1
            return r5
        L29:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: p202e7.C24268h0.mo21121g(b6.r):boolean");
    }

    /* renamed from: v */
    public final boolean m71577v(InterfaceC6093r interfaceC6093r) throws IOException {
        byte[] bArrM19408e = this.f85871e.m19408e();
        if (9400 - this.f85871e.m19409f() < 188) {
            int iM19404a = this.f85871e.m19404a();
            if (iM19404a > 0) {
                System.arraycopy(bArrM19408e, this.f85871e.m19409f(), bArrM19408e, 0, iM19404a);
            }
            this.f85871e.m19399S(bArrM19408e, iM19404a);
        }
        while (this.f85871e.m19404a() < 188) {
            int iM19410g = this.f85871e.m19410g();
            int i14 = interfaceC6093r.read(bArrM19408e, iM19410g, 9400 - iM19410g);
            if (i14 == -1) {
                return false;
            }
            this.f85871e.m19400T(iM19410g + i14);
        }
        return true;
    }

    /* renamed from: w */
    public final int m71578w() throws ParserException {
        int iM19409f = this.f85871e.m19409f();
        int iM19410g = this.f85871e.m19410g();
        int iM71611a = C24272j0.m71611a(this.f85871e.m19408e(), iM19409f, iM19410g);
        this.f85871e.m19401U(iM71611a);
        int i14 = iM71611a + 188;
        if (i14 <= iM19410g) {
            this.f85886t = 0;
            return i14;
        }
        int i15 = this.f85886t + (iM71611a - iM19409f);
        this.f85886t = i15;
        if (this.f85867a != 2 || i15 <= 376) {
            return i14;
        }
        throw ParserException.m18851a("Cannot find sync byte. Most likely not a Transport Stream.", null);
    }

    /* renamed from: y */
    public final void m71579y() {
        this.f85876j.clear();
        this.f85875i.clear();
        SparseArray<InterfaceC24270i0> sparseArrayMo71602b = this.f85873g.mo71602b();
        int size = sparseArrayMo71602b.size();
        for (int i14 = 0; i14 < size; i14++) {
            this.f85875i.put(sparseArrayMo71602b.keyAt(i14), sparseArrayMo71602b.valueAt(i14));
        }
        this.f85875i.put(0, new C24258c0(new a()));
        this.f85885s = null;
    }

    /* renamed from: z */
    public final boolean m71580z(int i14) {
        return this.f85867a == 2 || this.f85882p || !this.f85877k.get(i14, false);
    }

    public C24268h0(int i14, int i15, InterfaceC77309r.a aVar, C4185e0 c4185e0, InterfaceC24270i0.c cVar, int i16) {
        this.f85873g = (InterfaceC24270i0.c) C4176a.m19074e(cVar);
        this.f85869c = i16;
        this.f85867a = i14;
        this.f85868b = i15;
        this.f85874h = aVar;
        if (i14 == 1 || i14 == 2) {
            this.f85870d = Collections.singletonList(c4185e0);
        } else {
            ArrayList arrayList = new ArrayList();
            this.f85870d = arrayList;
            arrayList.add(c4185e0);
        }
        this.f85871e = new C4212y(new byte[9400], 0);
        this.f85876j = new SparseBooleanArray();
        this.f85877k = new SparseBooleanArray();
        this.f85875i = new SparseArray<>();
        this.f85872f = new SparseIntArray();
        this.f85878l = new C24264f0(i16);
        this.f85880n = InterfaceC6095s.f31911h0;
        this.f85887u = -1;
        m71579y();
    }

    @Override // p037b6.InterfaceC6091q
    public void release() {
    }

    /* compiled from: TsExtractor.java */
    /* renamed from: e7.h0$a */
    public class a implements InterfaceC24256b0 {

        /* renamed from: a */
        public final C4211x f85888a = new C4211x(new byte[4]);

        public a() {
        }

        @Override // p202e7.InterfaceC24256b0
        /* renamed from: a */
        public void mo71525a(C4212y c4212y) {
            if (c4212y.m19388H() == 0 && (c4212y.m19388H() & 128) != 0) {
                c4212y.m19402V(6);
                int iM19404a = c4212y.m19404a() / 4;
                for (int i14 = 0; i14 < iM19404a; i14++) {
                    c4212y.m19414k(this.f85888a, 4);
                    int iM19369h = this.f85888a.m19369h(16);
                    this.f85888a.m19379r(3);
                    if (iM19369h == 0) {
                        this.f85888a.m19379r(13);
                    } else {
                        int iM19369h2 = this.f85888a.m19369h(13);
                        if (C24268h0.this.f85875i.get(iM19369h2) == null) {
                            C24268h0.this.f85875i.put(iM19369h2, new C24258c0(C24268h0.this.new b(iM19369h2)));
                            C24268h0.m71566l(C24268h0.this);
                        }
                    }
                }
                if (C24268h0.this.f85867a != 2) {
                    C24268h0.this.f85875i.remove(0);
                }
            }
        }

        @Override // p202e7.InterfaceC24256b0
        /* renamed from: c */
        public void mo71526c(C4185e0 c4185e0, InterfaceC6095s interfaceC6095s, InterfaceC24270i0.d dVar) {
        }
    }

    /* compiled from: TsExtractor.java */
    /* renamed from: e7.h0$b */
    public class b implements InterfaceC24256b0 {

        /* renamed from: a */
        public final C4211x f85890a = new C4211x(new byte[5]);

        /* renamed from: b */
        public final SparseArray<InterfaceC24270i0> f85891b = new SparseArray<>();

        /* renamed from: c */
        public final SparseIntArray f85892c = new SparseIntArray();

        /* renamed from: d */
        public final int f85893d;

        public b(int i14) {
            this.f85893d = i14;
        }

        @Override // p202e7.InterfaceC24256b0
        /* renamed from: a */
        public void mo71525a(C4212y c4212y) {
            C4185e0 c4185e0;
            if (c4212y.m19388H() != 2) {
                return;
            }
            if (C24268h0.this.f85867a == 1 || C24268h0.this.f85867a == 2 || C24268h0.this.f85881o == 1) {
                c4185e0 = (C4185e0) C24268h0.this.f85870d.get(0);
            } else {
                c4185e0 = new C4185e0(((C4185e0) C24268h0.this.f85870d.get(0)).m19135d());
                C24268h0.this.f85870d.add(c4185e0);
            }
            if ((c4212y.m19388H() & 128) == 0) {
                return;
            }
            c4212y.m19402V(1);
            int iM19394N = c4212y.m19394N();
            int i14 = 3;
            c4212y.m19402V(3);
            c4212y.m19414k(this.f85890a, 2);
            this.f85890a.m19379r(3);
            int i15 = 13;
            C24268h0.this.f85887u = this.f85890a.m19369h(13);
            c4212y.m19414k(this.f85890a, 2);
            int i16 = 4;
            this.f85890a.m19379r(4);
            c4212y.m19402V(this.f85890a.m19369h(12));
            if (C24268h0.this.f85867a == 2 && C24268h0.this.f85885s == null) {
                InterfaceC24270i0.b bVar = new InterfaceC24270i0.b(21, null, 0, null, C4197k0.f23025f);
                C24268h0 c24268h0 = C24268h0.this;
                c24268h0.f85885s = c24268h0.f85873g.mo71601a(21, bVar);
                if (C24268h0.this.f85885s != null) {
                    C24268h0.this.f85885s.mo71537c(c4185e0, C24268h0.this.f85880n, new InterfaceC24270i0.d(iM19394N, 21, Segment.SIZE));
                }
            }
            this.f85891b.clear();
            this.f85892c.clear();
            int iM19404a = c4212y.m19404a();
            while (iM19404a > 0) {
                c4212y.m19414k(this.f85890a, 5);
                int iM19369h = this.f85890a.m19369h(8);
                this.f85890a.m19379r(i14);
                int iM19369h2 = this.f85890a.m19369h(i15);
                this.f85890a.m19379r(i16);
                int iM19369h3 = this.f85890a.m19369h(12);
                InterfaceC24270i0.b bVarM71581b = m71581b(c4212y, iM19369h3);
                if (iM19369h == 6 || iM19369h == 5) {
                    iM19369h = bVarM71581b.f85921a;
                }
                iM19404a -= iM19369h3 + 5;
                int i17 = C24268h0.this.f85867a == 2 ? iM19369h : iM19369h2;
                if (!C24268h0.this.f85876j.get(i17)) {
                    InterfaceC24270i0 interfaceC24270i0Mo71601a = (C24268h0.this.f85867a == 2 && iM19369h == 21) ? C24268h0.this.f85885s : C24268h0.this.f85873g.mo71601a(iM19369h, bVarM71581b);
                    if (C24268h0.this.f85867a != 2 || iM19369h2 < this.f85892c.get(i17, Segment.SIZE)) {
                        this.f85892c.put(i17, iM19369h2);
                        this.f85891b.put(i17, interfaceC24270i0Mo71601a);
                    }
                }
                i14 = 3;
                i16 = 4;
                i15 = 13;
            }
            int size = this.f85892c.size();
            for (int i18 = 0; i18 < size; i18++) {
                int iKeyAt = this.f85892c.keyAt(i18);
                int iValueAt = this.f85892c.valueAt(i18);
                C24268h0.this.f85876j.put(iKeyAt, true);
                C24268h0.this.f85877k.put(iValueAt, true);
                InterfaceC24270i0 interfaceC24270i0ValueAt = this.f85891b.valueAt(i18);
                if (interfaceC24270i0ValueAt != null) {
                    if (interfaceC24270i0ValueAt != C24268h0.this.f85885s) {
                        interfaceC24270i0ValueAt.mo71537c(c4185e0, C24268h0.this.f85880n, new InterfaceC24270i0.d(iM19394N, iKeyAt, Segment.SIZE));
                    }
                    C24268h0.this.f85875i.put(iValueAt, interfaceC24270i0ValueAt);
                }
            }
            if (C24268h0.this.f85867a == 2) {
                if (C24268h0.this.f85882p) {
                    return;
                }
                C24268h0.this.f85880n.mo21254k();
                C24268h0.this.f85881o = 0;
                C24268h0.this.f85882p = true;
                return;
            }
            C24268h0.this.f85875i.remove(this.f85893d);
            C24268h0 c24268h02 = C24268h0.this;
            c24268h02.f85881o = c24268h02.f85867a == 1 ? 0 : C24268h0.this.f85881o - 1;
            if (C24268h0.this.f85881o == 0) {
                C24268h0.this.f85880n.mo21254k();
                C24268h0.this.f85882p = true;
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:18:0x0047  */
        /* JADX WARN: Removed duplicated region for block: B:24:0x0059  */
        /* JADX WARN: Removed duplicated region for block: B:27:0x0060  */
        /* renamed from: b */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final p202e7.InterfaceC24270i0.b m71581b(androidx.media3.common.util.C4212y r14, int r15) {
            /*
                Method dump skipped, instructions count: 232
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: p202e7.C24268h0.b.m71581b(androidx.media3.common.util.y, int):e7.i0$b");
        }

        @Override // p202e7.InterfaceC24256b0
        /* renamed from: c */
        public void mo71526c(C4185e0 c4185e0, InterfaceC6095s interfaceC6095s, InterfaceC24270i0.d dVar) {
        }
    }
}
