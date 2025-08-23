package androidx.media3.exoplayer;

import android.os.SystemClock;
import androidx.media3.common.util.C4197k0;
import p200e5.C24023t;
import qm3.C62657g;

/* compiled from: DefaultLivePlaybackSpeedControl.java */
/* renamed from: androidx.media3.exoplayer.g */
/* loaded from: classes.dex */
public final class C4344g implements InterfaceC4365i1 {

    /* renamed from: a */
    public final float f23790a;

    /* renamed from: b */
    public final float f23791b;

    /* renamed from: c */
    public final long f23792c;

    /* renamed from: d */
    public final float f23793d;

    /* renamed from: e */
    public final long f23794e;

    /* renamed from: f */
    public final long f23795f;

    /* renamed from: g */
    public final float f23796g;

    /* renamed from: h */
    public long f23797h;

    /* renamed from: i */
    public long f23798i;

    /* renamed from: j */
    public long f23799j;

    /* renamed from: k */
    public long f23800k;

    /* renamed from: l */
    public long f23801l;

    /* renamed from: m */
    public long f23802m;

    /* renamed from: n */
    public float f23803n;

    /* renamed from: o */
    public float f23804o;

    /* renamed from: p */
    public float f23805p;

    /* renamed from: q */
    public long f23806q;

    /* renamed from: r */
    public long f23807r;

    /* renamed from: s */
    public long f23808s;

    /* compiled from: DefaultLivePlaybackSpeedControl.java */
    /* renamed from: androidx.media3.exoplayer.g$b */
    public static final class b {

        /* renamed from: a */
        public float f23809a = 0.97f;

        /* renamed from: b */
        public float f23810b = 1.03f;

        /* renamed from: c */
        public long f23811c = 1000;

        /* renamed from: d */
        public float f23812d = 1.0E-7f;

        /* renamed from: e */
        public long f23813e = C4197k0.m19219R0(20);

        /* renamed from: f */
        public long f23814f = C4197k0.m19219R0(500);

        /* renamed from: g */
        public float f23815g = 0.999f;

        /* renamed from: a */
        public C4344g m20216a() {
            return new C4344g(this.f23809a, this.f23810b, this.f23811c, this.f23812d, this.f23813e, this.f23814f, this.f23815g);
        }
    }

    /* renamed from: h */
    public static long m20207h(long j14, long j15, float f14) {
        return (long) ((j14 * f14) + ((1.0f - f14) * j15));
    }

    @Override // androidx.media3.exoplayer.InterfaceC4365i1
    /* renamed from: a */
    public float mo20208a(long j14, long j15) {
        if (this.f23797h == -9223372036854775807L) {
            return 1.0f;
        }
        m20215i(j14, j15);
        if (this.f23806q != -9223372036854775807L && SystemClock.elapsedRealtime() - this.f23806q < this.f23792c) {
            return this.f23805p;
        }
        this.f23806q = SystemClock.elapsedRealtime();
        m20213f(j14);
        long j16 = j14 - this.f23802m;
        if (Math.abs(j16) < this.f23794e) {
            this.f23805p = 1.0f;
        } else {
            this.f23805p = C4197k0.m19278o((this.f23793d * j16) + 1.0f, this.f23804o, this.f23803n);
        }
        return this.f23805p;
    }

    @Override // androidx.media3.exoplayer.InterfaceC4365i1
    /* renamed from: b */
    public long mo20209b() {
        return this.f23802m;
    }

    @Override // androidx.media3.exoplayer.InterfaceC4365i1
    /* renamed from: c */
    public void mo20210c(C24023t.g gVar) {
        this.f23797h = C4197k0.m19219R0(gVar.f84642a);
        this.f23800k = C4197k0.m19219R0(gVar.f84643b);
        this.f23801l = C4197k0.m19219R0(gVar.f84644c);
        float f14 = gVar.f84645d;
        if (f14 == -3.4028235E38f) {
            f14 = this.f23790a;
        }
        this.f23804o = f14;
        float f15 = gVar.f84646e;
        if (f15 == -3.4028235E38f) {
            f15 = this.f23791b;
        }
        this.f23803n = f15;
        if (f14 == 1.0f && f15 == 1.0f) {
            this.f23797h = -9223372036854775807L;
        }
        m20214g();
    }

