package androidx.media3.exoplayer;

import androidx.media3.common.C4165a;
import androidx.media3.common.util.C4176a;
import androidx.media3.common.util.C4197k0;
import androidx.media3.common.util.InterfaceC4182d;
import androidx.media3.decoder.DecoderInputBuffer;
import androidx.media3.exoplayer.InterfaceC4370j2;
import androidx.media3.exoplayer.source.InterfaceC4434l;
import java.io.IOException;
import p200e5.AbstractC23998b0;
import p425m5.C46288v3;
import p632u5.InterfaceC74776c0;

/* compiled from: BaseRenderer.java */
/* renamed from: androidx.media3.exoplayer.d */
/* loaded from: classes.dex */
public abstract class AbstractC4310d implements InterfaceC4366i2, InterfaceC4370j2 {

    /* renamed from: e */
    public final int f23597e;

    /* renamed from: g */
    public C4374k2 f23599g;

    /* renamed from: h */
    public int f23600h;

    /* renamed from: i */
    public C46288v3 f23601i;

    /* renamed from: j */
    public InterfaceC4182d f23602j;

    /* renamed from: k */
    public int f23603k;

    /* renamed from: l */
    public InterfaceC74776c0 f23604l;

    /* renamed from: m */
    public C4165a[] f23605m;

    /* renamed from: n */
    public long f23606n;

    /* renamed from: o */
    public long f23607o;

    /* renamed from: q */
    public boolean f23609q;

    /* renamed from: r */
    public boolean f23610r;

    /* renamed from: t */
    public InterfaceC4370j2.a f23612t;

    /* renamed from: d */
    public final Object f23596d = new Object();

    /* renamed from: f */
    public final C4350h1 f23598f = new C4350h1();

    /* renamed from: p */
    public long f23608p = Long.MIN_VALUE;

    /* renamed from: s */
    public AbstractC23998b0 f23611s = AbstractC23998b0.f84258a;

    public AbstractC4310d(int i14) {
        this.f23597e = i14;
    }

    @Override // androidx.media3.exoplayer.InterfaceC4366i2
    /* renamed from: B */
    public final void mo19942B(C4374k2 c4374k2, C4165a[] c4165aArr, InterfaceC74776c0 interfaceC74776c0, long j14, boolean z14, boolean z15, long j15, long j16, InterfaceC4434l.b bVar) throws ExoPlaybackException {
        C4176a.m19076g(this.f23603k == 0);
        this.f23599g = c4374k2;
        this.f23603k = 1;
        mo19794a0(z14, z15);
        mo19949O(c4165aArr, interfaceC74776c0, j15, j16, bVar);
        m19968l0(j15, z14);
    }

    @Override // androidx.media3.exoplayer.InterfaceC4366i2
    /* renamed from: D */
    public final void mo19943D() {
        this.f23609q = true;
    }

    @Override // androidx.media3.exoplayer.InterfaceC4366i2
    /* renamed from: G */
    public final void mo19944G(int i14, C46288v3 c46288v3, InterfaceC4182d interfaceC4182d) {
        this.f23600h = i14;
        this.f23601i = c46288v3;
        this.f23602j = interfaceC4182d;
        mo19960b0();
    }

    @Override // androidx.media3.exoplayer.InterfaceC4366i2
    /* renamed from: H */
    public final void mo19945H() throws IOException {
        ((InterfaceC74776c0) C4176a.m19074e(this.f23604l)).mo21083b();
    }

    @Override // androidx.media3.exoplayer.InterfaceC4370j2
    /* renamed from: K */
    public final void mo19947K(InterfaceC4370j2.a aVar) {
        synchronized (this.f23596d) {
            this.f23612t = aVar;
        }
    }

    @Override // androidx.media3.exoplayer.InterfaceC4370j2
    /* renamed from: N */
    public int mo19948N() throws ExoPlaybackException {
        return 0;
    }

    @Override // androidx.media3.exoplayer.InterfaceC4366i2
    /* renamed from: O */
    public final void mo19949O(C4165a[] c4165aArr, InterfaceC74776c0 interfaceC74776c0, long j14, long j15, InterfaceC4434l.b bVar) throws ExoPlaybackException {
        C4176a.m19076g(!this.f23609q);
        this.f23604l = interfaceC74776c0;
        if (this.f23608p == Long.MIN_VALUE) {
            this.f23608p = j14;
        }
        this.f23605m = c4165aArr;
        this.f23606n = j15;
        mo789i0(c4165aArr, j14, j15, bVar);
    }

