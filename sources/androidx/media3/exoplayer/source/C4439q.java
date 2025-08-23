package androidx.media3.exoplayer.source;

import android.net.Uri;
import android.os.Handler;
import androidx.media3.common.C4165a;
import androidx.media3.common.Metadata;
import androidx.media3.common.ParserException;
import androidx.media3.common.util.C4176a;
import androidx.media3.common.util.C4188g;
import androidx.media3.common.util.C4197k0;
import androidx.media3.common.util.C4212y;
import androidx.media3.datasource.InterfaceC4223a;
import androidx.media3.decoder.DecoderInputBuffer;
import androidx.media3.exoplayer.C4350h1;
import androidx.media3.exoplayer.C4373k1;
import androidx.media3.exoplayer.C4382m2;
import androidx.media3.exoplayer.drm.InterfaceC4327b;
import androidx.media3.exoplayer.drm.InterfaceC4328c;
import androidx.media3.exoplayer.source.C4430h;
import androidx.media3.exoplayer.source.C4439q;
import androidx.media3.exoplayer.source.C4442t;
import androidx.media3.exoplayer.source.InterfaceC4433k;
import androidx.media3.exoplayer.source.InterfaceC4435m;
import androidx.media3.exoplayer.upstream.InterfaceC4462b;
import androidx.media3.exoplayer.upstream.Loader;
import androidx.media3.extractor.metadata.icy.IcyHeaders;
import com.expedia.android.foundation.remotelogger.model.ConfigurationKt;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import p037b6.C6062b0;
import p037b6.C6076i0;
import p037b6.InterfaceC6078j0;
import p037b6.InterfaceC6086n0;
import p037b6.InterfaceC6095s;
import p200e5.C24000c0;
import p200e5.C24025v;
import p200e5.InterfaceC24014k;
import p336j5.C36136e;
import p336j5.C36137f;
import p336j5.C36144m;
import p632u5.C74788i0;
import p632u5.C74793n;
import p632u5.C74794o;
import p632u5.InterfaceC74776c0;
import p728x5.InterfaceC81602y;
import p765y5.InterfaceC84841b;

/* compiled from: ProgressiveMediaPeriod.java */
/* renamed from: androidx.media3.exoplayer.source.q */
/* loaded from: classes.dex */
public final class C4439q implements InterfaceC4433k, InterfaceC6095s, Loader.InterfaceC4455b<b>, Loader.InterfaceC4459f, C4442t.d {

    /* renamed from: Q */
    public static final Map<String, String> f24619Q = m21221L();

    /* renamed from: R */
    public static final C4165a f24620R = new C4165a.b().m18919W("icy").m18931i0("application/x-icy").m18904H();

    /* renamed from: A */
    public boolean f24621A;

    /* renamed from: B */
    public f f24622B;

    /* renamed from: C */
    public InterfaceC6078j0 f24623C;

    /* renamed from: D */
    public long f24624D;

    /* renamed from: E */
    public boolean f24625E;

    /* renamed from: F */
    public int f24626F;

    /* renamed from: G */
    public boolean f24627G;

    /* renamed from: H */
    public boolean f24628H;

    /* renamed from: I */
    public int f24629I;

    /* renamed from: J */
    public boolean f24630J;

    /* renamed from: K */
    public long f24631K;

    /* renamed from: L */
    public long f24632L;

    /* renamed from: M */
    public boolean f24633M;

    /* renamed from: N */
    public int f24634N;

    /* renamed from: O */
    public boolean f24635O;

    /* renamed from: P */
    public boolean f24636P;

    /* renamed from: d */
    public final Uri f24637d;

    /* renamed from: e */
    public final InterfaceC4223a f24638e;

    /* renamed from: f */
    public final InterfaceC4328c f24639f;

    /* renamed from: g */
    public final InterfaceC4462b f24640g;

    /* renamed from: h */
    public final InterfaceC4435m.a f24641h;

    /* renamed from: i */
    public final InterfaceC4327b.a f24642i;

    /* renamed from: j */
    public final c f24643j;

    /* renamed from: k */
    public final InterfaceC84841b f24644k;

    /* renamed from: l */
    public final String f24645l;

    /* renamed from: m */
    public final long f24646m;

    /* renamed from: n */
    public final Loader f24647n = new Loader("ProgressiveMediaPeriod");

    /* renamed from: o */
    public final InterfaceC4438p f24648o;

    /* renamed from: p */
    public final C4188g f24649p;

    /* renamed from: q */
    public final Runnable f24650q;

    /* renamed from: r */
    public final Runnable f24651r;

    /* renamed from: s */
    public final Handler f24652s;

    /* renamed from: t */
    public final boolean f24653t;

    /* renamed from: u */
    public InterfaceC4433k.a f24654u;

    /* renamed from: v */
    public IcyHeaders f24655v;

    /* renamed from: w */
    public C4442t[] f24656w;

    /* renamed from: x */
    public e[] f24657x;

    /* renamed from: y */
    public boolean f24658y;

    /* renamed from: z */
    public boolean f24659z;

