package androidx.media3.exoplayer.source;

import androidx.media3.common.C4165a;
import androidx.media3.common.DrmInitData;
import androidx.media3.common.util.C4176a;
import androidx.media3.common.util.C4197k0;
import androidx.media3.common.util.C4212y;
import androidx.media3.common.util.InterfaceC4190h;
import androidx.media3.decoder.DecoderInputBuffer;
import androidx.media3.exoplayer.C4350h1;
import androidx.media3.exoplayer.drm.DrmSession;
import androidx.media3.exoplayer.drm.InterfaceC4327b;
import androidx.media3.exoplayer.drm.InterfaceC4328c;
import androidx.media3.exoplayer.source.C4442t;
import java.io.IOException;
import p037b6.InterfaceC6086n0;
import p200e5.C24025v;
import p200e5.InterfaceC24014k;
import p632u5.C74782f0;
import p765y5.InterfaceC84841b;

/* compiled from: SampleQueue.java */
/* renamed from: androidx.media3.exoplayer.source.t */
/* loaded from: classes.dex */
public class C4442t implements InterfaceC6086n0 {

    /* renamed from: A */
    public C4165a f24711A;

    /* renamed from: B */
    public C4165a f24712B;

    /* renamed from: C */
    public long f24713C;

    /* renamed from: E */
    public boolean f24715E;

    /* renamed from: F */
    public long f24716F;

    /* renamed from: G */
    public boolean f24717G;

    /* renamed from: a */
    public final C4441s f24718a;

    /* renamed from: d */
    public final InterfaceC4328c f24721d;

    /* renamed from: e */
    public final InterfaceC4327b.a f24722e;

    /* renamed from: f */
    public d f24723f;

    /* renamed from: g */
    public C4165a f24724g;

    /* renamed from: h */
    public DrmSession f24725h;

    /* renamed from: p */
    public int f24733p;

    /* renamed from: q */
    public int f24734q;

    /* renamed from: r */
    public int f24735r;

    /* renamed from: s */
    public int f24736s;

    /* renamed from: w */
    public boolean f24740w;

    /* renamed from: z */
    public boolean f24743z;

    /* renamed from: b */
    public final b f24719b = new b();

    /* renamed from: i */
    public int f24726i = 1000;

    /* renamed from: j */
    public long[] f24727j = new long[1000];

    /* renamed from: k */
    public long[] f24728k = new long[1000];

    /* renamed from: n */
    public long[] f24731n = new long[1000];

    /* renamed from: m */
    public int[] f24730m = new int[1000];

    /* renamed from: l */
    public int[] f24729l = new int[1000];

    /* renamed from: o */
    public InterfaceC6086n0.a[] f24732o = new InterfaceC6086n0.a[1000];

    /* renamed from: c */
    public final C74782f0<c> f24720c = new C74782f0<>(new InterfaceC4190h() { // from class: u5.b0
        @Override // androidx.media3.common.util.InterfaceC4190h
        public final void accept(Object obj) {
            ((C4442t.c) obj).f24748b.release();
        }
    });

    /* renamed from: t */
    public long f24737t = Long.MIN_VALUE;

    /* renamed from: u */
    public long f24738u = Long.MIN_VALUE;

    /* renamed from: v */
    public long f24739v = Long.MIN_VALUE;

    /* renamed from: y */
    public boolean f24742y = true;

    /* renamed from: x */
    public boolean f24741x = true;

    /* renamed from: D */
    public boolean f24714D = true;

    /* compiled from: SampleQueue.java */
    /* renamed from: androidx.media3.exoplayer.source.t$b */
    public static final class b {

        /* renamed from: a */
        public int f24744a;

        /* renamed from: b */
        public long f24745b;

        /* renamed from: c */
        public InterfaceC6086n0.a f24746c;
    }

    /* compiled from: SampleQueue.java */
    /* renamed from: androidx.media3.exoplayer.source.t$c */
    public static final class c {

        /* renamed from: a */
        public final C4165a f24747a;

        /* renamed from: b */
        public final InterfaceC4328c.b f24748b;

        public c(C4165a c4165a, InterfaceC4328c.b bVar) {
            this.f24747a = c4165a;
            this.f24748b = bVar;
        }
    }

    /* compiled from: SampleQueue.java */
    /* renamed from: androidx.media3.exoplayer.source.t$d */
    public interface d {
        /* renamed from: o */
        void mo21256o(C4165a c4165a);
    }

