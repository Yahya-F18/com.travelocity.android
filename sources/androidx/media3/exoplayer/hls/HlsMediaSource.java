package androidx.media3.exoplayer.hls;

import android.os.Looper;
import androidx.media3.common.StreamKey;
import androidx.media3.common.util.C4176a;
import androidx.media3.common.util.C4197k0;
import androidx.media3.datasource.InterfaceC4223a;
import androidx.media3.exoplayer.drm.C4326a;
import androidx.media3.exoplayer.drm.InterfaceC4328c;
import androidx.media3.exoplayer.hls.playlist.C4360a;
import androidx.media3.exoplayer.hls.playlist.C4361b;
import androidx.media3.exoplayer.hls.playlist.C4362c;
import androidx.media3.exoplayer.hls.playlist.HlsPlaylistTracker;
import androidx.media3.exoplayer.source.AbstractC4423a;
import androidx.media3.exoplayer.source.InterfaceC4433k;
import androidx.media3.exoplayer.source.InterfaceC4434l;
import androidx.media3.exoplayer.source.InterfaceC4435m;
import androidx.media3.exoplayer.source.InterfaceC4436n;
import androidx.media3.exoplayer.upstream.C4461a;
import androidx.media3.exoplayer.upstream.InterfaceC4462b;
import java.io.IOException;
import java.util.List;
import p200e5.C24023t;
import p200e5.C24024u;
import p336j5.InterfaceC36146o;
import p440n5.InterfaceC53706q;
import p465o5.C56986c;
import p465o5.C56992i;
import p465o5.C56996m;
import p465o5.InterfaceC56990g;
import p465o5.InterfaceC56991h;
import p505p5.C59478a;
import p505p5.C59481d;
import p505p5.InterfaceC59483f;
import p632u5.C74779e;
import p632u5.C74780e0;
import p632u5.InterfaceC74777d;
import p664v6.InterfaceC77309r;
import p765y5.C84844e;
import p765y5.InterfaceC84841b;

/* loaded from: classes.dex */
public final class HlsMediaSource extends AbstractC4423a implements HlsPlaylistTracker.InterfaceC4359c {

    /* renamed from: h */
    public final InterfaceC56991h f23938h;

    /* renamed from: i */
    public final InterfaceC56990g f23939i;

    /* renamed from: j */
    public final InterfaceC74777d f23940j;

    /* renamed from: k */
    public final InterfaceC4328c f23941k;

    /* renamed from: l */
    public final InterfaceC4462b f23942l;

    /* renamed from: m */
    public final boolean f23943m;

    /* renamed from: n */
    public final int f23944n;

    /* renamed from: o */
    public final boolean f23945o;

    /* renamed from: p */
    public final HlsPlaylistTracker f23946p;

    /* renamed from: q */
    public final long f23947q;

    /* renamed from: r */
    public final long f23948r;

    /* renamed from: s */
    public C24023t.g f23949s;

    /* renamed from: t */
    public InterfaceC36146o f23950t;

    /* renamed from: u */
    public C24023t f23951u;

    public static final class Factory implements InterfaceC4436n {

        /* renamed from: p */
        public static final /* synthetic */ int f23952p = 0;

        /* renamed from: c */
        public final InterfaceC56990g f23953c;

        /* renamed from: d */
        public InterfaceC56991h f23954d;

        /* renamed from: e */
        public InterfaceC59483f f23955e;

        /* renamed from: f */
        public HlsPlaylistTracker.InterfaceC4357a f23956f;

        /* renamed from: g */
        public InterfaceC74777d f23957g;

        /* renamed from: h */
        public C84844e.a f23958h;

        /* renamed from: i */
        public InterfaceC53706q f23959i;

        /* renamed from: j */
        public InterfaceC4462b f23960j;

        /* renamed from: k */
        public boolean f23961k;

        /* renamed from: l */
        public int f23962l;

