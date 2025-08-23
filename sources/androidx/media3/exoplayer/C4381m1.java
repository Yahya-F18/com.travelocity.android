package androidx.media3.exoplayer;

import androidx.media3.common.util.C4176a;
import androidx.media3.common.util.C4203p;
import androidx.media3.exoplayer.C4373k1;
import androidx.media3.exoplayer.source.C4424b;
import androidx.media3.exoplayer.source.InterfaceC4433k;
import androidx.media3.exoplayer.source.InterfaceC4434l;
import p200e5.AbstractC23998b0;
import p632u5.C74788i0;
import p632u5.C74791l;
import p632u5.InterfaceC74776c0;
import p728x5.AbstractC81580d0;
import p728x5.C81582e0;
import p728x5.InterfaceC81602y;
import p765y5.InterfaceC84841b;

/* compiled from: MediaPeriodHolder.java */
/* renamed from: androidx.media3.exoplayer.m1 */
/* loaded from: classes.dex */
public final class C4381m1 {

    /* renamed from: a */
    public final InterfaceC4433k f24186a;

    /* renamed from: b */
    public final Object f24187b;

    /* renamed from: c */
    public final InterfaceC74776c0[] f24188c;

    /* renamed from: d */
    public boolean f24189d;

    /* renamed from: e */
    public boolean f24190e;

    /* renamed from: f */
    public C4399n1 f24191f;

    /* renamed from: g */
    public boolean f24192g;

    /* renamed from: h */
    public final boolean[] f24193h;

    /* renamed from: i */
    public final InterfaceC4370j2[] f24194i;

    /* renamed from: j */
    public final AbstractC81580d0 f24195j;

    /* renamed from: k */
    public final C4339e2 f24196k;

    /* renamed from: l */
    public C4381m1 f24197l;

    /* renamed from: m */
    public C74788i0 f24198m;

    /* renamed from: n */
    public C81582e0 f24199n;

    /* renamed from: o */
    public long f24200o;

    /* compiled from: MediaPeriodHolder.java */
    /* renamed from: androidx.media3.exoplayer.m1$a */
    public interface a {
        /* renamed from: a */
        C4381m1 mo20191a(C4399n1 c4399n1, long j14);
    }

    public C4381m1(InterfaceC4370j2[] interfaceC4370j2Arr, long j14, AbstractC81580d0 abstractC81580d0, InterfaceC84841b interfaceC84841b, C4339e2 c4339e2, C4399n1 c4399n1, C81582e0 c81582e0) {
        this.f24194i = interfaceC4370j2Arr;
        this.f24200o = j14;
        this.f24195j = abstractC81580d0;
        this.f24196k = c4339e2;
        InterfaceC4434l.b bVar = c4399n1.f24328a;
        this.f24187b = bVar.f24597a;
        this.f24191f = c4399n1;
        this.f24198m = C74788i0.f302371d;
        this.f24199n = c81582e0;
        this.f24188c = new InterfaceC74776c0[interfaceC4370j2Arr.length];
        this.f24193h = new boolean[interfaceC4370j2Arr.length];
        this.f24186a = m20600e(bVar, c4339e2, interfaceC84841b, c4399n1.f24329b, c4399n1.f24331d);
    }

    /* renamed from: e */
    public static InterfaceC4433k m20600e(InterfaceC4434l.b bVar, C4339e2 c4339e2, InterfaceC84841b interfaceC84841b, long j14, long j15) {
        InterfaceC4433k interfaceC4433kM20154h = c4339e2.m20154h(bVar, interfaceC84841b, j14);
        return j15 != -9223372036854775807L ? new C4424b(interfaceC4433kM20154h, true, 0L, j15) : interfaceC4433kM20154h;
    }

    /* renamed from: u */
    public static void m20601u(C4339e2 c4339e2, InterfaceC4433k interfaceC4433k) {
        try {
            if (interfaceC4433k instanceof C4424b) {
                c4339e2.m20167z(((C4424b) interfaceC4433k).f24511d);
            } else {
                c4339e2.m20167z(interfaceC4433k);
            }
        } catch (RuntimeException e14) {
            C4203p.m19338d("MediaPeriodHolder", "Period release failed.", e14);
        }
    }