    @Override // androidx.media3.exoplayer.InterfaceC4365i1
    /* renamed from: d */
    public void mo20211d() {
        long j14 = this.f23802m;
        if (j14 == -9223372036854775807L) {
            return;
        }
        long j15 = j14 + this.f23795f;
        this.f23802m = j15;
        long j16 = this.f23801l;
        if (j16 != -9223372036854775807L && j15 > j16) {
            this.f23802m = j16;
        }
        this.f23806q = -9223372036854775807L;
    }

    @Override // androidx.media3.exoplayer.InterfaceC4365i1
    /* renamed from: e */
    public void mo20212e(long j14) {
        this.f23798i = j14;
        m20214g();
    }

    /* renamed from: f */
    public final void m20213f(long j14) {
        long j15 = this.f23807r + (this.f23808s * 3);
        if (this.f23802m > j15) {
            float fM19219R0 = C4197k0.m19219R0(this.f23792c);
            this.f23802m = C62657g.m194992b(j15, this.f23799j, this.f23802m - (((long) ((this.f23805p - 1.0f) * fM19219R0)) + ((long) ((this.f23803n - 1.0f) * fM19219R0))));
            return;
        }
        long jM19284q = C4197k0.m19284q(j14 - ((long) (Math.max(0.0f, this.f23805p - 1.0f) / this.f23793d)), this.f23802m, j15);
        this.f23802m = jM19284q;
        long j16 = this.f23801l;
        if (j16 == -9223372036854775807L || jM19284q <= j16) {
            return;
        }
        this.f23802m = j16;
    }

    /* renamed from: g */
    public final void m20214g() {
        long j14;
        long j15 = this.f23797h;
        if (j15 != -9223372036854775807L) {
            j14 = this.f23798i;
            if (j14 == -9223372036854775807L) {
                long j16 = this.f23800k;
                if (j16 != -9223372036854775807L && j15 < j16) {
                    j15 = j16;
                }
                j14 = this.f23801l;
                if (j14 == -9223372036854775807L || j15 <= j14) {
                    j14 = j15;
                }
            }
        } else {
            j14 = -9223372036854775807L;
        }
        if (this.f23799j == j14) {
            return;
        }
        this.f23799j = j14;
        this.f23802m = j14;
        this.f23807r = -9223372036854775807L;
        this.f23808s = -9223372036854775807L;
        this.f23806q = -9223372036854775807L;
    }

    /* renamed from: i */
    public final void m20215i(long j14, long j15) {
        long j16 = j14 - j15;
        long j17 = this.f23807r;
        if (j17 == -9223372036854775807L) {
            this.f23807r = j16;
            this.f23808s = 0L;
        } else {
            long jMax = Math.max(j16, m20207h(j17, j16, this.f23796g));
            this.f23807r = jMax;
            this.f23808s = m20207h(this.f23808s, Math.abs(j16 - jMax), this.f23796g);
        }
    }

    public C4344g(float f14, float f15, long j14, float f16, long j15, long j16, float f17) {
        this.f23790a = f14;
        this.f23791b = f15;
        this.f23792c = j14;
        this.f23793d = f16;
        this.f23794e = j15;
        this.f23795f = j16;
        this.f23796g = f17;
        this.f23797h = -9223372036854775807L;
        this.f23798i = -9223372036854775807L;
        this.f23800k = -9223372036854775807L;
        this.f23801l = -9223372036854775807L;
        this.f23804o = f14;
        this.f23803n = f15;
        this.f23805p = 1.0f;
        this.f23806q = -9223372036854775807L;
        this.f23799j = -9223372036854775807L;
        this.f23802m = -9223372036854775807L;
        this.f23807r = -9223372036854775807L;
        this.f23808s = -9223372036854775807L;
    }
}