    public C4442t(InterfaceC84841b interfaceC84841b, InterfaceC4328c interfaceC4328c, InterfaceC4327b.a aVar) {
        this.f24721d = interfaceC4328c;
        this.f24722e = aVar;
        this.f24718a = new C4441s(interfaceC84841b);
    }

    /* renamed from: k */
    public static C4442t m21297k(InterfaceC84841b interfaceC84841b, InterfaceC4328c interfaceC4328c, InterfaceC4327b.a aVar) {
        return new C4442t(interfaceC84841b, (InterfaceC4328c) C4176a.m19074e(interfaceC4328c), (InterfaceC4327b.a) C4176a.m19074e(aVar));
    }

    /* renamed from: A */
    public final int m21298A(int i14) {
        int i15 = this.f24735r + i14;
        int i16 = this.f24726i;
        return i15 < i16 ? i15 : i15 - i16;
    }

    /* renamed from: B */
    public final synchronized int m21299B(long j14, boolean z14) throws Throwable {
        Throwable th4;
        C4442t c4442t;
        try {
            try {
                int iM21298A = m21298A(this.f24736s);
                if (!m21302E() || j14 < this.f24731n[iM21298A]) {
                    return 0;
                }
                if (j14 <= this.f24739v || !z14) {
                    int iM21342t = m21342t(iM21298A, this.f24733p - this.f24736s, j14, true);
                    if (iM21342t == -1) {
                        return 0;
                    }
                    return iM21342t;
                }
                try {
                    return this.f24733p - this.f24736s;
                } catch (Throwable th5) {
                    th4 = th5;
                    c4442t = this;
                    throw th4;
                }
            } catch (Throwable th6) {
                th = th6;
                c4442t = this;
                th4 = th;
                throw th4;
            }
        } catch (Throwable th7) {
            th = th7;
        }
    }

    /* renamed from: C */
    public final synchronized C4165a m21300C() {
        return this.f24742y ? null : this.f24712B;
    }

    /* renamed from: D */
    public final int m21301D() {
        return this.f24734q + this.f24733p;
    }

    /* renamed from: E */
    public final boolean m21302E() {
        return this.f24736s != this.f24733p;
    }

    /* renamed from: F */
    public final void m21303F() {
        this.f24743z = true;
    }

    /* renamed from: G */
    public final synchronized boolean m21304G() {
        return this.f24740w;
    }

    /* renamed from: H */
    public synchronized boolean m21305H(boolean z14) {
        C4165a c4165a;
        boolean z15 = true;
        if (m21302E()) {
            if (this.f24720c.m235072e(m21348z()).f24747a != this.f24724g) {
                return true;
            }
            return m21306I(m21298A(this.f24736s));
        }
        if (!z14 && !this.f24740w && ((c4165a = this.f24712B) == null || c4165a == this.f24724g)) {
            z15 = false;
        }
        return z15;
    }

    /* renamed from: I */
    public final boolean m21306I(int i14) {
        DrmSession drmSession = this.f24725h;
        if (drmSession == null || drmSession.getState() == 4) {
            return true;
        }
        return (this.f24730m[i14] & 1073741824) == 0 && this.f24725h.mo19996m();
    }

    /* renamed from: J */
    public void m21307J() throws IOException {
        DrmSession drmSession = this.f24725h;
        if (drmSession != null && drmSession.getState() == 1) {
            throw ((DrmSession.DrmSessionException) C4176a.m19074e(this.f24725h.mo19995l()));
        }
    }

    /* renamed from: K */
    public final void m21308K(C4165a c4165a, C4350h1 c4350h1) {
        C4165a c4165a2 = this.f24724g;
        boolean z14 = c4165a2 == null;
        DrmInitData drmInitData = c4165a2 == null ? null : c4165a2.f22779o;
        this.f24724g = c4165a;
        DrmInitData drmInitData2 = c4165a.f22779o;
        InterfaceC4328c interfaceC4328c = this.f24721d;
        c4350h1.f23928b = interfaceC4328c != null ? c4165a.m18867b(interfaceC4328c.mo20042c(c4165a)) : c4165a;
        c4350h1.f23927a = this.f24725h;
        if (this.f24721d == null) {
            return;
        }
        if (z14 || !C4197k0.m19242c(drmInitData, drmInitData2)) {
            DrmSession drmSession = this.f24725h;
            DrmSession drmSessionMo20044e = this.f24721d.mo20044e(this.f24722e, c4165a);
            this.f24725h = drmSessionMo20044e;
            c4350h1.f23927a = drmSessionMo20044e;
            if (drmSession != null) {
                drmSession.mo19999q(this.f24722e);
            }
        }
    }

