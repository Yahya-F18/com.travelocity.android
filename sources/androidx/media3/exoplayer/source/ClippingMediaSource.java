package androidx.media3.exoplayer.source;

import androidx.media3.common.util.C4176a;
import androidx.media3.common.util.C4197k0;
import androidx.media3.exoplayer.source.InterfaceC4434l;
import java.io.IOException;
import java.util.ArrayList;
import p200e5.AbstractC23998b0;
import p632u5.AbstractC74792m;
import p765y5.InterfaceC84841b;

/* loaded from: classes.dex */
public final class ClippingMediaSource extends AbstractC4447y {

    /* renamed from: m */
    public final long f24472m;

    /* renamed from: n */
    public final long f24473n;

    /* renamed from: o */
    public final boolean f24474o;

    /* renamed from: p */
    public final boolean f24475p;

    /* renamed from: q */
    public final boolean f24476q;

    /* renamed from: r */
    public final ArrayList<C4424b> f24477r;

    /* renamed from: s */
    public final AbstractC23998b0.c f24478s;

    /* renamed from: t */
    public C4421a f24479t;

    /* renamed from: u */
    public IllegalClippingException f24480u;

    /* renamed from: v */
    public long f24481v;

    /* renamed from: w */
    public long f24482w;

    public static final class IllegalClippingException extends IOException {

        /* renamed from: d */
        public final int f24483d;

        public IllegalClippingException(int i14) {
            super("Illegal clipping: " + m21040a(i14));
            this.f24483d = i14;
        }

        /* renamed from: a */
        public static String m21040a(int i14) {
            return i14 != 0 ? i14 != 1 ? i14 != 2 ? "unknown" : "start exceeds end" : "not seekable to start" : "invalid period count";
        }
    }

    /* renamed from: androidx.media3.exoplayer.source.ClippingMediaSource$a */
    public static final class C4421a extends AbstractC74792m {

        /* renamed from: g */
        public final long f24484g;

        /* renamed from: h */
        public final long f24485h;

        /* renamed from: i */
        public final long f24486i;

        /* renamed from: j */
        public final boolean f24487j;

        public C4421a(AbstractC23998b0 abstractC23998b0, long j14, long j15) throws IllegalClippingException {
            super(abstractC23998b0);
            boolean z14 = false;
            if (abstractC23998b0.mo20393i() != 1) {
                throw new IllegalClippingException(0);
            }
            AbstractC23998b0.c cVarM70500n = abstractC23998b0.m70500n(0, new AbstractC23998b0.c());
            long jMax = Math.max(0L, j14);
            if (!cVarM70500n.f84304l && jMax != 0 && !cVarM70500n.f84300h) {
                throw new IllegalClippingException(1);
            }
            long jMax2 = j15 == Long.MIN_VALUE ? cVarM70500n.f84306n : Math.max(0L, j15);
            long j16 = cVarM70500n.f84306n;
            if (j16 != -9223372036854775807L) {
                jMax2 = jMax2 > j16 ? j16 : jMax2;
                if (jMax > jMax2) {
                    throw new IllegalClippingException(2);
                }
            }
            this.f24484g = jMax;
            this.f24485h = jMax2;
            this.f24486i = jMax2 == -9223372036854775807L ? -9223372036854775807L : jMax2 - jMax;
            if (cVarM70500n.f84301i && (jMax2 == -9223372036854775807L || (j16 != -9223372036854775807L && jMax2 == j16))) {
                z14 = true;
            }
            this.f24487j = z14;
        }

        @Override // p632u5.AbstractC74792m, p200e5.AbstractC23998b0
        /* renamed from: g */
        public AbstractC23998b0.b mo19574g(int i14, AbstractC23998b0.b bVar, boolean z14) {
            this.f302380f.mo19574g(0, bVar, z14);
            long jM70516n = bVar.m70516n() - this.f24484g;
            long j14 = this.f24486i;
            return bVar.m70521s(bVar.f84269a, bVar.f84270b, 0, j14 != -9223372036854775807L ? j14 - jM70516n : -9223372036854775807L, jM70516n);
        }