    /* renamed from: P */
    public final ExoPlaybackException m19950P(Throwable th4, C4165a c4165a, int i14) {
        return m19951Q(th4, c4165a, false, i14);
    }

    /* renamed from: Q */
    public final ExoPlaybackException m19951Q(Throwable th4, C4165a c4165a, boolean z14, int i14) {
        int iM20573y;
        if (c4165a == null || this.f23610r) {
            iM20573y = 4;
        } else {
            this.f23610r = true;
            try {
                iM20573y = InterfaceC4370j2.m20573y(mo785a(c4165a));
            } catch (ExoPlaybackException unused) {
            } finally {
                this.f23610r = false;
            }
        }
        return ExoPlaybackException.m19545d(th4, getName(), m19955U(), c4165a, iM20573y, z14, i14);
    }

    /* renamed from: R */
    public final InterfaceC4182d m19952R() {
        return (InterfaceC4182d) C4176a.m19074e(this.f23602j);
    }

    /* renamed from: S */
    public final C4374k2 m19953S() {
        return (C4374k2) C4176a.m19074e(this.f23599g);
    }

    /* renamed from: T */
    public final C4350h1 m19954T() {
        this.f23598f.m20388a();
        return this.f23598f;
    }

    /* renamed from: U */
    public final int m19955U() {
        return this.f23600h;
    }

    /* renamed from: V */
    public final long m19956V() {
        return this.f23607o;
    }

    /* renamed from: W */
    public final C46288v3 m19957W() {
        return (C46288v3) C4176a.m19074e(this.f23601i);
    }

    /* renamed from: X */
    public final C4165a[] m19958X() {
        return (C4165a[]) C4176a.m19074e(this.f23605m);
    }

    /* renamed from: Y */
    public final boolean m19959Y() {
        return mo19965j() ? this.f23609q : ((InterfaceC74776c0) C4176a.m19074e(this.f23604l)).isReady();
    }

    /* renamed from: Z */
    public abstract void mo784Z();

    @Override // androidx.media3.exoplayer.InterfaceC4366i2
    /* renamed from: c */
    public final void mo19961c() {
        C4176a.m19076g(this.f23603k == 1);
        this.f23598f.m20388a();
        this.f23603k = 0;
        this.f23604l = null;
        this.f23605m = null;
        this.f23609q = false;
        mo784Z();
    }

    /* renamed from: c0 */
    public abstract void mo787c0(long j14, boolean z14) throws ExoPlaybackException;

    /* renamed from: e0 */
    public final void m19962e0() {
        InterfaceC4370j2.a aVar;
        synchronized (this.f23596d) {
            aVar = this.f23612t;
        }
        if (aVar != null) {
            aVar.mo20574b(this);
        }
    }

    @Override // androidx.media3.exoplayer.InterfaceC4366i2
    /* renamed from: g */
    public final InterfaceC74776c0 mo19963g() {
        return this.f23604l;
    }

    @Override // androidx.media3.exoplayer.InterfaceC4366i2
    public final int getState() {
        return this.f23603k;
    }

    @Override // androidx.media3.exoplayer.InterfaceC4366i2, androidx.media3.exoplayer.InterfaceC4370j2
    /* renamed from: i */
    public final int mo19964i() {
        return this.f23597e;
    }

    @Override // androidx.media3.exoplayer.InterfaceC4366i2
    /* renamed from: j */
    public final boolean mo19965j() {
        return this.f23608p == Long.MIN_VALUE;
    }

    /* renamed from: k0 */
    public final int m19967k0(C4350h1 c4350h1, DecoderInputBuffer decoderInputBuffer, int i14) {
        int iMo21082a = ((InterfaceC74776c0) C4176a.m19074e(this.f23604l)).mo21082a(c4350h1, decoderInputBuffer, i14);
        if (iMo21082a != -4) {
            if (iMo21082a == -5) {
                C4165a c4165a = (C4165a) C4176a.m19074e(c4350h1.f23928b);
                if (c4165a.f22780p != Long.MAX_VALUE) {
                    c4350h1.f23928b = c4165a.m18866a().m18935m0(c4165a.f22780p + this.f23606n).m18904H();
                }
            }
            return iMo21082a;
        }
        if (decoderInputBuffer.m135584t()) {
            this.f23608p = Long.MIN_VALUE;
            return this.f23609q ? -4 : -3;
        }
        long j14 = decoderInputBuffer.f23227i + this.f23606n;
        decoderInputBuffer.f23227i = j14;
        this.f23608p = Math.max(this.f23608p, j14);
        return iMo21082a;
    }

