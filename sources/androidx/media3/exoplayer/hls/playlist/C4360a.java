package androidx.media3.exoplayer.hls.playlist;

import android.net.Uri;
import android.os.Handler;
import android.os.SystemClock;
import androidx.media3.common.ParserException;
import androidx.media3.common.util.C4176a;
import androidx.media3.common.util.C4197k0;
import androidx.media3.datasource.HttpDataSource$InvalidResponseCodeException;
import androidx.media3.datasource.InterfaceC4223a;
import androidx.media3.exoplayer.hls.playlist.C4360a;
import androidx.media3.exoplayer.hls.playlist.C4361b;
import androidx.media3.exoplayer.hls.playlist.C4362c;
import androidx.media3.exoplayer.hls.playlist.HlsPlaylistParser;
import androidx.media3.exoplayer.hls.playlist.HlsPlaylistTracker;
import androidx.media3.exoplayer.source.InterfaceC4435m;
import androidx.media3.exoplayer.upstream.C4463c;
import androidx.media3.exoplayer.upstream.InterfaceC4462b;
import androidx.media3.exoplayer.upstream.Loader;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import nm3.C55528s0;
import p465o5.InterfaceC56990g;
import p505p5.AbstractC59482e;
import p505p5.InterfaceC59483f;
import p632u5.C74793n;
import p632u5.C74794o;

/* compiled from: DefaultHlsPlaylistTracker.java */
/* renamed from: androidx.media3.exoplayer.hls.playlist.a */
/* loaded from: classes.dex */
public final class C4360a implements HlsPlaylistTracker, Loader.InterfaceC4455b<C4463c<AbstractC59482e>> {

    /* renamed from: s */
    public static final HlsPlaylistTracker.InterfaceC4357a f24034s = new HlsPlaylistTracker.InterfaceC4357a() { // from class: p5.b
        @Override // androidx.media3.exoplayer.hls.playlist.HlsPlaylistTracker.InterfaceC4357a
        /* renamed from: a */
        public final HlsPlaylistTracker mo20470a(InterfaceC56990g interfaceC56990g, InterfaceC4462b interfaceC4462b, InterfaceC59483f interfaceC59483f) {
            return new C4360a(interfaceC56990g, interfaceC4462b, interfaceC59483f);
        }
    };

    /* renamed from: d */
    public final InterfaceC56990g f24035d;

    /* renamed from: e */
    public final InterfaceC59483f f24036e;

    /* renamed from: f */
    public final InterfaceC4462b f24037f;

    /* renamed from: g */
    public final HashMap<Uri, c> f24038g;

    /* renamed from: h */
    public final CopyOnWriteArrayList<HlsPlaylistTracker.InterfaceC4358b> f24039h;

    /* renamed from: i */
    public final double f24040i;

    /* renamed from: j */
    public InterfaceC4435m.a f24041j;

    /* renamed from: k */
    public Loader f24042k;

    /* renamed from: l */
    public Handler f24043l;

    /* renamed from: m */
    public HlsPlaylistTracker.InterfaceC4359c f24044m;

    /* renamed from: n */
    public C4362c f24045n;

    /* renamed from: o */
    public Uri f24046o;

    /* renamed from: p */
    public C4361b f24047p;

    /* renamed from: q */
    public boolean f24048q;

    /* renamed from: r */
    public long f24049r;

    /* compiled from: DefaultHlsPlaylistTracker.java */
    /* renamed from: androidx.media3.exoplayer.hls.playlist.a$b */
    public class b implements HlsPlaylistTracker.InterfaceC4358b {
        public b() {
        }

        @Override // androidx.media3.exoplayer.hls.playlist.HlsPlaylistTracker.InterfaceC4358b
        /* renamed from: a */
        public void mo20471a() {
            C4360a.this.f24039h.remove(this);
        }