        /* renamed from: m */
        public boolean f23963m;

        /* renamed from: n */
        public long f23964n;

        /* renamed from: o */
        public long f23965o;

        public Factory(InterfaceC4223a.a aVar) {
            this(new C56986c(aVar));
        }

        @Override // androidx.media3.exoplayer.source.InterfaceC4434l.a
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public HlsMediaSource mo20414d(C24023t c24023t) {
            C4176a.m19074e(c24023t.f84565b);
            InterfaceC59483f c59481d = this.f23955e;
            List<StreamKey> list = c24023t.f84565b.f84664d;
            if (!list.isEmpty()) {
                c59481d = new C59481d(c59481d, list);
            }
            C84844e.a aVar = this.f23958h;
            if (aVar != null) {
                aVar.m267024a(c24023t);
            }
            InterfaceC56990g interfaceC56990g = this.f23953c;
            InterfaceC56991h interfaceC56991h = this.f23954d;
            InterfaceC74777d interfaceC74777d = this.f23957g;
            InterfaceC4328c interfaceC4328cMo20063a = this.f23959i.mo20063a(c24023t);
            InterfaceC4462b interfaceC4462b = this.f23960j;
            return new HlsMediaSource(c24023t, interfaceC56990g, interfaceC56991h, interfaceC74777d, null, interfaceC4328cMo20063a, interfaceC4462b, this.f23956f.mo20470a(this.f23953c, interfaceC4462b, c59481d), this.f23964n, this.f23961k, this.f23962l, this.f23963m, this.f23965o);
        }

        @Override // androidx.media3.exoplayer.source.InterfaceC4434l.a
        /* renamed from: h, reason: merged with bridge method [inline-methods] */
        public Factory mo20412b(boolean z14) {
            this.f23954d.mo177667b(z14);
            return this;
        }

        @Override // androidx.media3.exoplayer.source.InterfaceC4434l.a
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public Factory mo20415e(C84844e.a aVar) {
            this.f23958h = (C84844e.a) C4176a.m19074e(aVar);
            return this;
        }

        @Override // androidx.media3.exoplayer.source.InterfaceC4434l.a
        /* renamed from: j, reason: merged with bridge method [inline-methods] */
        public Factory mo20416f(InterfaceC53706q interfaceC53706q) {
            this.f23959i = (InterfaceC53706q) C4176a.m19075f(interfaceC53706q, "MediaSource.Factory#setDrmSessionManagerProvider no longer handles null by instantiating a new DefaultDrmSessionManagerProvider. Explicitly construct and pass an instance in order to retain the old behavior.");
            return this;
        }

        @Override // androidx.media3.exoplayer.source.InterfaceC4434l.a
        /* renamed from: k, reason: merged with bridge method [inline-methods] */
        public Factory mo20413c(InterfaceC4462b interfaceC4462b) {
            this.f23960j = (InterfaceC4462b) C4176a.m19075f(interfaceC4462b, "MediaSource.Factory#setLoadErrorHandlingPolicy no longer handles null by instantiating a new DefaultLoadErrorHandlingPolicy. Explicitly construct and pass an instance in order to retain the old behavior.");
            return this;
        }

        @Override // androidx.media3.exoplayer.source.InterfaceC4434l.a
        /* renamed from: l, reason: merged with bridge method [inline-methods] */
        public Factory mo20411a(InterfaceC77309r.a aVar) {
            this.f23954d.mo177666a((InterfaceC77309r.a) C4176a.m19074e(aVar));
            return this;
        }

        public Factory(InterfaceC56990g interfaceC56990g) {
            this.f23953c = (InterfaceC56990g) C4176a.m19074e(interfaceC56990g);
            this.f23959i = new C4326a();
            this.f23955e = new C59478a();
            this.f23956f = C4360a.f24034s;
            this.f23954d = InterfaceC56991h.f225809a;
            this.f23960j = new C4461a();
            this.f23957g = new C74779e();
            this.f23962l = 1;
            this.f23964n = -9223372036854775807L;
            this.f23961k = true;
        }
    }