    /* compiled from: ProgressiveMediaPeriod.java */
    /* renamed from: androidx.media3.exoplayer.source.q$a */
    public class a extends C6062b0 {
        public a(InterfaceC6078j0 interfaceC6078j0) {
            super(interfaceC6078j0);
        }

        @Override // p037b6.C6062b0, p037b6.InterfaceC6078j0
        /* renamed from: j */
        public long mo21257j() {
            return C4439q.this.f24624D;
        }
    }

    /* compiled from: ProgressiveMediaPeriod.java */
    /* renamed from: androidx.media3.exoplayer.source.q$b */
    public final class b implements Loader.InterfaceC4458e, C4430h.a {

        /* renamed from: b */
        public final Uri f24662b;

        /* renamed from: c */
        public final C36144m f24663c;

        /* renamed from: d */
        public final InterfaceC4438p f24664d;

        /* renamed from: e */
        public final InterfaceC6095s f24665e;

        /* renamed from: f */
        public final C4188g f24666f;

        /* renamed from: h */
        public volatile boolean f24668h;

        /* renamed from: j */
        public long f24670j;

        /* renamed from: l */
        public InterfaceC6086n0 f24672l;

        /* renamed from: m */
        public boolean f24673m;

        /* renamed from: g */
        public final C6076i0 f24667g = new C6076i0();

        /* renamed from: i */
        public boolean f24669i = true;

        /* renamed from: a */
        public final long f24661a = C74793n.m235080a();

        /* renamed from: k */
        public C36137f f24671k = m21264h(0);

        public b(Uri uri, InterfaceC4223a interfaceC4223a, InterfaceC4438p interfaceC4438p, InterfaceC6095s interfaceC6095s, C4188g c4188g) {
            this.f24662b = uri;
            this.f24663c = new C36144m(interfaceC4223a);
            this.f24664d = interfaceC4438p;
            this.f24665e = interfaceC6095s;
            this.f24666f = c4188g;
        }

        @Override // androidx.media3.exoplayer.source.C4430h.a
        /* renamed from: a */
        public void mo21130a(C4212y c4212y) {
            long jMax = !this.f24673m ? this.f24670j : Math.max(C4439q.this.m21233N(true), this.f24670j);
            int iM19404a = c4212y.m19404a();
            InterfaceC6086n0 interfaceC6086n0 = (InterfaceC6086n0) C4176a.m19074e(this.f24672l);
            interfaceC6086n0.m27025b(c4212y, iM19404a);
            interfaceC6086n0.mo21329e(jMax, 1, iM19404a, 0, null);
            this.f24673m = true;
        }

        @Override // androidx.media3.exoplayer.upstream.Loader.InterfaceC4458e
        /* renamed from: b */
        public void mo21263b() {
            this.f24668h = true;
        }

        /* renamed from: h */
        public final C36137f m21264h(long j14) {
            return new C36137f.b().m108199i(this.f24662b).m108198h(j14).m108196f(C4439q.this.f24645l).m108192b(6).m108195e(C4439q.f24619Q).m108191a();
        }

        /* renamed from: i */
        public final void m21265i(long j14, long j15) {
            this.f24667g.f31821a = j14;
            this.f24670j = j15;
            this.f24669i = true;
            this.f24673m = false;
        }

        @Override // androidx.media3.exoplayer.upstream.Loader.InterfaceC4458e
        public void load() throws IOException {
            int iMo21207b = 0;
            while (iMo21207b == 0 && !this.f24668h) {
                try {
                    long j14 = this.f24667g.f31821a;
                    C36137f c36137fM21264h = m21264h(j14);
                    this.f24671k = c36137fM21264h;
                    long jMo19440a = this.f24663c.mo19440a(c36137fM21264h);
                    if (this.f24668h) {
                        if (iMo21207b != 1 && this.f24664d.mo21208c() != -1) {
                            this.f24667g.f31821a = this.f24664d.mo21208c();
                        }
                        C36136e.m108184a(this.f24663c);
                        return;
                    }
                    if (jMo19440a != -1) {
                        jMo19440a += j14;
                        C4439q.this.m21240W();
                    }
                    long j15 = jMo19440a;
                    C4439q.this.f24655v = IcyHeaders.m21602a(this.f24663c.mo19451c());
                    InterfaceC24014k c4430h = this.f24663c;
                    if (C4439q.this.f24655v != null && C4439q.this.f24655v.f25072i != -1) {
                        c4430h = new C4430h(this.f24663c, C4439q.this.f24655v.f25072i, this);
                        InterfaceC6086n0 interfaceC6086n0M21234O = C4439q.this.m21234O();
                        this.f24672l = interfaceC6086n0M21234O;
                        interfaceC6086n0M21234O.mo21330f(C4439q.f24620R);
                    }
                    this.f24664d.mo21209d(c4430h, this.f24662b, this.f24663c.mo19451c(), j14, j15, this.f24665e);
                    if (C4439q.this.f24655v != null) {
                        this.f24664d.mo21210e();
                    }
                    if (this.f24669i) {
                        this.f24664d.mo21206a(j14, this.f24670j);
                        this.f24669i = false;
                    }
                    while (iMo21207b == 0 && !this.f24668h) {
                        try {
                            this.f24666f.m19148a();
                            iMo21207b = this.f24664d.mo21207b(this.f24667g);
                            long jMo21208c = this.f24664d.mo21208c();
                            if (jMo21208c > C4439q.this.f24646m + j14) {
                                this.f24666f.m19150c();
                                C4439q.this.f24652s.post(C4439q.this.f24651r);
                                j14 = jMo21208c;
                            }
                        } catch (InterruptedException unused) {
                            throw new InterruptedIOException();
                        }
                    }
                    if (iMo21207b == 1) {
                        iMo21207b = 0;
                    } else if (this.f24664d.mo21208c() != -1) {
                        this.f24667g.f31821a = this.f24664d.mo21208c();
                    }
                    C36136e.m108184a(this.f24663c);
                } catch (Throwable th4) {
                    if (iMo21207b != 1 && this.f24664d.mo21208c() != -1) {
                        this.f24667g.f31821a = this.f24664d.mo21208c();
                    }
                    C36136e.m108184a(this.f24663c);
                    throw th4;
                }
            }
        }
    }