        @Override // androidx.media3.exoplayer.hls.playlist.HlsPlaylistTracker.InterfaceC4358b
        /* renamed from: f */
        public boolean mo20472f(Uri uri, InterfaceC4462b.c cVar, boolean z14) {
            c cVar2;
            if (C4360a.this.f24047p == null) {
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                List<C4362c.b> list = ((C4362c) C4197k0.m19260i(C4360a.this.f24045n)).f24106e;
                int i14 = 0;
                for (int i15 = 0; i15 < list.size(); i15++) {
                    c cVar3 = (c) C4360a.this.f24038g.get(list.get(i15).f24119a);
                    if (cVar3 != null && jElapsedRealtime < cVar3.f24058k) {
                        i14++;
                    }
                }
                InterfaceC4462b.b bVarMo21394b = C4360a.this.f24037f.mo21394b(new InterfaceC4462b.a(1, 0, C4360a.this.f24045n.f24106e.size(), i14), cVar);
                if (bVarMo21394b != null && bVarMo21394b.f24823a == 2 && (cVar2 = (c) C4360a.this.f24038g.get(uri)) != null) {
                    cVar2.m20512i(bVarMo21394b.f24824b);
                }
            }
            return false;
        }
    }

    /* compiled from: DefaultHlsPlaylistTracker.java */
    /* renamed from: androidx.media3.exoplayer.hls.playlist.a$c */
    public final class c implements Loader.InterfaceC4455b<C4463c<AbstractC59482e>> {

        /* renamed from: d */
        public final Uri f24051d;

        /* renamed from: e */
        public final Loader f24052e = new Loader("DefaultHlsPlaylistTracker:MediaPlaylist");

        /* renamed from: f */
        public final InterfaceC4223a f24053f;

        /* renamed from: g */
        public C4361b f24054g;

        /* renamed from: h */
        public long f24055h;

        /* renamed from: i */
        public long f24056i;

        /* renamed from: j */
        public long f24057j;

        /* renamed from: k */
        public long f24058k;

        /* renamed from: l */
        public boolean f24059l;

        /* renamed from: m */
        public IOException f24060m;

        public c(Uri uri) {
            this.f24051d = uri;
            this.f24053f = C4360a.this.f24035d.mo177660a(4);
        }

        /* renamed from: a */
        public static /* synthetic */ void m20505a(c cVar, Uri uri) {
            cVar.f24059l = false;
            cVar.m20517o(uri);
        }

        /* renamed from: i */
        public final boolean m20512i(long j14) {
            this.f24058k = SystemClock.elapsedRealtime() + j14;
            return this.f24051d.equals(C4360a.this.f24046o) && !C4360a.this.m20495L();
        }

        /* renamed from: j */
        public final Uri m20513j() {
            C4361b c4361b = this.f24054g;
            if (c4361b != null) {
                C4361b.f fVar = c4361b.f24080v;
                if (fVar.f24099a != -9223372036854775807L || fVar.f24103e) {
                    Uri.Builder builderBuildUpon = this.f24051d.buildUpon();
                    C4361b c4361b2 = this.f24054g;
                    if (c4361b2.f24080v.f24103e) {
                        builderBuildUpon.appendQueryParameter("_HLS_msn", String.valueOf(c4361b2.f24069k + c4361b2.f24076r.size()));
                        C4361b c4361b3 = this.f24054g;
                        if (c4361b3.f24072n != -9223372036854775807L) {
                            List<C4361b.b> list = c4361b3.f24077s;
                            int size = list.size();
                            if (!list.isEmpty() && ((C4361b.b) C55528s0.m173034e(list)).f24082p) {
                                size--;
                            }
                            builderBuildUpon.appendQueryParameter("_HLS_part", String.valueOf(size));
                        }
                    }
                    C4361b.f fVar2 = this.f24054g.f24080v;
                    if (fVar2.f24099a != -9223372036854775807L) {
                        builderBuildUpon.appendQueryParameter("_HLS_skip", fVar2.f24100b ? "v2" : "YES");
                    }
                    return builderBuildUpon.build();
                }
            }
            return this.f24051d;
        }

        /* renamed from: k */
        public C4361b m20514k() {
            return this.f24054g;
        }

        /* renamed from: l */
        public boolean m20515l() {
            int i14;
            if (this.f24054g == null) {
                return false;
            }
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            long jMax = Math.max(30000L, C4197k0.m19307x1(this.f24054g.f24079u));
            C4361b c4361b = this.f24054g;
            return c4361b.f24073o || (i14 = c4361b.f24062d) == 2 || i14 == 1 || this.f24055h + jMax > jElapsedRealtime;
        }