    static {
        C24024u.m70747a("media3.exoplayer.hls");
    }

    /* renamed from: E */
    public static C4361b.b m20395E(List<C4361b.b> list, long j14) {
        C4361b.b bVar = null;
        for (int i14 = 0; i14 < list.size(); i14++) {
            C4361b.b bVar2 = list.get(i14);
            long j15 = bVar2.f24092h;
            if (j15 > j14 || !bVar2.f24081o) {
                if (j15 > j14) {
                    break;
                }
            } else {
                bVar = bVar2;
            }
        }
        return bVar;
    }

    /* renamed from: F */
    public static C4361b.d m20396F(List<C4361b.d> list, long j14) {
        return list.get(C4197k0.m19251f(list, Long.valueOf(j14), true, true));
    }

    /* renamed from: I */
    public static long m20397I(C4361b c4361b, long j14) {
        long j15;
        C4361b.f fVar = c4361b.f24080v;
        long j16 = c4361b.f24063e;
        if (j16 != -9223372036854775807L) {
            j15 = c4361b.f24079u - j16;
        } else {
            long j17 = fVar.f24102d;
            if (j17 == -9223372036854775807L || c4361b.f24072n == -9223372036854775807L) {
                long j18 = fVar.f24101c;
                j15 = j18 != -9223372036854775807L ? j18 : c4361b.f24071m * 3;
            } else {
                j15 = j17;
            }
        }
        return j15 + j14;
    }

    @Override // androidx.media3.exoplayer.source.AbstractC4423a
    /* renamed from: B */
    public void mo20398B() {
        this.f23946p.stop();
        this.f23941k.release();
    }