    /* renamed from: L */
    public final synchronized int m21309L(C4350h1 c4350h1, DecoderInputBuffer decoderInputBuffer, boolean z14, boolean z15, b bVar) {
        try {
            decoderInputBuffer.f23226h = false;
            if (!m21302E()) {
                if (!z15 && !this.f24740w) {
                    C4165a c4165a = this.f24712B;
                    if (c4165a == null || (!z14 && c4165a == this.f24724g)) {
                        return -3;
                    }
                    m21308K((C4165a) C4176a.m19074e(c4165a), c4350h1);
                    return -5;
                }
                decoderInputBuffer.m135588x(4);
                decoderInputBuffer.f23227i = Long.MIN_VALUE;
                return -4;
            }
            C4165a c4165a2 = this.f24720c.m235072e(m21348z()).f24747a;
            if (!z14 && c4165a2 == this.f24724g) {
                int iM21298A = m21298A(this.f24736s);
                if (!m21306I(iM21298A)) {
                    decoderInputBuffer.f23226h = true;
                    return -3;
                }
                decoderInputBuffer.m135588x(this.f24730m[iM21298A]);
                if (this.f24736s == this.f24733p - 1 && (z15 || this.f24740w)) {
                    decoderInputBuffer.m135579l(536870912);
                }
                long j14 = this.f24731n[iM21298A];
                decoderInputBuffer.f23227i = j14;
                if (j14 < this.f24737t) {
                    decoderInputBuffer.m135579l(Integer.MIN_VALUE);
                }
                bVar.f24744a = this.f24729l[iM21298A];
                bVar.f24745b = this.f24728k[iM21298A];
                bVar.f24746c = this.f24732o[iM21298A];
                return -4;
            }
            m21308K(c4165a2, c4350h1);
            return -5;
        } catch (Throwable th4) {
            throw th4;
        }
    }

    /* renamed from: M */
    public final synchronized long m21310M() {
        try {
        } catch (Throwable th4) {
            throw th4;
        }
        return m21302E() ? this.f24727j[m21298A(this.f24736s)] : this.f24713C;
    }

    /* renamed from: N */
    public void m21311N() {
        m21338p();
        m21314Q();
    }

    /* renamed from: O */
    public int m21312O(C4350h1 c4350h1, DecoderInputBuffer decoderInputBuffer, int i14, boolean z14) {
        int iM21309L = m21309L(c4350h1, decoderInputBuffer, (i14 & 2) != 0, z14, this.f24719b);
        if (iM21309L == -4 && !decoderInputBuffer.m135584t()) {
            boolean z15 = (i14 & 1) != 0;
            if ((i14 & 4) == 0) {
                if (z15) {
                    this.f24718a.m21283f(decoderInputBuffer, this.f24719b);
                } else {
                    this.f24718a.m21286m(decoderInputBuffer, this.f24719b);
                }
            }
            if (!z15) {
                this.f24736s++;
            }
        }
        return iM21309L;
    }

    /* renamed from: P */
    public void m21313P() {
        m21316S(true);
        m21314Q();
    }

    /* renamed from: Q */
    public final void m21314Q() {
        DrmSession drmSession = this.f24725h;
        if (drmSession != null) {
            drmSession.mo19999q(this.f24722e);
            this.f24725h = null;
            this.f24724g = null;
        }
    }

    /* renamed from: R */
    public final void m21315R() {
        m21316S(false);
    }

    /* renamed from: S */
    public void m21316S(boolean z14) {
        this.f24718a.m21287n();
        this.f24733p = 0;
        this.f24734q = 0;
        this.f24735r = 0;
        this.f24736s = 0;
        this.f24741x = true;
        this.f24737t = Long.MIN_VALUE;
        this.f24738u = Long.MIN_VALUE;
        this.f24739v = Long.MIN_VALUE;
        this.f24740w = false;
        this.f24720c.m235069b();
        if (z14) {
            this.f24711A = null;
            this.f24712B = null;
            this.f24742y = true;
            this.f24714D = true;
        }
    }

