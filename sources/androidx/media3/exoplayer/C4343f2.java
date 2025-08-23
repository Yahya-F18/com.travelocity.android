package androidx.media3.exoplayer;

import android.os.SystemClock;
import androidx.media3.common.Metadata;
import androidx.media3.common.util.C4197k0;
import androidx.media3.exoplayer.source.InterfaceC4434l;
import java.util.List;
import nm3.AbstractC55507l0;
import p200e5.AbstractC23998b0;
import p200e5.C24026w;
import p632u5.C74788i0;
import p728x5.C81582e0;

/* compiled from: PlaybackInfo.java */
/* renamed from: androidx.media3.exoplayer.f2 */
/* loaded from: classes.dex */
public final class C4343f2 {

    /* renamed from: t */
    public static final InterfaceC4434l.b f23770t = new InterfaceC4434l.b(new Object());

    /* renamed from: a */
    public final AbstractC23998b0 f23771a;

    /* renamed from: b */
    public final InterfaceC4434l.b f23772b;

    /* renamed from: c */
    public final long f23773c;

    /* renamed from: d */
    public final long f23774d;

    /* renamed from: e */
    public final int f23775e;

    /* renamed from: f */
    public final ExoPlaybackException f23776f;

    /* renamed from: g */
    public final boolean f23777g;

    /* renamed from: h */
    public final C74788i0 f23778h;

    /* renamed from: i */
    public final C81582e0 f23779i;

    /* renamed from: j */
    public final List<Metadata> f23780j;

    /* renamed from: k */
    public final InterfaceC4434l.b f23781k;

    /* renamed from: l */
    public final boolean f23782l;

    /* renamed from: m */
    public final int f23783m;

    /* renamed from: n */
    public final C24026w f23784n;

    /* renamed from: o */
    public final boolean f23785o;

    /* renamed from: p */
    public volatile long f23786p;

    /* renamed from: q */
    public volatile long f23787q;

    /* renamed from: r */
    public volatile long f23788r;

    /* renamed from: s */
    public volatile long f23789s;

    public C4343f2(AbstractC23998b0 abstractC23998b0, InterfaceC4434l.b bVar, long j14, long j15, int i14, ExoPlaybackException exoPlaybackException, boolean z14, C74788i0 c74788i0, C81582e0 c81582e0, List<Metadata> list, InterfaceC4434l.b bVar2, boolean z15, int i15, C24026w c24026w, long j16, long j17, long j18, long j19, boolean z16) {
        this.f23771a = abstractC23998b0;
        this.f23772b = bVar;
        this.f23773c = j14;
        this.f23774d = j15;
        this.f23775e = i14;
        this.f23776f = exoPlaybackException;
        this.f23777g = z14;
        this.f23778h = c74788i0;
        this.f23779i = c81582e0;
        this.f23780j = list;
        this.f23781k = bVar2;
        this.f23782l = z15;
        this.f23783m = i15;
        this.f23784n = c24026w;
        this.f23786p = j16;
        this.f23787q = j17;
        this.f23788r = j18;
        this.f23789s = j19;
        this.f23785o = z16;
    }

    /* renamed from: k */
    public static C4343f2 m20192k(C81582e0 c81582e0) {
        AbstractC23998b0 abstractC23998b0 = AbstractC23998b0.f84258a;
        InterfaceC4434l.b bVar = f23770t;
        return new C4343f2(abstractC23998b0, bVar, -9223372036854775807L, 0L, 1, null, false, C74788i0.f302371d, c81582e0, AbstractC55507l0.m172888A(), bVar, false, 0, C24026w.f84712d, 0L, 0L, 0L, 0L, false);
    }

    /* renamed from: l */
    public static InterfaceC4434l.b m20193l() {
        return f23770t;
    }

    /* renamed from: a */
    public C4343f2 m20194a() {
        return new C4343f2(this.f23771a, this.f23772b, this.f23773c, this.f23774d, this.f23775e, this.f23776f, this.f23777g, this.f23778h, this.f23779i, this.f23780j, this.f23781k, this.f23782l, this.f23783m, this.f23784n, this.f23786p, this.f23787q, m20204m(), SystemClock.elapsedRealtime(), this.f23785o);
    }

    /* renamed from: b */
    public C4343f2 m20195b(boolean z14) {
        return new C4343f2(this.f23771a, this.f23772b, this.f23773c, this.f23774d, this.f23775e, this.f23776f, z14, this.f23778h, this.f23779i, this.f23780j, this.f23781k, this.f23782l, this.f23783m, this.f23784n, this.f23786p, this.f23787q, this.f23788r, this.f23789s, this.f23785o);
    }