    /* renamed from: A */
    public void m20602A() {
        InterfaceC4433k interfaceC4433k = this.f24186a;
        if (interfaceC4433k instanceof C4424b) {
            long j14 = this.f24191f.f24331d;
            if (j14 == -9223372036854775807L) {
                j14 = Long.MIN_VALUE;
            }
            ((C4424b) interfaceC4433k).m21081v(0L, j14);
        }
    }

    /* renamed from: a */
    public long m20603a(C81582e0 c81582e0, long j14, boolean z14) {
        return m20604b(c81582e0, j14, z14, new boolean[this.f24194i.length]);
    }

    /* renamed from: b */
    public long m20604b(C81582e0 c81582e0, long j14, boolean z14, boolean[] zArr) {
        int i14 = 0;
        while (true) {
            boolean z15 = true;
            if (i14 >= c81582e0.f337216a) {
                break;
            }
            boolean[] zArr2 = this.f24193h;
            if (z14 || !c81582e0.m258322b(this.f24199n, i14)) {
                z15 = false;
            }
            zArr2[i14] = z15;
            i14++;
        }
        m20608g(this.f24188c);
        m20607f();
        this.f24199n = c81582e0;
        m20609h();
        long jMo21076p = this.f24186a.mo21076p(c81582e0.f337218c, this.f24193h, this.f24188c, zArr, j14);
        m20605c(this.f24188c);
        this.f24190e = false;
        int i15 = 0;
        while (true) {
            InterfaceC74776c0[] interfaceC74776c0Arr = this.f24188c;
            if (i15 >= interfaceC74776c0Arr.length) {
                return jMo21076p;
            }
            if (interfaceC74776c0Arr[i15] != null) {
                C4176a.m19076g(c81582e0.m258323c(i15));
                if (this.f24194i[i15].mo19964i() != -2) {
                    this.f24190e = true;
                }
            } else {
                C4176a.m19076g(c81582e0.f337218c[i15] == null);
            }
            i15++;
        }
    }

    /* renamed from: c */
    public final void m20605c(InterfaceC74776c0[] interfaceC74776c0Arr) {
        int i14 = 0;
        while (true) {
            InterfaceC4370j2[] interfaceC4370j2Arr = this.f24194i;
            if (i14 >= interfaceC4370j2Arr.length) {
                return;
            }
            if (interfaceC4370j2Arr[i14].mo19964i() == -2 && this.f24199n.m258323c(i14)) {
                interfaceC74776c0Arr[i14] = new C74791l();
            }
            i14++;
        }
    }

    /* renamed from: d */
    public void m20606d(long j14, float f14, long j15) {
        C4176a.m19076g(m20619r());
        this.f24186a.mo21067d(new C4373k1.b().m20598f(m20625y(j14)).m20599g(f14).m20597e(j15).m20596d());
    }

    /* renamed from: f */
    public final void m20607f() {
        if (!m20619r()) {
            return;
        }
        int i14 = 0;
        while (true) {
            C81582e0 c81582e0 = this.f24199n;
            if (i14 >= c81582e0.f337216a) {
                return;
            }
            boolean zM258323c = c81582e0.m258323c(i14);
            InterfaceC81602y interfaceC81602y = this.f24199n.f337218c[i14];
            if (zM258323c && interfaceC81602y != null) {
                interfaceC81602y.mo21188c();
            }
            i14++;
        }
    }

    /* renamed from: g */
    public final void m20608g(InterfaceC74776c0[] interfaceC74776c0Arr) {
        int i14 = 0;
        while (true) {
            InterfaceC4370j2[] interfaceC4370j2Arr = this.f24194i;
            if (i14 >= interfaceC4370j2Arr.length) {
                return;
            }
            if (interfaceC4370j2Arr[i14].mo19964i() == -2) {
                interfaceC74776c0Arr[i14] = null;
            }
            i14++;
        }
    }