    /* renamed from: T */
    public final synchronized void m21317T() {
        this.f24736s = 0;
        this.f24718a.m21288o();
    }

    /* renamed from: U */
    public final synchronized boolean m21318U(int i14) {
        m21317T();
        int i15 = this.f24734q;
        if (i14 >= i15 && i14 <= this.f24733p + i15) {
            this.f24737t = Long.MIN_VALUE;
            this.f24736s = i14 - i15;
            return true;
        }
        return false;
    }

    /* renamed from: V */
    public final synchronized boolean m21319V(long j14, boolean z14) throws Throwable {
        C4442t c4442t;
        long j15;
        int iM21342t;
        try {
            try {
                m21317T();
                int iM21298A = m21298A(this.f24736s);
                if (!m21302E() || j14 < this.f24731n[iM21298A] || (j14 > this.f24739v && !z14)) {
                    return false;
                }
                if (this.f24714D) {
                    c4442t = this;
                    j15 = j14;
                    iM21342t = c4442t.m21341s(iM21298A, this.f24733p - this.f24736s, j15, z14);
                } else {
                    c4442t = this;
                    j15 = j14;
                    iM21342t = c4442t.m21342t(iM21298A, c4442t.f24733p - c4442t.f24736s, j15, true);
                }
                if (iM21342t == -1) {
                    return false;
                }
                c4442t.f24737t = j15;
                c4442t.f24736s += iM21342t;
                return true;
            } catch (Throwable th4) {
                th = th4;
                throw th;
            }
        } catch (Throwable th5) {
            th = th5;
            throw th;
        }
    }

    /* renamed from: W */
    public final void m21320W(long j14) {
        if (this.f24716F != j14) {
            this.f24716F = j14;
            m21303F();
        }
    }

    /* renamed from: X */
    public final void m21321X(long j14) {
        this.f24737t = j14;
    }

    /* renamed from: Y */
    public final synchronized boolean m21322Y(C4165a c4165a) {
        try {
            this.f24742y = false;
            if (C4197k0.m19242c(c4165a, this.f24712B)) {
                return false;
            }
            if (this.f24720c.m235074g() || !this.f24720c.m235073f().f24747a.equals(c4165a)) {
                this.f24712B = c4165a;
            } else {
                this.f24712B = this.f24720c.m235073f().f24747a;
            }
            boolean z14 = this.f24714D;
            C4165a c4165a2 = this.f24712B;
            this.f24714D = z14 & C24025v.m70749a(c4165a2.f22776l, c4165a2.f22773i);
            this.f24715E = false;
            return true;
        } catch (Throwable th4) {
            throw th4;
        }
    }

    /* renamed from: Z */
    public final void m21323Z(d dVar) {
        this.f24723f = dVar;
    }