        /* renamed from: m */
        public void m20516m() {
            m20518p(this.f24051d);
        }

        /* renamed from: o */
        public final void m20517o(Uri uri) {
            C4463c c4463c = new C4463c(this.f24053f, uri, 4, C4360a.this.f24036e.mo186028b(C4360a.this.f24045n, this.f24054g));
            C4360a.this.f24041j.m21174s(new C74793n(c4463c.f24829a, c4463c.f24830b, this.f24052e.m21384n(c4463c, this, C4360a.this.f24037f.mo21396d(c4463c.f24831c))), c4463c.f24831c);
        }

        /* renamed from: p */
        public final void m20518p(final Uri uri) {
            this.f24058k = 0L;
            if (this.f24059l || this.f24052e.m21379i() || this.f24052e.m21378h()) {
                return;
            }
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            if (jElapsedRealtime >= this.f24057j) {
                m20517o(uri);
            } else {
                this.f24059l = true;
                C4360a.this.f24043l.postDelayed(new Runnable() { // from class: p5.c
                    @Override // java.lang.Runnable
                    public final void run() {
                        C4360a.c.m20505a(this.f236306d, uri);
                    }
                }, this.f24057j - jElapsedRealtime);
            }
        }

        /* renamed from: q */
        public void m20519q() throws IOException {
            this.f24052e.m21380j();
            IOException iOException = this.f24060m;
            if (iOException != null) {
                throw iOException;
            }
        }

        @Override // androidx.media3.exoplayer.upstream.Loader.InterfaceC4455b
        /* renamed from: r, reason: merged with bridge method [inline-methods] */
        public void mo20503n(C4463c<AbstractC59482e> c4463c, long j14, long j15, boolean z14) {
            C74793n c74793n = new C74793n(c4463c.f24829a, c4463c.f24830b, c4463c.m21403e(), c4463c.m21401c(), j14, j15, c4463c.m21400a());
            C4360a.this.f24037f.m21398a(c4463c.f24829a);
            C4360a.this.f24041j.m21165j(c74793n, 4);
        }

        @Override // androidx.media3.exoplayer.upstream.Loader.InterfaceC4455b
        /* renamed from: t, reason: merged with bridge method [inline-methods] */
        public void mo20504s(C4463c<AbstractC59482e> c4463c, long j14, long j15) {
            AbstractC59482e abstractC59482eM21402d = c4463c.m21402d();
            C74793n c74793n = new C74793n(c4463c.f24829a, c4463c.f24830b, c4463c.m21403e(), c4463c.m21401c(), j14, j15, c4463c.m21400a());
            if (abstractC59482eM21402d instanceof C4361b) {
                m20523v((C4361b) abstractC59482eM21402d, c74793n);
                C4360a.this.f24041j.m21168m(c74793n, 4);
            } else {
                this.f24060m = ParserException.m18853c("Loaded playlist has unexpected type.", null);
                C4360a.this.f24041j.m21172q(c74793n, 4, this.f24060m, true);
            }
            C4360a.this.f24037f.m21398a(c4463c.f24829a);
        }