    /* renamed from: C */
    public final C74780e0 m20399C(C4361b c4361b, long j14, long j15, C56992i c56992i) {
        long jMo20458a = c4361b.f24066h - this.f23946p.mo20458a();
        long j16 = c4361b.f24073o ? jMo20458a + c4361b.f24079u : -9223372036854775807L;
        long jM20401G = m20401G(c4361b);
        long j17 = this.f23949s.f84642a;
        m20403J(c4361b, C4197k0.m19284q(j17 != -9223372036854775807L ? C4197k0.m19219R0(j17) : m20397I(c4361b, jM20401G), jM20401G, c4361b.f24079u + jM20401G));
        return new C74780e0(j14, j15, -9223372036854775807L, j16, c4361b.f24079u, jMo20458a, m20402H(c4361b, jM20401G), true, !c4361b.f24073o, c4361b.f24062d == 2 && c4361b.f24064f, c56992i, mo20404b(), this.f23949s);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x002e  */
    /* renamed from: D */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final p632u5.C74780e0 m20400D(androidx.media3.exoplayer.hls.playlist.C4361b r25, long r26, long r28, p465o5.C56992i r30) {
        /*
            r24 = this;
            r0 = r25
            long r1 = r0.f24063e
            r3 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 == 0) goto L31
            java.util.List<androidx.media3.exoplayer.hls.playlist.b$d> r1 = r0.f24076r
            boolean r1 = r1.isEmpty()
            if (r1 == 0) goto L16
            goto L31
        L16:
            boolean r1 = r0.f24065g
            if (r1 != 0) goto L2e
            long r1 = r0.f24063e
            long r3 = r0.f24079u
            int r3 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r3 != 0) goto L23
            goto L2e
        L23:
            java.util.List<androidx.media3.exoplayer.hls.playlist.b$d> r3 = r0.f24076r
            androidx.media3.exoplayer.hls.playlist.b$d r1 = m20396F(r3, r1)
            long r1 = r1.f24092h
        L2b:
            r16 = r1
            goto L34
        L2e:
            long r1 = r0.f24063e
            goto L2b
        L31:
            r1 = 0
            goto L2b
        L34:
            u5.e0 r3 = new u5.e0
            long r10 = r0.f24079u
            e5.t r22 = r24.mo20404b()
            r23 = 0
            r8 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r14 = 0
            r18 = 1
            r19 = 0
            r20 = 1
            r12 = r10
            r4 = r26
            r6 = r28
            r21 = r30
            r3.<init>(r4, r6, r8, r10, r12, r14, r16, r18, r19, r20, r21, r22, r23)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.exoplayer.hls.HlsMediaSource.m20400D(androidx.media3.exoplayer.hls.playlist.b, long, long, o5.i):u5.e0");
    }

    /* renamed from: G */
    public final long m20401G(C4361b c4361b) {
        if (c4361b.f24074p) {
            return C4197k0.m19219R0(C4197k0.m19261i0(this.f23947q)) - c4361b.m20529e();
        }
        return 0L;
    }

    /* renamed from: H */
    public final long m20402H(C4361b c4361b, long j14) {
        long jM19219R0 = c4361b.f24063e;
        if (jM19219R0 == -9223372036854775807L) {
            jM19219R0 = (c4361b.f24079u + j14) - C4197k0.m19219R0(this.f23949s.f84642a);
        }
        if (c4361b.f24065g) {
            return jM19219R0;
        }
        C4361b.b bVarM20395E = m20395E(c4361b.f24077s, jM19219R0);
        if (bVarM20395E != null) {
            return bVarM20395E.f24092h;
        }
        if (c4361b.f24076r.isEmpty()) {
            return 0L;
        }
        C4361b.d dVarM20396F = m20396F(c4361b.f24076r, jM19219R0);
        C4361b.b bVarM20395E2 = m20395E(dVarM20396F.f24087p, jM19219R0);
        return bVarM20395E2 != null ? bVarM20395E2.f24092h : dVarM20396F.f24092h;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x002a  */
    /* renamed from: J */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m20403J(androidx.media3.exoplayer.hls.playlist.C4361b r5, long r6) {
        /*
            r4 = this;
            e5.t r0 = r4.mo20404b()
            e5.t$g r0 = r0.f84567d
            float r1 = r0.f84645d
            r2 = -8388609(0xffffffffff7fffff, float:-3.4028235E38)
            int r1 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r1 != 0) goto L2a
            float r0 = r0.f84646e
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto L2a
            androidx.media3.exoplayer.hls.playlist.b$f r5 = r5.f24080v
            long r0 = r5.f24101c
            r2 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto L2a
            long r0 = r5.f24102d
            int r5 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r5 != 0) goto L2a
            r5 = 1
            goto L2b
        L2a:
            r5 = 0
        L2b:
            e5.t$g$a r0 = new e5.t$g$a
            r0.<init>()
            long r6 = androidx.media3.common.util.C4197k0.m19307x1(r6)
            e5.t$g$a r6 = r0.m70728k(r6)
            r7 = 1065353216(0x3f800000, float:1.0)
            if (r5 == 0) goto L3e
            r0 = r7
            goto L42
        L3e:
            e5.t$g r0 = r4.f23949s
            float r0 = r0.f84645d
        L42:
            e5.t$g$a r6 = r6.m70727j(r0)
            if (r5 == 0) goto L49
            goto L4d
        L49:
            e5.t$g r5 = r4.f23949s
            float r7 = r5.f84646e
        L4d:
            e5.t$g$a r5 = r6.m70725h(r7)
            e5.t$g r5 = r5.m70723f()
            r4.f23949s = r5
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.exoplayer.hls.HlsMediaSource.m20403J(androidx.media3.exoplayer.hls.playlist.b, long):void");
    }

    @Override // androidx.media3.exoplayer.source.InterfaceC4434l
    /* renamed from: b */
    public synchronized C24023t mo20404b() {
        return this.f23951u;
    }

    @Override // androidx.media3.exoplayer.source.InterfaceC4434l
    /* renamed from: d */
    public void mo20405d(InterfaceC4433k interfaceC4433k) {
        ((C56996m) interfaceC4433k).m177731B();
    }

    @Override // androidx.media3.exoplayer.source.InterfaceC4434l
    /* renamed from: f */
    public void mo20406f() throws IOException {
        this.f23946p.mo20468l();
    }

    @Override // androidx.media3.exoplayer.hls.playlist.HlsPlaylistTracker.InterfaceC4359c
    /* renamed from: j */
    public void mo20407j(C4361b c4361b) {
        HlsMediaSource hlsMediaSource;
        C74780e0 c74780e0M20400D;
        long jM19307x1 = c4361b.f24074p ? C4197k0.m19307x1(c4361b.f24066h) : -9223372036854775807L;
        int i14 = c4361b.f24062d;
        long j14 = (i14 == 2 || i14 == 1) ? jM19307x1 : -9223372036854775807L;
        C56992i c56992i = new C56992i((C4362c) C4176a.m19074e(this.f23946p.mo20463g()), c4361b);
        if (this.f23946p.mo20466j()) {
            hlsMediaSource = this;
            c74780e0M20400D = hlsMediaSource.m20399C(c4361b, j14, jM19307x1, c56992i);
        } else {
            hlsMediaSource = this;
            c74780e0M20400D = hlsMediaSource.m20400D(c4361b, j14, jM19307x1, c56992i);
        }
        hlsMediaSource.m21047A(c74780e0M20400D);
    }

    @Override // androidx.media3.exoplayer.source.InterfaceC4434l
    /* renamed from: k */
    public synchronized void mo20408k(C24023t c24023t) {
        this.f23951u = c24023t;
    }

    @Override // androidx.media3.exoplayer.source.InterfaceC4434l
    /* renamed from: q */
    public InterfaceC4433k mo20409q(InterfaceC4434l.b bVar, InterfaceC84841b interfaceC84841b, long j14) {
        InterfaceC4435m.a aVarM21059u = m21059u(bVar);
        return new C56996m(this.f23938h, this.f23946p, this.f23939i, this.f23950t, null, this.f23941k, m21057s(bVar), this.f23942l, aVarM21059u, interfaceC84841b, this.f23940j, this.f23943m, this.f23944n, this.f23945o, m21062x(), this.f23948r);
    }

    @Override // androidx.media3.exoplayer.source.AbstractC4423a
    /* renamed from: z */
    public void mo20410z(InterfaceC36146o interfaceC36146o) {
        this.f23950t = interfaceC36146o;
        this.f23941k.mo20043d((Looper) C4176a.m19074e(Looper.myLooper()), m21062x());
        this.f23941k.mo20041b();
        this.f23946p.mo20461d(((C24023t.h) C4176a.m19074e(mo20404b().f84565b)).f84661a, m21059u(null), this);
    }

    public HlsMediaSource(C24023t c24023t, InterfaceC56990g interfaceC56990g, InterfaceC56991h interfaceC56991h, InterfaceC74777d interfaceC74777d, C84844e c84844e, InterfaceC4328c interfaceC4328c, InterfaceC4462b interfaceC4462b, HlsPlaylistTracker hlsPlaylistTracker, long j14, boolean z14, int i14, boolean z15, long j15) {
        this.f23951u = c24023t;
        this.f23949s = c24023t.f84567d;
        this.f23939i = interfaceC56990g;
        this.f23938h = interfaceC56991h;
        this.f23940j = interfaceC74777d;
        this.f23941k = interfaceC4328c;
        this.f23942l = interfaceC4462b;
        this.f23946p = hlsPlaylistTracker;
        this.f23947q = j14;
        this.f23943m = z14;
        this.f23944n = i14;
        this.f23945o = z15;
        this.f23948r = j15;
    }
}