    /* renamed from: h */
    public final void m20609h() {
        if (!m20619r()) {
            return;
        }
        int i14 = 0;
        while (true) {
            C81582e0 c81582e0 = this.f24199n;
            if (i14 >= c81582e0.f337216a) {
                return;
            }
            boolean zM258323c = c81582e0.m258323c(i14);
            InterfaceC81602y interfaceC81602y = this.f24199n.f337218c[i14];
            if (zM258323c && interfaceC81602y != null) {
                interfaceC81602y.mo21194i();
            }
            i14++;
        }
    }

    /* renamed from: i */
    public long m20610i() {
        if (!this.f24189d) {
            return this.f24191f.f24329b;
        }
        long jMo21065b = this.f24190e ? this.f24186a.mo21065b() : Long.MIN_VALUE;
        return jMo21065b == Long.MIN_VALUE ? this.f24191f.f24332e : jMo21065b;
    }

    /* renamed from: j */
    public C4381m1 m20611j() {
        return this.f24197l;
    }

    /* renamed from: k */
    public long m20612k() {
        if (this.f24189d) {
            return this.f24186a.mo21068e();
        }
        return 0L;
    }

    /* renamed from: l */
    public long m20613l() {
        return this.f24200o;
    }

    /* renamed from: m */
    public long m20614m() {
        return this.f24191f.f24329b + this.f24200o;
    }

    /* renamed from: n */
    public C74788i0 m20615n() {
        return this.f24198m;
    }

    /* renamed from: o */
    public C81582e0 m20616o() {
        return this.f24199n;
    }

    /* renamed from: p */
    public void m20617p(float f14, AbstractC23998b0 abstractC23998b0) throws ExoPlaybackException {
        this.f24189d = true;
        this.f24198m = this.f24186a.mo21072l();
        C81582e0 c81582e0M20622v = m20622v(f14, abstractC23998b0);
        C4399n1 c4399n1 = this.f24191f;
        long jMax = c4399n1.f24329b;
        long j14 = c4399n1.f24332e;
        if (j14 != -9223372036854775807L && jMax >= j14) {
            jMax = Math.max(0L, j14 - 1);
        }
        long jM20603a = m20603a(c81582e0M20622v, jMax, false);
        long j15 = this.f24200o;
        C4399n1 c4399n12 = this.f24191f;
        this.f24200o = j15 + (c4399n12.f24329b - jM20603a);
        this.f24191f = c4399n12.m20818b(jM20603a);
    }

    /* renamed from: q */
    public boolean m20618q() {
        if (this.f24189d) {
            return !this.f24190e || this.f24186a.mo21065b() == Long.MIN_VALUE;
        }
        return false;
    }

    /* renamed from: r */
    public final boolean m20619r() {
        return this.f24197l == null;
    }

    /* renamed from: s */
    public void m20620s(long j14) {
        C4176a.m19076g(m20619r());
        if (this.f24189d) {
            this.f24186a.mo21066c(m20625y(j14));
        }
    }

    /* renamed from: t */
    public void m20621t() {
        m20607f();
        m20601u(this.f24196k, this.f24186a);
    }

    /* renamed from: v */
    public C81582e0 m20622v(float f14, AbstractC23998b0 abstractC23998b0) throws ExoPlaybackException {
        C81582e0 c81582e0Mo258296k = this.f24195j.mo258296k(this.f24194i, m20615n(), this.f24191f.f24328a, abstractC23998b0);
        for (InterfaceC81602y interfaceC81602y : c81582e0Mo258296k.f337218c) {
            if (interfaceC81602y != null) {
                interfaceC81602y.mo21202q(f14);
            }
        }
        return c81582e0Mo258296k;
    }

    /* renamed from: w */
    public void m20623w(C4381m1 c4381m1) {
        if (c4381m1 == this.f24197l) {
            return;
        }
        m20607f();
        this.f24197l = c4381m1;
        m20609h();
    }

    /* renamed from: x */
    public void m20624x(long j14) {
        this.f24200o = j14;
    }

    /* renamed from: y */
    public long m20625y(long j14) {
        return j14 - m20613l();
    }

    /* renamed from: z */
    public long m20626z(long j14) {
        return j14 + m20613l();
    }
}