    /* renamed from: c */
    public C4343f2 m20196c(InterfaceC4434l.b bVar) {
        return new C4343f2(this.f23771a, this.f23772b, this.f23773c, this.f23774d, this.f23775e, this.f23776f, this.f23777g, this.f23778h, this.f23779i, this.f23780j, bVar, this.f23782l, this.f23783m, this.f23784n, this.f23786p, this.f23787q, this.f23788r, this.f23789s, this.f23785o);
    }

    /* renamed from: d */
    public C4343f2 m20197d(InterfaceC4434l.b bVar, long j14, long j15, long j16, long j17, C74788i0 c74788i0, C81582e0 c81582e0, List<Metadata> list) {
        return new C4343f2(this.f23771a, bVar, j15, j16, this.f23775e, this.f23776f, this.f23777g, c74788i0, c81582e0, list, this.f23781k, this.f23782l, this.f23783m, this.f23784n, this.f23786p, j17, j14, SystemClock.elapsedRealtime(), this.f23785o);
    }

    /* renamed from: e */
    public C4343f2 m20198e(boolean z14, int i14) {
        return new C4343f2(this.f23771a, this.f23772b, this.f23773c, this.f23774d, this.f23775e, this.f23776f, this.f23777g, this.f23778h, this.f23779i, this.f23780j, this.f23781k, z14, i14, this.f23784n, this.f23786p, this.f23787q, this.f23788r, this.f23789s, this.f23785o);
    }

    /* renamed from: f */
    public C4343f2 m20199f(ExoPlaybackException exoPlaybackException) {
        return new C4343f2(this.f23771a, this.f23772b, this.f23773c, this.f23774d, this.f23775e, exoPlaybackException, this.f23777g, this.f23778h, this.f23779i, this.f23780j, this.f23781k, this.f23782l, this.f23783m, this.f23784n, this.f23786p, this.f23787q, this.f23788r, this.f23789s, this.f23785o);
    }

    /* renamed from: g */
    public C4343f2 m20200g(C24026w c24026w) {
        return new C4343f2(this.f23771a, this.f23772b, this.f23773c, this.f23774d, this.f23775e, this.f23776f, this.f23777g, this.f23778h, this.f23779i, this.f23780j, this.f23781k, this.f23782l, this.f23783m, c24026w, this.f23786p, this.f23787q, this.f23788r, this.f23789s, this.f23785o);
    }

    /* renamed from: h */
    public C4343f2 m20201h(int i14) {
        return new C4343f2(this.f23771a, this.f23772b, this.f23773c, this.f23774d, i14, this.f23776f, this.f23777g, this.f23778h, this.f23779i, this.f23780j, this.f23781k, this.f23782l, this.f23783m, this.f23784n, this.f23786p, this.f23787q, this.f23788r, this.f23789s, this.f23785o);
    }

    /* renamed from: i */
    public C4343f2 m20202i(boolean z14) {
        return new C4343f2(this.f23771a, this.f23772b, this.f23773c, this.f23774d, this.f23775e, this.f23776f, this.f23777g, this.f23778h, this.f23779i, this.f23780j, this.f23781k, this.f23782l, this.f23783m, this.f23784n, this.f23786p, this.f23787q, this.f23788r, this.f23789s, z14);
    }

    /* renamed from: j */
    public C4343f2 m20203j(AbstractC23998b0 abstractC23998b0) {
        return new C4343f2(abstractC23998b0, this.f23772b, this.f23773c, this.f23774d, this.f23775e, this.f23776f, this.f23777g, this.f23778h, this.f23779i, this.f23780j, this.f23781k, this.f23782l, this.f23783m, this.f23784n, this.f23786p, this.f23787q, this.f23788r, this.f23789s, this.f23785o);
    }

    /* renamed from: m */
    public long m20204m() {
        long j14;
        long j15;
        if (!m20205n()) {
            return this.f23788r;
        }
        do {
            j14 = this.f23789s;
            j15 = this.f23788r;
        } while (j14 != this.f23789s);
        return C4197k0.m19219R0(C4197k0.m19307x1(j15) + ((long) ((SystemClock.elapsedRealtime() - j14) * this.f23784n.f84716a)));
    }

    /* renamed from: n */
    public boolean m20205n() {
        return this.f23775e == 3 && this.f23782l && this.f23783m == 0;
    }

    /* renamed from: o */
    public void m20206o(long j14) {
        this.f23788r = j14;
        this.f23789s = SystemClock.elapsedRealtime();
    }
}