    /* compiled from: ProgressiveMediaPeriod.java */
    /* renamed from: androidx.media3.exoplayer.source.q$c */
    public interface c {
        /* renamed from: o */
        void mo21266o(long j14, boolean z14, boolean z15);
    }

    /* compiled from: ProgressiveMediaPeriod.java */
    /* renamed from: androidx.media3.exoplayer.source.q$d */
    public final class d implements InterfaceC74776c0 {

        /* renamed from: a */
        public final int f24675a;

        public d(int i14) {
            this.f24675a = i14;
        }

        @Override // p632u5.InterfaceC74776c0
        /* renamed from: a */
        public int mo21082a(C4350h1 c4350h1, DecoderInputBuffer decoderInputBuffer, int i14) {
            return C4439q.this.m21246b0(this.f24675a, c4350h1, decoderInputBuffer, i14);
        }

        @Override // p632u5.InterfaceC74776c0
        /* renamed from: b */
        public void mo21083b() throws IOException {
            C4439q.this.m21239V(this.f24675a);
        }

        @Override // p632u5.InterfaceC74776c0
        /* renamed from: c */
        public int mo21084c(long j14) {
            return C4439q.this.m21250f0(this.f24675a, j14);
        }

        @Override // p632u5.InterfaceC74776c0
        public boolean isReady() {
            return C4439q.this.m21235Q(this.f24675a);
        }
    }

    /* compiled from: ProgressiveMediaPeriod.java */
    /* renamed from: androidx.media3.exoplayer.source.q$e */
    public static final class e {

        /* renamed from: a */
        public final int f24677a;

        /* renamed from: b */
        public final boolean f24678b;

        public e(int i14, boolean z14) {
            this.f24677a = i14;
            this.f24678b = z14;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && e.class == obj.getClass()) {
                e eVar = (e) obj;
                if (this.f24677a == eVar.f24677a && this.f24678b == eVar.f24678b) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return (this.f24677a * 31) + (this.f24678b ? 1 : 0);
        }
    }

    /* compiled from: ProgressiveMediaPeriod.java */
    /* renamed from: androidx.media3.exoplayer.source.q$f */
    public static final class f {

        /* renamed from: a */
        public final C74788i0 f24679a;

        /* renamed from: b */
        public final boolean[] f24680b;

        /* renamed from: c */
        public final boolean[] f24681c;

        /* renamed from: d */
        public final boolean[] f24682d;

        public f(C74788i0 c74788i0, boolean[] zArr) {
            this.f24679a = c74788i0;
            this.f24680b = zArr;
            int i14 = c74788i0.f302374a;
            this.f24681c = new boolean[i14];
            this.f24682d = new boolean[i14];
        }
    }

    public C4439q(Uri uri, InterfaceC4223a interfaceC4223a, InterfaceC4438p interfaceC4438p, InterfaceC4328c interfaceC4328c, InterfaceC4327b.a aVar, InterfaceC4462b interfaceC4462b, InterfaceC4435m.a aVar2, c cVar, InterfaceC84841b interfaceC84841b, String str, int i14, long j14) {
        this.f24637d = uri;
        this.f24638e = interfaceC4223a;
        this.f24639f = interfaceC4328c;
        this.f24642i = aVar;
        this.f24640g = interfaceC4462b;
        this.f24641h = aVar2;
        this.f24643j = cVar;
        this.f24644k = interfaceC84841b;
        this.f24645l = str;
        this.f24646m = i14;
        this.f24648o = interfaceC4438p;
        this.f24624D = j14;
        this.f24653t = j14 != -9223372036854775807L;
        this.f24649p = new C4188g();
        this.f24650q = new Runnable() { // from class: u5.x
            @Override // java.lang.Runnable
            public final void run() {
                this.f302422d.m21223R();
            }
        };
        this.f24651r = new Runnable() { // from class: u5.y
            @Override // java.lang.Runnable
            public final void run() {
                C4439q.m21226w(this.f302423d);
            }
        };
        this.f24652s = C4197k0.m19184A();
        this.f24657x = new e[0];
        this.f24656w = new C4442t[0];
        this.f24632L = -9223372036854775807L;
        this.f24626F = 1;
    }