        @Override // androidx.media3.exoplayer.upstream.Loader.InterfaceC4455b
        /* renamed from: u, reason: merged with bridge method [inline-methods] */
        public Loader.C4456c mo20502f(C4463c<AbstractC59482e> c4463c, long j14, long j15, IOException iOException, int i14) {
            Loader.C4456c c4456cM21375g;
            C74793n c74793n = new C74793n(c4463c.f24829a, c4463c.f24830b, c4463c.m21403e(), c4463c.m21401c(), j14, j15, c4463c.m21400a());
            boolean z14 = iOException instanceof HlsPlaylistParser.DeltaUpdateException;
            if ((c4463c.m21403e().getQueryParameter("_HLS_msn") != null) || z14) {
                int i15 = iOException instanceof HttpDataSource$InvalidResponseCodeException ? ((HttpDataSource$InvalidResponseCodeException) iOException).f23108g : Integer.MAX_VALUE;
                if (z14 || i15 == 400 || i15 == 503) {
                    this.f24057j = SystemClock.elapsedRealtime();
                    m20516m();
                    ((InterfaceC4435m.a) C4197k0.m19260i(C4360a.this.f24041j)).m21172q(c74793n, c4463c.f24831c, iOException, true);
                    return Loader.f24800f;
                }
            }
            InterfaceC4462b.c cVar = new InterfaceC4462b.c(c74793n, new C74794o(c4463c.f24831c), iOException, i14);
            if (C4360a.this.m20497N(this.f24051d, cVar, false)) {
                long jMo21395c = C4360a.this.f24037f.mo21395c(cVar);
                c4456cM21375g = jMo21395c != -9223372036854775807L ? Loader.m21375g(false, jMo21395c) : Loader.f24801g;
            } else {
                c4456cM21375g = Loader.f24800f;
            }
            boolean zM21387c = c4456cM21375g.m21387c();
            C4360a.this.f24041j.m21172q(c74793n, c4463c.f24831c, iOException, !zM21387c);
            if (!zM21387c) {
                C4360a.this.f24037f.m21398a(c4463c.f24829a);
            }
            return c4456cM21375g;
        }

        /* renamed from: v */
        public final void m20523v(C4361b c4361b, C74793n c74793n) {
            boolean z14;
            C4361b c4361b2 = this.f24054g;
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            this.f24055h = jElapsedRealtime;
            C4361b c4361bM20490G = C4360a.this.m20490G(c4361b2, c4361b);
            this.f24054g = c4361bM20490G;
            IOException playlistStuckException = null;
            if (c4361bM20490G != c4361b2) {
                this.f24060m = null;
                this.f24056i = jElapsedRealtime;
                C4360a.this.m20501R(this.f24051d, c4361bM20490G);
            } else if (!c4361bM20490G.f24073o) {
                if (c4361b.f24069k + c4361b.f24076r.size() < this.f24054g.f24069k) {
                    playlistStuckException = new HlsPlaylistTracker.PlaylistResetException(this.f24051d);
                    z14 = true;
                } else {
                    z14 = false;
                    if (jElapsedRealtime - this.f24056i > C4197k0.m19307x1(r13.f24071m) * C4360a.this.f24040i) {
                        playlistStuckException = new HlsPlaylistTracker.PlaylistStuckException(this.f24051d);
                    }
                }
                if (playlistStuckException != null) {
                    this.f24060m = playlistStuckException;
                    C4360a.this.m20497N(this.f24051d, new InterfaceC4462b.c(c74793n, new C74794o(4), playlistStuckException, 1), z14);
                }
            }
            C4361b c4361b3 = this.f24054g;
            this.f24057j = (jElapsedRealtime + C4197k0.m19307x1(!c4361b3.f24080v.f24103e ? c4361b3 != c4361b2 ? c4361b3.f24071m : c4361b3.f24071m / 2 : 0L)) - c74793n.f302387f;
            if ((this.f24054g.f24072n != -9223372036854775807L || this.f24051d.equals(C4360a.this.f24046o)) && !this.f24054g.f24073o) {
                m20518p(m20513j());
            }
        }

        /* renamed from: w */
        public void m20524w() {
            this.f24052e.m21382l();
        }
    }

    public C4360a(InterfaceC56990g interfaceC56990g, InterfaceC4462b interfaceC4462b, InterfaceC59483f interfaceC59483f) {
        this(interfaceC56990g, interfaceC4462b, interfaceC59483f, 3.5d);
    }

    /* renamed from: F */
    public static C4361b.d m20477F(C4361b c4361b, C4361b c4361b2) {
        int i14 = (int) (c4361b2.f24069k - c4361b.f24069k);
        List<C4361b.d> list = c4361b.f24076r;
        if (i14 < list.size()) {
            return list.get(i14);
        }
        return null;
    }

    /* renamed from: E */
    public final void m20489E(List<Uri> list) {
        int size = list.size();
        for (int i14 = 0; i14 < size; i14++) {
            Uri uri = list.get(i14);
            this.f24038g.put(uri, new c(uri));
        }
    }