    /* renamed from: l0 */
    public final void m19968l0(long j14, boolean z14) throws ExoPlaybackException {
        this.f23609q = false;
        this.f23607o = j14;
        this.f23608p = j14;
        mo787c0(j14, z14);
    }

    /* renamed from: m0 */
    public int m19969m0(long j14) {
        return ((InterfaceC74776c0) C4176a.m19074e(this.f23604l)).mo21084c(j14 - this.f23606n);
    }

    @Override // androidx.media3.exoplayer.InterfaceC4366i2
    /* renamed from: q */
    public final boolean mo19970q() {
        return this.f23609q;
    }

    @Override // androidx.media3.exoplayer.InterfaceC4366i2
    public final void release() {
        C4176a.m19076g(this.f23603k == 0);
        mo19797d0();
    }

    @Override // androidx.media3.exoplayer.InterfaceC4366i2
    public final void reset() {
        C4176a.m19076g(this.f23603k == 0);
        this.f23598f.m20388a();
        mo19801f0();
    }

    @Override // androidx.media3.exoplayer.InterfaceC4366i2
    /* renamed from: s */
    public final void mo19971s(AbstractC23998b0 abstractC23998b0) {
        if (C4197k0.m19242c(this.f23611s, abstractC23998b0)) {
            return;
        }
        this.f23611s = abstractC23998b0;
        m19966j0(abstractC23998b0);
    }

    @Override // androidx.media3.exoplayer.InterfaceC4366i2
    public final void start() throws ExoPlaybackException {
        C4176a.m19076g(this.f23603k == 1);
        this.f23603k = 2;
        mo19803g0();
    }

    @Override // androidx.media3.exoplayer.InterfaceC4366i2
    public final void stop() {
        C4176a.m19076g(this.f23603k == 2);
        this.f23603k = 1;
        mo19804h0();
    }

    @Override // androidx.media3.exoplayer.InterfaceC4366i2
    /* renamed from: v */
    public final long mo19972v() {
        return this.f23608p;
    }

    @Override // androidx.media3.exoplayer.InterfaceC4366i2
    /* renamed from: w */
    public final void mo19973w(long j14) throws ExoPlaybackException {
        m19968l0(j14, false);
    }

    @Override // androidx.media3.exoplayer.InterfaceC4366i2
    /* renamed from: x */
    public InterfaceC4377l1 mo19815x() {
        return null;
    }

    @Override // androidx.media3.exoplayer.InterfaceC4370j2
    /* renamed from: z */
    public final void mo19974z() {
        synchronized (this.f23596d) {
            this.f23612t = null;
        }
    }

    @Override // androidx.media3.exoplayer.InterfaceC4366i2
    /* renamed from: J */
    public final InterfaceC4370j2 mo19946J() {
        return this;
    }

    /* renamed from: b0 */
    public void mo19960b0() {
    }

    /* renamed from: d0 */
    public void mo19797d0() {
    }

    /* renamed from: f0 */
    public void mo19801f0() {
    }

    /* renamed from: g0 */
    public void mo19803g0() throws ExoPlaybackException {
    }

    /* renamed from: h0 */
    public void mo19804h0() {
    }

    /* renamed from: j0 */
    public void m19966j0(AbstractC23998b0 abstractC23998b0) {
    }

    /* renamed from: a0 */
    public void mo19794a0(boolean z14, boolean z15) throws ExoPlaybackException {
    }

    @Override // androidx.media3.exoplayer.C4347g2.b
    /* renamed from: n */
    public void mo790n(int i14, Object obj) throws ExoPlaybackException {
    }

    /* renamed from: i0 */
    public void mo789i0(C4165a[] c4165aArr, long j14, long j15, InterfaceC4434l.b bVar) throws ExoPlaybackException {
    }
}