    /* renamed from: L */
    public static Map<String, String> m21221L() {
        HashMap map = new HashMap();
        map.put("Icy-MetaData", "1");
        return Collections.unmodifiableMap(map);
    }

    /* renamed from: P */
    private boolean m21222P() {
        return this.f24632L != -9223372036854775807L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: R */
    public void m21223R() {
        if (this.f24636P || this.f24659z || !this.f24658y || this.f24623C == null) {
            return;
        }
        for (C4442t c4442t : this.f24656w) {
            if (c4442t.m21300C() == null) {
                return;
            }
        }
        this.f24649p.m19150c();
        int length = this.f24656w.length;
        C24000c0[] c24000c0Arr = new C24000c0[length];
        boolean[] zArr = new boolean[length];
        for (int i14 = 0; i14 < length; i14++) {
            C4165a c4165aM18904H = (C4165a) C4176a.m19074e(this.f24656w[i14].m21300C());
            String str = c4165aM18904H.f22776l;
            boolean zM70763o = C24025v.m70763o(str);
            boolean z14 = zM70763o || C24025v.m70766r(str);
            zArr[i14] = z14;
            this.f24621A = z14 | this.f24621A;
            IcyHeaders icyHeaders = this.f24655v;
            if (icyHeaders != null) {
                if (zM70763o || this.f24657x[i14].f24678b) {
                    Metadata metadata = c4165aM18904H.f22774j;
                    c4165aM18904H = c4165aM18904H.m18866a().m18924b0(metadata == null ? new Metadata(icyHeaders) : metadata.m18841a(icyHeaders)).m18904H();
                }
                if (zM70763o && c4165aM18904H.f22770f == -1 && c4165aM18904H.f22771g == -1 && icyHeaders.f25067d != -1) {
                    c4165aM18904H = c4165aM18904H.m18866a().m18906J(icyHeaders.f25067d).m18904H();
                }
            }
            c24000c0Arr[i14] = new C24000c0(Integer.toString(i14), c4165aM18904H.m18867b(this.f24639f.mo20042c(c4165aM18904H)));
        }
        this.f24622B = new f(new C74788i0(c24000c0Arr), zArr);
        this.f24659z = true;
        ((InterfaceC4433k.a) C4176a.m19074e(this.f24654u)).mo20289f(this);
    }

    /* renamed from: w */
    public static /* synthetic */ void m21226w(C4439q c4439q) {
        if (c4439q.f24636P) {
            return;
        }
        ((InterfaceC4433k.a) C4176a.m19074e(c4439q.f24654u)).mo20298j(c4439q);
    }

    /* renamed from: J */
    public final void m21230J() {
        C4176a.m19076g(this.f24659z);
        C4176a.m19074e(this.f24622B);
        C4176a.m19074e(this.f24623C);
    }

    /* renamed from: K */
    public final boolean m21231K(b bVar, int i14) {
        InterfaceC6078j0 interfaceC6078j0;
        if (this.f24630J || !((interfaceC6078j0 = this.f24623C) == null || interfaceC6078j0.mo21257j() == -9223372036854775807L)) {
            this.f24634N = i14;
            return true;
        }
        if (this.f24659z && !m21252h0()) {
            this.f24633M = true;
            return false;
        }
        this.f24628H = this.f24659z;
        this.f24631K = 0L;
        this.f24634N = 0;
        for (C4442t c4442t : this.f24656w) {
            c4442t.m21315R();
        }
        bVar.m21265i(0L, 0L);
        return true;
    }

    /* renamed from: M */
    public final int m21232M() {
        int iM21301D = 0;
        for (C4442t c4442t : this.f24656w) {
            iM21301D += c4442t.m21301D();
        }
        return iM21301D;
    }

    /* renamed from: N */
    public final long m21233N(boolean z14) {
        long jMax = Long.MIN_VALUE;
        for (int i14 = 0; i14 < this.f24656w.length; i14++) {
            if (z14 || ((f) C4176a.m19074e(this.f24622B)).f24681c[i14]) {
                jMax = Math.max(jMax, this.f24656w[i14].m21345w());
            }
        }
        return jMax;
    }

    /* renamed from: O */
    public InterfaceC6086n0 m21234O() {
        return m21245a0(new e(0, true));
    }

    /* renamed from: Q */
    public boolean m21235Q(int i14) {
        return !m21252h0() && this.f24656w[i14].m21305H(this.f24635O);
    }

    /* renamed from: S */
    public final void m21236S(int i14) {
        m21230J();
        f fVar = this.f24622B;
        boolean[] zArr = fVar.f24682d;
        if (zArr[i14]) {
            return;
        }
        C4165a c4165aM70547a = fVar.f24679a.m235076b(i14).m70547a(0);
        this.f24641h.m21163h(C24025v.m70759k(c4165aM70547a.f22776l), c4165aM70547a, 0, null, this.f24631K);
        zArr[i14] = true;
    }

    /* renamed from: T */
    public final void m21237T(int i14) {
        m21230J();
        boolean[] zArr = this.f24622B.f24680b;
        if (this.f24633M && zArr[i14]) {
            if (this.f24656w[i14].m21305H(false)) {
                return;
            }
            this.f24632L = 0L;
            this.f24633M = false;
            this.f24628H = true;
            this.f24631K = 0L;
            this.f24634N = 0;
            for (C4442t c4442t : this.f24656w) {
                c4442t.m21315R();
            }
            ((InterfaceC4433k.a) C4176a.m19074e(this.f24654u)).mo20298j(this);
        }
    }

    /* renamed from: U */
    public void m21238U() throws IOException {
        this.f24647n.m21381k(this.f24640g.mo21396d(this.f24626F));
    }

    /* renamed from: V */
    public void m21239V(int i14) throws IOException {
        this.f24656w[i14].m21307J();
        m21238U();
    }

    /* renamed from: W */
    public final void m21240W() {
        this.f24652s.post(new Runnable() { // from class: u5.w
            @Override // java.lang.Runnable
            public final void run() {
                this.f302421d.f24630J = true;
            }
        });
    }

    @Override // androidx.media3.exoplayer.upstream.Loader.InterfaceC4455b
    /* renamed from: X, reason: merged with bridge method [inline-methods] */
    public void mo20503n(b bVar, long j14, long j15, boolean z14) {
        C36144m c36144m = bVar.f24663c;
        C74793n c74793n = new C74793n(bVar.f24661a, bVar.f24671k, c36144m.m108207p(), c36144m.m108208q(), j14, j15, c36144m.m108206o());
        this.f24640g.m21398a(bVar.f24661a);
        this.f24641h.m21166k(c74793n, 1, -1, null, 0, null, bVar.f24670j, this.f24624D);
        if (z14) {
            return;
        }
        for (C4442t c4442t : this.f24656w) {
            c4442t.m21315R();
        }
        if (this.f24629I > 0) {
            ((InterfaceC4433k.a) C4176a.m19074e(this.f24654u)).mo20298j(this);
        }
    }

    @Override // androidx.media3.exoplayer.upstream.Loader.InterfaceC4455b
    /* renamed from: Y, reason: merged with bridge method [inline-methods] */
    public void mo20504s(b bVar, long j14, long j15) {
        InterfaceC6078j0 interfaceC6078j0;
        if (this.f24624D == -9223372036854775807L && (interfaceC6078j0 = this.f24623C) != null) {
            boolean zMo26901f = interfaceC6078j0.mo26901f();
            long jM21233N = m21233N(true);
            long j16 = jM21233N == Long.MIN_VALUE ? 0L : jM21233N + ConfigurationKt.DEFAULT_LOG_DISPATCH_DELAY;
            this.f24624D = j16;
            this.f24643j.mo21266o(j16, zMo26901f, this.f24625E);
        }
        C36144m c36144m = bVar.f24663c;
        C74793n c74793n = new C74793n(bVar.f24661a, bVar.f24671k, c36144m.m108207p(), c36144m.m108208q(), j14, j15, c36144m.m108206o());
        this.f24640g.m21398a(bVar.f24661a);
        this.f24641h.m21169n(c74793n, 1, -1, null, 0, null, bVar.f24670j, this.f24624D);
        this.f24635O = true;
        ((InterfaceC4433k.a) C4176a.m19074e(this.f24654u)).mo20298j(this);
    }

    @Override // androidx.media3.exoplayer.upstream.Loader.InterfaceC4455b
    /* renamed from: Z, reason: merged with bridge method [inline-methods] */
    public Loader.C4456c mo20502f(b bVar, long j14, long j15, IOException iOException, int i14) {
        b bVar2;
        Loader.C4456c c4456cM21375g;
        C36144m c36144m = bVar.f24663c;
        C74793n c74793n = new C74793n(bVar.f24661a, bVar.f24671k, c36144m.m108207p(), c36144m.m108208q(), j14, j15, c36144m.m108206o());
        long jMo21395c = this.f24640g.mo21395c(new InterfaceC4462b.c(c74793n, new C74794o(1, -1, null, 0, null, C4197k0.m19307x1(bVar.f24670j), C4197k0.m19307x1(this.f24624D)), iOException, i14));
        if (jMo21395c == -9223372036854775807L) {
            c4456cM21375g = Loader.f24801g;
            bVar2 = bVar;
        } else {
            int iM21232M = m21232M();
            bVar2 = bVar;
            c4456cM21375g = m21231K(bVar2, iM21232M) ? Loader.m21375g(iM21232M > this.f24634N, jMo21395c) : Loader.f24800f;
        }
        boolean zM21387c = c4456cM21375g.m21387c();
        this.f24641h.m21171p(c74793n, 1, -1, null, 0, null, bVar2.f24670j, this.f24624D, iOException, !zM21387c);
        if (!zM21387c) {
            this.f24640g.m21398a(bVar2.f24661a);
        }
        return c4456cM21375g;
    }

    @Override // p037b6.InterfaceC6095s
    /* renamed from: a */
    public void mo21244a(final InterfaceC6078j0 interfaceC6078j0) {
        this.f24652s.post(new Runnable() { // from class: u5.z
            @Override // java.lang.Runnable
            public final void run() {
                this.f302424d.m21249e0(interfaceC6078j0);
            }
        });
    }

    /* renamed from: a0 */
    public final InterfaceC6086n0 m21245a0(e eVar) {
        int length = this.f24656w.length;
        for (int i14 = 0; i14 < length; i14++) {
            if (eVar.equals(this.f24657x[i14])) {
                return this.f24656w[i14];
            }
        }
        C4442t c4442tM21297k = C4442t.m21297k(this.f24644k, this.f24639f, this.f24642i);
        c4442tM21297k.m21323Z(this);
        int i15 = length + 1;
        e[] eVarArr = (e[]) Arrays.copyOf(this.f24657x, i15);
        eVarArr[length] = eVar;
        this.f24657x = (e[]) C4197k0.m19263j(eVarArr);
        C4442t[] c4442tArr = (C4442t[]) Arrays.copyOf(this.f24656w, i15);
        c4442tArr[length] = c4442tM21297k;
        this.f24656w = (C4442t[]) C4197k0.m19263j(c4442tArr);
        return c4442tM21297k;
    }

    @Override // androidx.media3.exoplayer.source.InterfaceC4433k, androidx.media3.exoplayer.source.InterfaceC4443u
    /* renamed from: b */
    public long mo21065b() {
        long jM21233N;
        m21230J();
        if (this.f24635O || this.f24629I == 0) {
            return Long.MIN_VALUE;
        }
        if (m21222P()) {
            return this.f24632L;
        }
        if (this.f24621A) {
            int length = this.f24656w.length;
            jM21233N = Long.MAX_VALUE;
            for (int i14 = 0; i14 < length; i14++) {
                f fVar = this.f24622B;
                if (fVar.f24680b[i14] && fVar.f24681c[i14] && !this.f24656w[i14].m21304G()) {
                    jM21233N = Math.min(jM21233N, this.f24656w[i14].m21345w());
                }
            }
        } else {
            jM21233N = Long.MAX_VALUE;
        }
        if (jM21233N == Long.MAX_VALUE) {
            jM21233N = m21233N(false);
        }
        return jM21233N == Long.MIN_VALUE ? this.f24631K : jM21233N;
    }

    /* renamed from: b0 */
    public int m21246b0(int i14, C4350h1 c4350h1, DecoderInputBuffer decoderInputBuffer, int i15) {
        if (m21252h0()) {
            return -3;
        }
        m21236S(i14);
        int iM21312O = this.f24656w[i14].m21312O(c4350h1, decoderInputBuffer, i15, this.f24635O);
        if (iM21312O == -3) {
            m21237T(i14);
        }
        return iM21312O;
    }

    /* renamed from: c0 */
    public void m21247c0() {
        if (this.f24659z) {
            for (C4442t c4442t : this.f24656w) {
                c4442t.m21311N();
            }
        }
        this.f24647n.m21383m(this);
        this.f24652s.removeCallbacksAndMessages(null);
        this.f24654u = null;
        this.f24636P = true;
    }

    @Override // androidx.media3.exoplayer.source.InterfaceC4433k, androidx.media3.exoplayer.source.InterfaceC4443u
    /* renamed from: d */
    public boolean mo21067d(C4373k1 c4373k1) {
        if (this.f24635O || this.f24647n.m21378h() || this.f24633M) {
            return false;
        }
        if (this.f24659z && this.f24629I == 0) {
            return false;
        }
        boolean zM19152e = this.f24649p.m19152e();
        if (this.f24647n.m21379i()) {
            return zM19152e;
        }
        m21251g0();
        return true;
    }

    /* renamed from: d0 */
    public final boolean m21248d0(boolean[] zArr, long j14) {
        int length = this.f24656w.length;
        for (int i14 = 0; i14 < length; i14++) {
            C4442t c4442t = this.f24656w[i14];
            if (!(this.f24653t ? c4442t.m21318U(c4442t.m21344v()) : c4442t.m21319V(j14, false)) && (zArr[i14] || !this.f24621A)) {
                return false;
            }
        }
        return true;
    }

    @Override // androidx.media3.exoplayer.source.InterfaceC4433k, androidx.media3.exoplayer.source.InterfaceC4443u
    /* renamed from: e */
    public long mo21068e() {
        return mo21065b();
    }

    /* renamed from: e0 */
    public final void m21249e0(InterfaceC6078j0 interfaceC6078j0) {
        this.f24623C = this.f24655v == null ? interfaceC6078j0 : new InterfaceC6078j0.b(-9223372036854775807L);
        if (interfaceC6078j0.mo21257j() == -9223372036854775807L && this.f24624D != -9223372036854775807L) {
            this.f24623C = new a(this.f24623C);
        }
        this.f24624D = this.f24623C.mo21257j();
        boolean z14 = !this.f24630J && interfaceC6078j0.mo21257j() == -9223372036854775807L;
        this.f24625E = z14;
        this.f24626F = z14 ? 7 : 1;
        this.f24643j.mo21266o(this.f24624D, interfaceC6078j0.mo26901f(), this.f24625E);
        if (this.f24659z) {
            return;
        }
        m21223R();
    }

    /* renamed from: f0 */
    public int m21250f0(int i14, long j14) throws Throwable {
        if (m21252h0()) {
            return 0;
        }
        m21236S(i14);
        C4442t c4442t = this.f24656w[i14];
        int iM21299B = c4442t.m21299B(j14, this.f24635O);
        c4442t.m21325a0(iM21299B);
        if (iM21299B == 0) {
            m21237T(i14);
        }
        return iM21299B;
    }

    @Override // androidx.media3.exoplayer.source.InterfaceC4433k
    /* renamed from: g */
    public long mo21069g(long j14, C4382m2 c4382m2) {
        m21230J();
        if (!this.f24623C.mo26901f()) {
            return 0L;
        }
        InterfaceC6078j0.a aVarMo26900c = this.f24623C.mo26900c(j14);
        return c4382m2.m20627a(j14, aVarMo26900c.f31822a.f31827a, aVarMo26900c.f31823b.f31827a);
    }

    /* renamed from: g0 */
    public final void m21251g0() {
        b bVar = new b(this.f24637d, this.f24638e, this.f24648o, this, this.f24649p);
        if (this.f24659z) {
            C4176a.m19076g(m21222P());
            long j14 = this.f24624D;
            if (j14 != -9223372036854775807L && this.f24632L > j14) {
                this.f24635O = true;
                this.f24632L = -9223372036854775807L;
                return;
            }
            bVar.m21265i(((InterfaceC6078j0) C4176a.m19074e(this.f24623C)).mo26900c(this.f24632L).f31822a.f31828b, this.f24632L);
            for (C4442t c4442t : this.f24656w) {
                c4442t.m21321X(this.f24632L);
            }
            this.f24632L = -9223372036854775807L;
        }
        this.f24634N = m21232M();
        this.f24641h.m21175t(new C74793n(bVar.f24661a, bVar.f24671k, this.f24647n.m21384n(bVar, this, this.f24640g.mo21396d(this.f24626F))), 1, -1, null, 0, null, bVar.f24670j, this.f24624D);
    }

    @Override // androidx.media3.exoplayer.source.InterfaceC4433k
    /* renamed from: h */
    public long mo21070h(long j14) {
        m21230J();
        boolean[] zArr = this.f24622B.f24680b;
        if (!this.f24623C.mo26901f()) {
            j14 = 0;
        }
        int i14 = 0;
        this.f24628H = false;
        this.f24631K = j14;
        if (m21222P()) {
            this.f24632L = j14;
            return j14;
        }
        if (this.f24626F == 7 || !m21248d0(zArr, j14)) {
            this.f24633M = false;
            this.f24632L = j14;
            this.f24635O = false;
            if (this.f24647n.m21379i()) {
                C4442t[] c4442tArr = this.f24656w;
                int length = c4442tArr.length;
                while (i14 < length) {
                    c4442tArr[i14].m21338p();
                    i14++;
                }
                this.f24647n.m21376e();
                return j14;
            }
            this.f24647n.m21377f();
            C4442t[] c4442tArr2 = this.f24656w;
            int length2 = c4442tArr2.length;
            while (i14 < length2) {
                c4442tArr2[i14].m21315R();
                i14++;
            }
        }
        return j14;
    }

    /* renamed from: h0 */
    public final boolean m21252h0() {
        return this.f24628H || m21222P();
    }

    @Override // androidx.media3.exoplayer.source.InterfaceC4433k
    /* renamed from: i */
    public long mo21071i() {
        if (!this.f24628H) {
            return -9223372036854775807L;
        }
        if (!this.f24635O && m21232M() <= this.f24634N) {
            return -9223372036854775807L;
        }
        this.f24628H = false;
        return this.f24631K;
    }

    @Override // androidx.media3.exoplayer.source.InterfaceC4433k, androidx.media3.exoplayer.source.InterfaceC4443u
    public boolean isLoading() {
        return this.f24647n.m21379i() && this.f24649p.m19151d();
    }

    @Override // androidx.media3.exoplayer.upstream.Loader.InterfaceC4459f
    /* renamed from: j */
    public void mo21253j() {
        for (C4442t c4442t : this.f24656w) {
            c4442t.m21313P();
        }
        this.f24648o.release();
    }

    @Override // p037b6.InterfaceC6095s
    /* renamed from: k */
    public void mo21254k() {
        this.f24658y = true;
        this.f24652s.post(this.f24650q);
    }

    @Override // androidx.media3.exoplayer.source.InterfaceC4433k
    /* renamed from: l */
    public C74788i0 mo21072l() {
        m21230J();
        return this.f24622B.f24679a;
    }

    @Override // p037b6.InterfaceC6095s
    /* renamed from: m */
    public InterfaceC6086n0 mo21255m(int i14, int i15) {
        return m21245a0(new e(i14, false));
    }

    @Override // androidx.media3.exoplayer.source.C4442t.d
    /* renamed from: o */
    public void mo21256o(C4165a c4165a) {
        this.f24652s.post(this.f24650q);
    }

    @Override // androidx.media3.exoplayer.source.InterfaceC4433k
    /* renamed from: p */
    public long mo21076p(InterfaceC81602y[] interfaceC81602yArr, boolean[] zArr, InterfaceC74776c0[] interfaceC74776c0Arr, boolean[] zArr2, long j14) {
        InterfaceC81602y interfaceC81602y;
        m21230J();
        f fVar = this.f24622B;
        C74788i0 c74788i0 = fVar.f24679a;
        boolean[] zArr3 = fVar.f24681c;
        int i14 = this.f24629I;
        int i15 = 0;
        for (int i16 = 0; i16 < interfaceC81602yArr.length; i16++) {
            InterfaceC74776c0 interfaceC74776c0 = interfaceC74776c0Arr[i16];
            if (interfaceC74776c0 != null && (interfaceC81602yArr[i16] == null || !zArr[i16])) {
                int i17 = ((d) interfaceC74776c0).f24675a;
                C4176a.m19076g(zArr3[i17]);
                this.f24629I--;
                zArr3[i17] = false;
                interfaceC74776c0Arr[i16] = null;
            }
        }
        boolean z14 = !this.f24653t && (!this.f24627G ? j14 == 0 : i14 != 0);
        for (int i18 = 0; i18 < interfaceC81602yArr.length; i18++) {
            if (interfaceC74776c0Arr[i18] == null && (interfaceC81602y = interfaceC81602yArr[i18]) != null) {
                C4176a.m19076g(interfaceC81602y.length() == 1);
                C4176a.m19076g(interfaceC81602y.mo21189d(0) == 0);
                int iM235078d = c74788i0.m235078d(interfaceC81602y.mo21193h());
                C4176a.m19076g(!zArr3[iM235078d]);
                this.f24629I++;
                zArr3[iM235078d] = true;
                interfaceC74776c0Arr[i18] = new d(iM235078d);
                zArr2[i18] = true;
                if (!z14) {
                    C4442t c4442t = this.f24656w[iM235078d];
                    z14 = (c4442t.m21348z() == 0 || c4442t.m21319V(j14, true)) ? false : true;
                }
            }
        }
        if (this.f24629I == 0) {
            this.f24633M = false;
            this.f24628H = false;
            if (this.f24647n.m21379i()) {
                C4442t[] c4442tArr = this.f24656w;
                int length = c4442tArr.length;
                while (i15 < length) {
                    c4442tArr[i15].m21338p();
                    i15++;
                }
                this.f24647n.m21376e();
            } else {
                C4442t[] c4442tArr2 = this.f24656w;
                int length2 = c4442tArr2.length;
                while (i15 < length2) {
                    c4442tArr2[i15].m21315R();
                    i15++;
                }
            }
        } else if (z14) {
            j14 = mo21070h(j14);
            while (i15 < interfaceC74776c0Arr.length) {
                if (interfaceC74776c0Arr[i15] != null) {
                    zArr2[i15] = true;
                }
                i15++;
            }
        }
        this.f24627G = true;
        return j14;
    }

    @Override // androidx.media3.exoplayer.source.InterfaceC4433k
    /* renamed from: q */
    public void mo21077q() throws IOException {
        m21238U();
        if (this.f24635O && !this.f24659z) {
            throw ParserException.m18851a("Loading finished before preparation is complete.", null);
        }
    }

    @Override // androidx.media3.exoplayer.source.InterfaceC4433k
    /* renamed from: r */
    public void mo21078r(InterfaceC4433k.a aVar, long j14) {
        this.f24654u = aVar;
        this.f24649p.m19152e();
        m21251g0();
    }

    @Override // androidx.media3.exoplayer.source.InterfaceC4433k
    /* renamed from: t */
    public void mo21080t(long j14, boolean z14) {
        if (this.f24653t) {
            return;
        }
        m21230J();
        if (m21222P()) {
            return;
        }
        boolean[] zArr = this.f24622B.f24681c;
        int length = this.f24656w.length;
        for (int i14 = 0; i14 < length; i14++) {
            this.f24656w[i14].m21337o(j14, z14, zArr[i14]);
        }
    }

    @Override // androidx.media3.exoplayer.source.InterfaceC4433k, androidx.media3.exoplayer.source.InterfaceC4443u
    /* renamed from: c */
    public void mo21066c(long j14) {
    }
}