        @Override // p632u5.AbstractC74792m, p200e5.AbstractC23998b0
        /* renamed from: o */
        public AbstractC23998b0.c mo19578o(int i14, AbstractC23998b0.c cVar, long j14) {
            this.f302380f.mo19578o(0, cVar, 0L);
            long j15 = cVar.f84309q;
            long j16 = this.f24484g;
            cVar.f84309q = j15 + j16;
            cVar.f84306n = this.f24486i;
            cVar.f84301i = this.f24487j;
            long j17 = cVar.f84305m;
            if (j17 != -9223372036854775807L) {
                long jMax = Math.max(j17, j16);
                cVar.f84305m = jMax;
                long j18 = this.f24485h;
                if (j18 != -9223372036854775807L) {
                    jMax = Math.min(jMax, j18);
                }
                cVar.f84305m = jMax - this.f24484g;
            }
            long jM19307x1 = C4197k0.m19307x1(this.f24484g);
            long j19 = cVar.f84297e;
            if (j19 != -9223372036854775807L) {
                cVar.f84297e = j19 + jM19307x1;
            }
            long j24 = cVar.f84298f;
            if (j24 != -9223372036854775807L) {
                cVar.f84298f = j24 + jM19307x1;
            }
            return cVar;
        }
    }

    public ClippingMediaSource(InterfaceC4434l interfaceC4434l, long j14, long j15, boolean z14, boolean z15, boolean z16) {
        super((InterfaceC4434l) C4176a.m19074e(interfaceC4434l));
        C4176a.m19070a(j14 >= 0);
        this.f24472m = j14;
        this.f24473n = j15;
        this.f24474o = z14;
        this.f24475p = z15;
        this.f24476q = z16;
        this.f24477r = new ArrayList<>();
        this.f24478s = new AbstractC23998b0.c();
    }

    @Override // androidx.media3.exoplayer.source.AbstractC4425c, androidx.media3.exoplayer.source.AbstractC4423a
    /* renamed from: B */
    public void mo20398B() {
        super.mo20398B();
        this.f24480u = null;
        this.f24479t = null;
    }

    @Override // androidx.media3.exoplayer.source.AbstractC4447y
    /* renamed from: O */
    public void mo21038O(AbstractC23998b0 abstractC23998b0) {
        if (this.f24480u != null) {
            return;
        }
        m21039S(abstractC23998b0);
    }

    /* renamed from: S */
    public final void m21039S(AbstractC23998b0 abstractC23998b0) {
        long j14;
        abstractC23998b0.m70500n(0, this.f24478s);
        long jM70527e = this.f24478s.m70527e();
        if (this.f24479t == null || this.f24477r.isEmpty() || this.f24475p) {
            j14 = this.f24472m;
            long j15 = this.f24473n;
            if (this.f24476q) {
                long jM70525c = this.f24478s.m70525c();
                j14 += jM70525c;
                j15 += jM70525c;
            }
            this.f24481v = jM70527e + j14;
            this.f24482w = this.f24473n != Long.MIN_VALUE ? jM70527e + j15 : Long.MIN_VALUE;
            int size = this.f24477r.size();
            for (int i14 = 0; i14 < size; i14++) {
                this.f24477r.get(i14).m21081v(this.f24481v, this.f24482w);
            }
            j = j15;
        } else {
            j14 = this.f24481v - jM70527e;
            if (this.f24473n != Long.MIN_VALUE) {
                j = this.f24482w - jM70527e;
            }
        }
        try {
            C4421a c4421a = new C4421a(abstractC23998b0, j14, j);
            this.f24479t = c4421a;
            m21047A(c4421a);
        } catch (IllegalClippingException e14) {
            this.f24480u = e14;
            for (int i15 = 0; i15 < this.f24477r.size(); i15++) {
                this.f24477r.get(i15).m21079s(this.f24480u);
            }
        }
    }

    @Override // androidx.media3.exoplayer.source.InterfaceC4434l
    /* renamed from: d */
    public void mo20405d(InterfaceC4433k interfaceC4433k) {
        C4176a.m19076g(this.f24477r.remove(interfaceC4433k));
        this.f24790k.mo20405d(((C4424b) interfaceC4433k).f24511d);
        if (!this.f24477r.isEmpty() || this.f24475p) {
            return;
        }
        m21039S(((C4421a) C4176a.m19074e(this.f24479t)).f302380f);
    }

    @Override // androidx.media3.exoplayer.source.AbstractC4425c, androidx.media3.exoplayer.source.InterfaceC4434l
    /* renamed from: f */
    public void mo20406f() throws IOException {
        IllegalClippingException illegalClippingException = this.f24480u;
        if (illegalClippingException != null) {
            throw illegalClippingException;
        }
        super.mo20406f();
    }

    @Override // androidx.media3.exoplayer.source.InterfaceC4434l
    /* renamed from: q */
    public InterfaceC4433k mo20409q(InterfaceC4434l.b bVar, InterfaceC84841b interfaceC84841b, long j14) {
        C4424b c4424b = new C4424b(this.f24790k.mo20409q(bVar, interfaceC84841b, j14), this.f24474o, this.f24481v, this.f24482w);
        this.f24477r.add(c4424b);
        return c4424b;
    }
}