    /* renamed from: G */
    public final C4361b m20490G(C4361b c4361b, C4361b c4361b2) {
        return !c4361b2.m20530f(c4361b) ? c4361b2.f24073o ? c4361b.m20528d() : c4361b : c4361b2.m20527c(m20492I(c4361b, c4361b2), m20491H(c4361b, c4361b2));
    }

    /* renamed from: H */
    public final int m20491H(C4361b c4361b, C4361b c4361b2) {
        C4361b.d dVarM20477F;
        if (c4361b2.f24067i) {
            return c4361b2.f24068j;
        }
        C4361b c4361b3 = this.f24047p;
        int i14 = c4361b3 != null ? c4361b3.f24068j : 0;
        return (c4361b == null || (dVarM20477F = m20477F(c4361b, c4361b2)) == null) ? i14 : (c4361b.f24068j + dVarM20477F.f24091g) - c4361b2.f24076r.get(0).f24091g;
    }

    /* renamed from: I */
    public final long m20492I(C4361b c4361b, C4361b c4361b2) {
        if (c4361b2.f24074p) {
            return c4361b2.f24066h;
        }
        C4361b c4361b3 = this.f24047p;
        long j14 = c4361b3 != null ? c4361b3.f24066h : 0L;
        if (c4361b != null) {
            int size = c4361b.f24076r.size();
            C4361b.d dVarM20477F = m20477F(c4361b, c4361b2);
            if (dVarM20477F != null) {
                return c4361b.f24066h + dVarM20477F.f24092h;
            }
            if (size == c4361b2.f24069k - c4361b.f24069k) {
                return c4361b.m20529e();
            }
        }
        return j14;
    }

    /* renamed from: J */
    public final Uri m20493J(Uri uri) {
        C4361b.c cVar;
        C4361b c4361b = this.f24047p;
        if (c4361b == null || !c4361b.f24080v.f24103e || (cVar = c4361b.f24078t.get(uri)) == null) {
            return uri;
        }
        Uri.Builder builderBuildUpon = uri.buildUpon();
        builderBuildUpon.appendQueryParameter("_HLS_msn", String.valueOf(cVar.f24084b));
        int i14 = cVar.f24085c;
        if (i14 != -1) {
            builderBuildUpon.appendQueryParameter("_HLS_part", String.valueOf(i14));
        }
        return builderBuildUpon.build();
    }