    @Override // p037b6.InterfaceC6086n0
    /* renamed from: a */
    public final void mo21324a(C4212y c4212y, int i14, int i15) {
        this.f24718a.m21290q(c4212y, i14);
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x000e  */
    /* renamed from: a0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final synchronized void m21325a0(int r3) {
        /*
            r2 = this;
            monitor-enter(r2)
            if (r3 < 0) goto Le
            int r0 = r2.f24736s     // Catch: java.lang.Throwable -> Lc
            int r0 = r0 + r3
            int r1 = r2.f24733p     // Catch: java.lang.Throwable -> Lc
            if (r0 > r1) goto Le
            r0 = 1
            goto Lf
        Lc:
            r3 = move-exception
            goto L19
        Le:
            r0 = 0
        Lf:
            androidx.media3.common.util.C4176a.m19070a(r0)     // Catch: java.lang.Throwable -> Lc
            int r0 = r2.f24736s     // Catch: java.lang.Throwable -> Lc
            int r0 = r0 + r3
            r2.f24736s = r0     // Catch: java.lang.Throwable -> Lc
            monitor-exit(r2)
            return
        L19:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> Lc
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.exoplayer.source.C4442t.m21325a0(int):void");
    }

    /* renamed from: b0 */
    public final void m21326b0(long j14) {
        this.f24713C = j14;
    }

    @Override // p037b6.InterfaceC6086n0
    /* renamed from: c */
    public final int mo21327c(InterfaceC24014k interfaceC24014k, int i14, boolean z14, int i15) throws IOException {
        return this.f24718a.m21289p(interfaceC24014k, i14, z14);
    }

    /* renamed from: c0 */
    public final void m21328c0() {
        this.f24717G = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0053  */
    @Override // p037b6.InterfaceC6086n0
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void mo21329e(long r12, int r14, int r15, int r16, p037b6.InterfaceC6086n0.a r17) {
        /*
            r11 = this;
            boolean r1 = r11.f24743z
            if (r1 == 0) goto Lf
            androidx.media3.common.a r1 = r11.f24711A
            java.lang.Object r1 = androidx.media3.common.util.C4176a.m19078i(r1)
            androidx.media3.common.a r1 = (androidx.media3.common.C4165a) r1
            r11.mo21330f(r1)
        Lf:
            r1 = r14 & 1
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L17
            r4 = r3
            goto L18
        L17:
            r4 = r2
        L18:
            boolean r5 = r11.f24741x
            if (r5 == 0) goto L21
            if (r4 != 0) goto L1f
            goto L64
        L1f:
            r11.f24741x = r2
        L21:
            long r5 = r11.f24716F
            long r5 = r5 + r12
            boolean r7 = r11.f24714D
            if (r7 == 0) goto L53
            long r7 = r11.f24737t
            int r7 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r7 >= 0) goto L2f
            goto L64
        L2f:
            if (r1 != 0) goto L53
            boolean r1 = r11.f24715E
            if (r1 != 0) goto L4f
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r7 = "Overriding unexpected non-sync sample for format: "
            r1.append(r7)
            androidx.media3.common.a r7 = r11.f24712B
            r1.append(r7)
            java.lang.String r1 = r1.toString()
            java.lang.String r7 = "SampleQueue"
            androidx.media3.common.util.C4203p.m19342h(r7, r1)
            r11.f24715E = r3
        L4f:
            r1 = r14 | 1
            r3 = r1
            goto L54
        L53:
            r3 = r14
        L54:
            boolean r1 = r11.f24717G
            if (r1 == 0) goto L65
            if (r4 == 0) goto L64
            boolean r1 = r11.m21331h(r5)
            if (r1 != 0) goto L61
            goto L64
        L61:
            r11.f24717G = r2
            goto L65
        L64:
            return
        L65:
            androidx.media3.exoplayer.source.s r1 = r11.f24718a
            long r1 = r1.m21282e()
            long r7 = (long) r15
            long r1 = r1 - r7
            r7 = r16
            long r7 = (long) r7
            long r1 = r1 - r7
            r9 = r5
            r4 = r1
            r1 = r9
            r0 = r11
            r6 = r15
            r7 = r17
            r0.m21332i(r1, r3, r4, r6, r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.exoplayer.source.C4442t.mo21329e(long, int, int, int, b6.n0$a):void");
    }

    @Override // p037b6.InterfaceC6086n0
    /* renamed from: f */
    public final void mo21330f(C4165a c4165a) {
        C4165a c4165aMo21343u = mo21343u(c4165a);
        this.f24743z = false;
        this.f24711A = c4165a;
        boolean zM21322Y = m21322Y(c4165aMo21343u);
        d dVar = this.f24723f;
        if (dVar == null || !zM21322Y) {
            return;
        }
        dVar.mo21256o(c4165aMo21343u);
    }

    /* renamed from: h */
    public final synchronized boolean m21331h(long j14) {
        if (this.f24733p == 0) {
            return j14 > this.f24738u;
        }
        if (m21346x() >= j14) {
            return false;
        }
        m21339q(this.f24734q + m21333j(j14));
        return true;
    }

    /* renamed from: i */
    public final synchronized void m21332i(long j14, int i14, long j15, int i15, InterfaceC6086n0.a aVar) {
        try {
            int i16 = this.f24733p;
            if (i16 > 0) {
                int iM21298A = m21298A(i16 - 1);
                C4176a.m19070a(this.f24728k[iM21298A] + ((long) this.f24729l[iM21298A]) <= j15);
            }
            this.f24740w = (536870912 & i14) != 0;
            this.f24739v = Math.max(this.f24739v, j14);
            int iM21298A2 = m21298A(this.f24733p);
            this.f24731n[iM21298A2] = j14;
            this.f24728k[iM21298A2] = j15;
            this.f24729l[iM21298A2] = i15;
            this.f24730m[iM21298A2] = i14;
            this.f24732o[iM21298A2] = aVar;
            this.f24727j[iM21298A2] = this.f24713C;
            if (this.f24720c.m235074g() || !this.f24720c.m235073f().f24747a.equals(this.f24712B)) {
                C4165a c4165a = (C4165a) C4176a.m19074e(this.f24712B);
                InterfaceC4328c interfaceC4328c = this.f24721d;
                this.f24720c.m235068a(m21301D(), new c(c4165a, interfaceC4328c != null ? interfaceC4328c.mo20045f(this.f24722e, c4165a) : InterfaceC4328c.b.f23710a));
            }
            int i17 = this.f24733p + 1;
            this.f24733p = i17;
            int i18 = this.f24726i;
            if (i17 == i18) {
                int i19 = i18 + 1000;
                long[] jArr = new long[i19];
                long[] jArr2 = new long[i19];
                long[] jArr3 = new long[i19];
                int[] iArr = new int[i19];
                int[] iArr2 = new int[i19];
                InterfaceC6086n0.a[] aVarArr = new InterfaceC6086n0.a[i19];
                int i24 = this.f24735r;
                int i25 = i18 - i24;
                System.arraycopy(this.f24728k, i24, jArr2, 0, i25);
                System.arraycopy(this.f24731n, this.f24735r, jArr3, 0, i25);
                System.arraycopy(this.f24730m, this.f24735r, iArr, 0, i25);
                System.arraycopy(this.f24729l, this.f24735r, iArr2, 0, i25);
                System.arraycopy(this.f24732o, this.f24735r, aVarArr, 0, i25);
                System.arraycopy(this.f24727j, this.f24735r, jArr, 0, i25);
                int i26 = this.f24735r;
                System.arraycopy(this.f24728k, 0, jArr2, i25, i26);
                System.arraycopy(this.f24731n, 0, jArr3, i25, i26);
                System.arraycopy(this.f24730m, 0, iArr, i25, i26);
                System.arraycopy(this.f24729l, 0, iArr2, i25, i26);
                System.arraycopy(this.f24732o, 0, aVarArr, i25, i26);
                System.arraycopy(this.f24727j, 0, jArr, i25, i26);
                this.f24728k = jArr2;
                this.f24731n = jArr3;
                this.f24730m = iArr;
                this.f24729l = iArr2;
                this.f24732o = aVarArr;
                this.f24727j = jArr;
                this.f24735r = 0;
                this.f24726i = i19;
            }
        } catch (Throwable th4) {
            throw th4;
        }
    }

    /* renamed from: j */
    public final int m21333j(long j14) {
        int i14 = this.f24733p;
        int iM21298A = m21298A(i14 - 1);
        while (i14 > this.f24736s && this.f24731n[iM21298A] >= j14) {
            i14--;
            iM21298A--;
            if (iM21298A == -1) {
                iM21298A = this.f24726i - 1;
            }
        }
        return i14;
    }

    /* renamed from: l */
    public final synchronized long m21334l(long j14, boolean z14, boolean z15) throws Throwable {
        C4442t c4442t;
        Throwable th4;
        try {
            try {
                int i14 = this.f24733p;
                if (i14 != 0) {
                    long[] jArr = this.f24731n;
                    int i15 = this.f24735r;
                    if (j14 >= jArr[i15]) {
                        if (z15) {
                            try {
                                int i16 = this.f24736s;
                                if (i16 != i14) {
                                    i14 = i16 + 1;
                                }
                            } catch (Throwable th5) {
                                th4 = th5;
                                c4442t = this;
                                throw th4;
                            }
                        }
                        int iM21342t = m21342t(i15, i14, j14, z14);
                        if (iM21342t == -1) {
                            return -1L;
                        }
                        return m21336n(iM21342t);
                    }
                }
                return -1L;
            } catch (Throwable th6) {
                th = th6;
                th4 = th;
                throw th4;
            }
        } catch (Throwable th7) {
            th = th7;
            c4442t = this;
            th4 = th;
            throw th4;
        }
    }

    /* renamed from: m */
    public final synchronized long m21335m() {
        int i14 = this.f24733p;
        if (i14 == 0) {
            return -1L;
        }
        return m21336n(i14);
    }

    /* renamed from: n */
    public final long m21336n(int i14) {
        this.f24738u = Math.max(this.f24738u, m21347y(i14));
        this.f24733p -= i14;
        int i15 = this.f24734q + i14;
        this.f24734q = i15;
        int i16 = this.f24735r + i14;
        this.f24735r = i16;
        int i17 = this.f24726i;
        if (i16 >= i17) {
            this.f24735r = i16 - i17;
        }
        int i18 = this.f24736s - i14;
        this.f24736s = i18;
        if (i18 < 0) {
            this.f24736s = 0;
        }
        this.f24720c.m235071d(i15);
        if (this.f24733p != 0) {
            return this.f24728k[this.f24735r];
        }
        int i19 = this.f24735r;
        if (i19 == 0) {
            i19 = this.f24726i;
        }
        return this.f24728k[i19 - 1] + this.f24729l[r5];
    }

    /* renamed from: o */
    public final void m21337o(long j14, boolean z14, boolean z15) {
        this.f24718a.m21280b(m21334l(j14, z14, z15));
    }

    /* renamed from: p */
    public final void m21338p() {
        this.f24718a.m21280b(m21335m());
    }

    /* renamed from: q */
    public final long m21339q(int i14) {
        int iM21301D = m21301D() - i14;
        boolean z14 = false;
        C4176a.m19070a(iM21301D >= 0 && iM21301D <= this.f24733p - this.f24736s);
        int i15 = this.f24733p - iM21301D;
        this.f24733p = i15;
        this.f24739v = Math.max(this.f24738u, m21347y(i15));
        if (iM21301D == 0 && this.f24740w) {
            z14 = true;
        }
        this.f24740w = z14;
        this.f24720c.m235070c(i14);
        int i16 = this.f24733p;
        if (i16 == 0) {
            return 0L;
        }
        return this.f24728k[m21298A(i16 - 1)] + this.f24729l[r9];
    }

    /* renamed from: r */
    public final void m21340r(int i14) {
        this.f24718a.m21281c(m21339q(i14));
    }

    /* renamed from: s */
    public final int m21341s(int i14, int i15, long j14, boolean z14) {
        for (int i16 = 0; i16 < i15; i16++) {
            if (this.f24731n[i14] >= j14) {
                return i16;
            }
            i14++;
            if (i14 == this.f24726i) {
                i14 = 0;
            }
        }
        if (z14) {
            return i15;
        }
        return -1;
    }

    /* renamed from: t */
    public final int m21342t(int i14, int i15, long j14, boolean z14) {
        int i16 = -1;
        for (int i17 = 0; i17 < i15; i17++) {
            long j15 = this.f24731n[i14];
            if (j15 > j14) {
                break;
            }
            if (!z14 || (this.f24730m[i14] & 1) != 0) {
                if (j15 == j14) {
                    return i17;
                }
                i16 = i17;
            }
            i14++;
            if (i14 == this.f24726i) {
                i14 = 0;
            }
        }
        return i16;
    }

    /* renamed from: u */
    public C4165a mo21343u(C4165a c4165a) {
        return (this.f24716F == 0 || c4165a.f22780p == Long.MAX_VALUE) ? c4165a : c4165a.m18866a().m18935m0(c4165a.f22780p + this.f24716F).m18904H();
    }

    /* renamed from: v */
    public final int m21344v() {
        return this.f24734q;
    }

    /* renamed from: w */
    public final synchronized long m21345w() {
        return this.f24739v;
    }

    /* renamed from: x */
    public final synchronized long m21346x() {
        return Math.max(this.f24738u, m21347y(this.f24736s));
    }

    /* renamed from: y */
    public final long m21347y(int i14) {
        long jMax = Long.MIN_VALUE;
        if (i14 == 0) {
            return Long.MIN_VALUE;
        }
        int iM21298A = m21298A(i14 - 1);
        for (int i15 = 0; i15 < i14; i15++) {
            jMax = Math.max(jMax, this.f24731n[iM21298A]);
            if ((this.f24730m[iM21298A] & 1) != 0) {
                return jMax;
            }
            iM21298A--;
            if (iM21298A == -1) {
                iM21298A = this.f24726i - 1;
            }
        }
        return jMax;
    }

    /* renamed from: z */
    public final int m21348z() {
        return this.f24734q + this.f24736s;
    }
}