    /* renamed from: K */
    public final boolean m20494K(Uri uri) {
        List<C4362c.b> list = this.f24045n.f24106e;
        for (int i14 = 0; i14 < list.size(); i14++) {
            if (uri.equals(list.get(i14).f24119a)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: L */
    public final boolean m20495L() {
        List<C4362c.b> list = this.f24045n.f24106e;
        int size = list.size();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        for (int i14 = 0; i14 < size; i14++) {
            c cVar = (c) C4176a.m19074e(this.f24038g.get(list.get(i14).f24119a));
            if (jElapsedRealtime > cVar.f24058k) {
                Uri uri = cVar.f24051d;
                this.f24046o = uri;
                cVar.m20518p(m20493J(uri));
                return true;
            }
        }
        return false;
    }

    /* renamed from: M */
    public final void m20496M(Uri uri) {
        if (uri.equals(this.f24046o) || !m20494K(uri)) {
            return;
        }
        C4361b c4361b = this.f24047p;
        if (c4361b == null || !c4361b.f24073o) {
            this.f24046o = uri;
            c cVar = this.f24038g.get(uri);
            C4361b c4361b2 = cVar.f24054g;
            if (c4361b2 == null || !c4361b2.f24073o) {
                cVar.m20518p(m20493J(uri));
            } else {
                this.f24047p = c4361b2;
                this.f24044m.mo20407j(c4361b2);
            }
        }
    }

    /* renamed from: N */
    public final boolean m20497N(Uri uri, InterfaceC4462b.c cVar, boolean z14) {
        Iterator<HlsPlaylistTracker.InterfaceC4358b> it = this.f24039h.iterator();
        boolean z15 = false;
        while (it.hasNext()) {
            z15 |= !it.next().mo20472f(uri, cVar, z14);
        }
        return z15;
    }

    @Override // androidx.media3.exoplayer.upstream.Loader.InterfaceC4455b
    /* renamed from: O, reason: merged with bridge method [inline-methods] */
    public void mo20503n(C4463c<AbstractC59482e> c4463c, long j14, long j15, boolean z14) {
        C74793n c74793n = new C74793n(c4463c.f24829a, c4463c.f24830b, c4463c.m21403e(), c4463c.m21401c(), j14, j15, c4463c.m21400a());
        this.f24037f.m21398a(c4463c.f24829a);
        this.f24041j.m21165j(c74793n, 4);
    }

    @Override // androidx.media3.exoplayer.upstream.Loader.InterfaceC4455b
    /* renamed from: P, reason: merged with bridge method [inline-methods] */
    public void mo20504s(C4463c<AbstractC59482e> c4463c, long j14, long j15) {
        AbstractC59482e abstractC59482eM21402d = c4463c.m21402d();
        boolean z14 = abstractC59482eM21402d instanceof C4361b;
        C4362c c4362cM20536e = z14 ? C4362c.m20536e(abstractC59482eM21402d.f236310a) : (C4362c) abstractC59482eM21402d;
        this.f24045n = c4362cM20536e;
        this.f24046o = c4362cM20536e.f24106e.get(0).f24119a;
        this.f24039h.add(new b());
        m20489E(c4362cM20536e.f24105d);
        C74793n c74793n = new C74793n(c4463c.f24829a, c4463c.f24830b, c4463c.m21403e(), c4463c.m21401c(), j14, j15, c4463c.m21400a());
        c cVar = this.f24038g.get(this.f24046o);
        if (z14) {
            cVar.m20523v((C4361b) abstractC59482eM21402d, c74793n);
        } else {
            cVar.m20516m();
        }
        this.f24037f.m21398a(c4463c.f24829a);
        this.f24041j.m21168m(c74793n, 4);
    }

    @Override // androidx.media3.exoplayer.upstream.Loader.InterfaceC4455b
    /* renamed from: Q, reason: merged with bridge method [inline-methods] */
    public Loader.C4456c mo20502f(C4463c<AbstractC59482e> c4463c, long j14, long j15, IOException iOException, int i14) {
        C74793n c74793n = new C74793n(c4463c.f24829a, c4463c.f24830b, c4463c.m21403e(), c4463c.m21401c(), j14, j15, c4463c.m21400a());
        long jMo21395c = this.f24037f.mo21395c(new InterfaceC4462b.c(c74793n, new C74794o(c4463c.f24831c), iOException, i14));
        boolean z14 = jMo21395c == -9223372036854775807L;
        this.f24041j.m21172q(c74793n, c4463c.f24831c, iOException, z14);
        if (z14) {
            this.f24037f.m21398a(c4463c.f24829a);
        }
        return z14 ? Loader.f24801g : Loader.m21375g(false, jMo21395c);
    }

    /* renamed from: R */
    public final void m20501R(Uri uri, C4361b c4361b) {
        if (uri.equals(this.f24046o)) {
            if (this.f24047p == null) {
                this.f24048q = !c4361b.f24073o;
                this.f24049r = c4361b.f24066h;
            }
            this.f24047p = c4361b;
            this.f24044m.mo20407j(c4361b);
        }
        Iterator<HlsPlaylistTracker.InterfaceC4358b> it = this.f24039h.iterator();
        while (it.hasNext()) {
            it.next().mo20471a();
        }
    }

    @Override // androidx.media3.exoplayer.hls.playlist.HlsPlaylistTracker
    /* renamed from: a */
    public long mo20458a() {
        return this.f24049r;
    }

    @Override // androidx.media3.exoplayer.hls.playlist.HlsPlaylistTracker
    /* renamed from: b */
    public void mo20459b(HlsPlaylistTracker.InterfaceC4358b interfaceC4358b) {
        this.f24039h.remove(interfaceC4358b);
    }

    @Override // androidx.media3.exoplayer.hls.playlist.HlsPlaylistTracker
    /* renamed from: c */
    public void mo20460c(HlsPlaylistTracker.InterfaceC4358b interfaceC4358b) {
        C4176a.m19074e(interfaceC4358b);
        this.f24039h.add(interfaceC4358b);
    }

    @Override // androidx.media3.exoplayer.hls.playlist.HlsPlaylistTracker
    /* renamed from: d */
    public void mo20461d(Uri uri, InterfaceC4435m.a aVar, HlsPlaylistTracker.InterfaceC4359c interfaceC4359c) {
        this.f24043l = C4197k0.m19184A();
        this.f24041j = aVar;
        this.f24044m = interfaceC4359c;
        C4463c c4463c = new C4463c(this.f24035d.mo177660a(4), uri, 4, this.f24036e.mo186027a());
        C4176a.m19076g(this.f24042k == null);
        Loader loader = new Loader("DefaultHlsPlaylistTracker:MultivariantPlaylist");
        this.f24042k = loader;
        aVar.m21174s(new C74793n(c4463c.f24829a, c4463c.f24830b, loader.m21384n(c4463c, this, this.f24037f.mo21396d(c4463c.f24831c))), c4463c.f24831c);
    }

    @Override // androidx.media3.exoplayer.hls.playlist.HlsPlaylistTracker
    /* renamed from: e */
    public void mo20462e(Uri uri) throws IOException {
        this.f24038g.get(uri).m20519q();
    }

    @Override // androidx.media3.exoplayer.hls.playlist.HlsPlaylistTracker
    /* renamed from: g */
    public C4362c mo20463g() {
        return this.f24045n;
    }

    @Override // androidx.media3.exoplayer.hls.playlist.HlsPlaylistTracker
    /* renamed from: h */
    public void mo20464h(Uri uri) {
        this.f24038g.get(uri).m20516m();
    }

    @Override // androidx.media3.exoplayer.hls.playlist.HlsPlaylistTracker
    /* renamed from: i */
    public boolean mo20465i(Uri uri) {
        return this.f24038g.get(uri).m20515l();
    }

    @Override // androidx.media3.exoplayer.hls.playlist.HlsPlaylistTracker
    /* renamed from: j */
    public boolean mo20466j() {
        return this.f24048q;
    }

    @Override // androidx.media3.exoplayer.hls.playlist.HlsPlaylistTracker
    /* renamed from: k */
    public boolean mo20467k(Uri uri, long j14) {
        if (this.f24038g.get(uri) != null) {
            return !r0.m20512i(j14);
        }
        return false;
    }

    @Override // androidx.media3.exoplayer.hls.playlist.HlsPlaylistTracker
    /* renamed from: l */
    public void mo20468l() throws IOException {
        Loader loader = this.f24042k;
        if (loader != null) {
            loader.m21380j();
        }
        Uri uri = this.f24046o;
        if (uri != null) {
            mo20462e(uri);
        }
    }

    @Override // androidx.media3.exoplayer.hls.playlist.HlsPlaylistTracker
    /* renamed from: m */
    public C4361b mo20469m(Uri uri, boolean z14) {
        C4361b c4361bM20514k = this.f24038g.get(uri).m20514k();
        if (c4361bM20514k != null && z14) {
            m20496M(uri);
        }
        return c4361bM20514k;
    }

    @Override // androidx.media3.exoplayer.hls.playlist.HlsPlaylistTracker
    public void stop() {
        this.f24046o = null;
        this.f24047p = null;
        this.f24045n = null;
        this.f24049r = -9223372036854775807L;
        this.f24042k.m21382l();
        this.f24042k = null;
        Iterator<c> it = this.f24038g.values().iterator();
        while (it.hasNext()) {
            it.next().m20524w();
        }
        this.f24043l.removeCallbacksAndMessages(null);
        this.f24043l = null;
        this.f24038g.clear();
    }

    public C4360a(InterfaceC56990g interfaceC56990g, InterfaceC4462b interfaceC4462b, InterfaceC59483f interfaceC59483f, double d14) {
        this.f24035d = interfaceC56990g;
        this.f24036e = interfaceC59483f;
        this.f24037f = interfaceC4462b;
        this.f24040i = d14;
        this.f24039h = new CopyOnWriteArrayList<>();
        this.f24038g = new HashMap<>();
        this.f24049r = -9223372036854775807L;
    }
}
