package p200e5;

import android.content.Context;
import android.graphics.Point;
import android.os.Looper;
import android.view.accessibility.CaptioningManager;
import androidx.media3.common.util.C4197k0;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import nm3.AbstractC55507l0;
import nm3.AbstractC55510m0;
import nm3.AbstractC55519p0;

/* compiled from: TrackSelectionParameters.java */
/* renamed from: e5.e0 */
/* loaded from: classes.dex */
public class C24004e0 {

    /* renamed from: C */
    public static final C24004e0 f84374C;

    /* renamed from: D */
    @Deprecated
    public static final C24004e0 f84375D;

    /* renamed from: E */
    public static final String f84376E;

    /* renamed from: F */
    public static final String f84377F;

    /* renamed from: G */
    public static final String f84378G;

    /* renamed from: H */
    public static final String f84379H;

    /* renamed from: I */
    public static final String f84380I;

    /* renamed from: J */
    public static final String f84381J;

    /* renamed from: K */
    public static final String f84382K;

    /* renamed from: L */
    public static final String f84383L;

    /* renamed from: M */
    public static final String f84384M;

    /* renamed from: N */
    public static final String f84385N;

    /* renamed from: O */
    public static final String f84386O;

    /* renamed from: P */
    public static final String f84387P;

    /* renamed from: Q */
    public static final String f84388Q;

    /* renamed from: R */
    public static final String f84389R;

    /* renamed from: S */
    public static final String f84390S;

    /* renamed from: T */
    public static final String f84391T;

    /* renamed from: U */
    public static final String f84392U;

    /* renamed from: V */
    public static final String f84393V;

    /* renamed from: W */
    public static final String f84394W;

    /* renamed from: X */
    public static final String f84395X;

    /* renamed from: Y */
    public static final String f84396Y;

    /* renamed from: Z */
    public static final String f84397Z;

    /* renamed from: a0 */
    public static final String f84398a0;

    /* renamed from: b0 */
    public static final String f84399b0;

    /* renamed from: c0 */
    public static final String f84400c0;

    /* renamed from: d0 */
    public static final String f84401d0;

    /* renamed from: e0 */
    public static final String f84402e0;

    /* renamed from: f0 */
    public static final String f84403f0;

    /* renamed from: g0 */
    public static final String f84404g0;

    /* renamed from: h0 */
    public static final String f84405h0;

    /* renamed from: i0 */
    public static final String f84406i0;

    /* renamed from: j0 */
    @Deprecated
    public static final InterfaceC24009h<C24004e0> f84407j0;

    /* renamed from: A */
    public final AbstractC55510m0<C24000c0, C24002d0> f84408A;

    /* renamed from: B */
    public final AbstractC55519p0<Integer> f84409B;

    /* renamed from: a */
    public final int f84410a;

    /* renamed from: b */
    public final int f84411b;

    /* renamed from: c */
    public final int f84412c;

    /* renamed from: d */
    public final int f84413d;

    /* renamed from: e */
    public final int f84414e;

    /* renamed from: f */
    public final int f84415f;

    /* renamed from: g */
    public final int f84416g;

    /* renamed from: h */
    public final int f84417h;

    /* renamed from: i */
    public final int f84418i;

    /* renamed from: j */
    public final int f84419j;

    /* renamed from: k */
    public final boolean f84420k;

    /* renamed from: l */
    public final AbstractC55507l0<String> f84421l;

    /* renamed from: m */
    public final int f84422m;

    /* renamed from: n */
    public final AbstractC55507l0<String> f84423n;

    /* renamed from: o */
    public final int f84424o;

    /* renamed from: p */
    public final int f84425p;

    /* renamed from: q */
    public final int f84426q;

    /* renamed from: r */
    public final AbstractC55507l0<String> f84427r;

    /* renamed from: s */
    public final b f84428s;

    /* renamed from: t */
    public final AbstractC55507l0<String> f84429t;

    /* renamed from: u */
    public final int f84430u;

    /* renamed from: v */
    public final int f84431v;

    /* renamed from: w */
    public final boolean f84432w;

    /* renamed from: x */
    public final boolean f84433x;

    /* renamed from: y */
    public final boolean f84434y;

    /* renamed from: z */
    public final boolean f84435z;

    /* compiled from: TrackSelectionParameters.java */
    /* renamed from: e5.e0$b */
    public static final class b {

        /* renamed from: d */
        public static final b f84436d = new a().m70560d();

        /* renamed from: e */
        public static final String f84437e = C4197k0.m19193E0(1);

        /* renamed from: f */
        public static final String f84438f = C4197k0.m19193E0(2);

        /* renamed from: g */
        public static final String f84439g = C4197k0.m19193E0(3);

        /* renamed from: a */
        public final int f84440a;

        /* renamed from: b */
        public final boolean f84441b;

        /* renamed from: c */
        public final boolean f84442c;

        /* compiled from: TrackSelectionParameters.java */
        /* renamed from: e5.e0$b$a */
        public static final class a {

            /* renamed from: a */
            public int f84443a = 0;

            /* renamed from: b */
            public boolean f84444b = false;

            /* renamed from: c */
            public boolean f84445c = false;

            /* renamed from: d */
            public b m70560d() {
                return new b(this);
            }
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && b.class == obj.getClass()) {
                b bVar = (b) obj;
                if (this.f84440a == bVar.f84440a && this.f84441b == bVar.f84441b && this.f84442c == bVar.f84442c) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return ((((this.f84440a + 31) * 31) + (this.f84441b ? 1 : 0)) * 31) + (this.f84442c ? 1 : 0);
        }

        public b(a aVar) {
            this.f84440a = aVar.f84443a;
            this.f84441b = aVar.f84444b;
            this.f84442c = aVar.f84445c;
        }
    }

    static {
        C24004e0 c24004e0Mo70589C = new c().mo70589C();
        f84374C = c24004e0Mo70589C;
        f84375D = c24004e0Mo70589C;
        f84376E = C4197k0.m19193E0(1);
        f84377F = C4197k0.m19193E0(2);
        f84378G = C4197k0.m19193E0(3);
        f84379H = C4197k0.m19193E0(4);
        f84380I = C4197k0.m19193E0(5);
        f84381J = C4197k0.m19193E0(6);
        f84382K = C4197k0.m19193E0(7);
        f84383L = C4197k0.m19193E0(8);
        f84384M = C4197k0.m19193E0(9);
        f84385N = C4197k0.m19193E0(10);
        f84386O = C4197k0.m19193E0(11);
        f84387P = C4197k0.m19193E0(12);
        f84388Q = C4197k0.m19193E0(13);
        f84389R = C4197k0.m19193E0(14);
        f84390S = C4197k0.m19193E0(15);
        f84391T = C4197k0.m19193E0(16);
        f84392U = C4197k0.m19193E0(17);
        f84393V = C4197k0.m19193E0(18);
        f84394W = C4197k0.m19193E0(19);
        f84395X = C4197k0.m19193E0(20);
        f84396Y = C4197k0.m19193E0(21);
        f84397Z = C4197k0.m19193E0(22);
        f84398a0 = C4197k0.m19193E0(23);
        f84399b0 = C4197k0.m19193E0(24);
        f84400c0 = C4197k0.m19193E0(25);
        f84401d0 = C4197k0.m19193E0(26);
        f84402e0 = C4197k0.m19193E0(27);
        f84403f0 = C4197k0.m19193E0(28);
        f84404g0 = C4197k0.m19193E0(29);
        f84405h0 = C4197k0.m19193E0(30);
        f84406i0 = C4197k0.m19193E0(31);
        f84407j0 = new C23997b();
    }

    public C24004e0(c cVar) {
        this.f84410a = cVar.f84448a;
        this.f84411b = cVar.f84449b;
        this.f84412c = cVar.f84450c;
        this.f84413d = cVar.f84451d;
        this.f84414e = cVar.f84452e;
        this.f84415f = cVar.f84453f;
        this.f84416g = cVar.f84454g;
        this.f84417h = cVar.f84455h;
        this.f84418i = cVar.f84456i;
        this.f84419j = cVar.f84457j;
        this.f84420k = cVar.f84458k;
        this.f84421l = cVar.f84459l;
        this.f84422m = cVar.f84460m;
        this.f84423n = cVar.f84461n;
        this.f84424o = cVar.f84462o;
        this.f84425p = cVar.f84463p;
        this.f84426q = cVar.f84464q;
        this.f84427r = cVar.f84465r;
        this.f84428s = cVar.f84466s;
        this.f84429t = cVar.f84467t;
        this.f84430u = cVar.f84468u;
        this.f84431v = cVar.f84469v;
        this.f84432w = cVar.f84470w;
        this.f84433x = cVar.f84471x;
        this.f84434y = cVar.f84472y;
        this.f84435z = cVar.f84473z;
        this.f84408A = AbstractC55510m0.m172917d(cVar.f84446A);
        this.f84409B = AbstractC55519p0.m172983w(cVar.f84447B);
    }

    /* renamed from: a */
    public c mo70556a() {
        return new c(this);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            C24004e0 c24004e0 = (C24004e0) obj;
            if (this.f84410a == c24004e0.f84410a && this.f84411b == c24004e0.f84411b && this.f84412c == c24004e0.f84412c && this.f84413d == c24004e0.f84413d && this.f84414e == c24004e0.f84414e && this.f84415f == c24004e0.f84415f && this.f84416g == c24004e0.f84416g && this.f84417h == c24004e0.f84417h && this.f84420k == c24004e0.f84420k && this.f84418i == c24004e0.f84418i && this.f84419j == c24004e0.f84419j && this.f84421l.equals(c24004e0.f84421l) && this.f84422m == c24004e0.f84422m && this.f84423n.equals(c24004e0.f84423n) && this.f84424o == c24004e0.f84424o && this.f84425p == c24004e0.f84425p && this.f84426q == c24004e0.f84426q && this.f84427r.equals(c24004e0.f84427r) && this.f84428s.equals(c24004e0.f84428s) && this.f84429t.equals(c24004e0.f84429t) && this.f84430u == c24004e0.f84430u && this.f84431v == c24004e0.f84431v && this.f84432w == c24004e0.f84432w && this.f84433x == c24004e0.f84433x && this.f84434y == c24004e0.f84434y && this.f84435z == c24004e0.f84435z && this.f84408A.equals(c24004e0.f84408A) && this.f84409B.equals(c24004e0.f84409B)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((((((((((((((((((((((((((((((((((((((((((((((((((((this.f84410a + 31) * 31) + this.f84411b) * 31) + this.f84412c) * 31) + this.f84413d) * 31) + this.f84414e) * 31) + this.f84415f) * 31) + this.f84416g) * 31) + this.f84417h) * 31) + (this.f84420k ? 1 : 0)) * 31) + this.f84418i) * 31) + this.f84419j) * 31) + this.f84421l.hashCode()) * 31) + this.f84422m) * 31) + this.f84423n.hashCode()) * 31) + this.f84424o) * 31) + this.f84425p) * 31) + this.f84426q) * 31) + this.f84427r.hashCode()) * 31) + this.f84428s.hashCode()) * 31) + this.f84429t.hashCode()) * 31) + this.f84430u) * 31) + this.f84431v) * 31) + (this.f84432w ? 1 : 0)) * 31) + (this.f84433x ? 1 : 0)) * 31) + (this.f84434y ? 1 : 0)) * 31) + (this.f84435z ? 1 : 0)) * 31) + this.f84408A.hashCode()) * 31) + this.f84409B.hashCode();
    }

    /* compiled from: TrackSelectionParameters.java */
    /* renamed from: e5.e0$c */
    public static class c {

        /* renamed from: A */
        public HashMap<C24000c0, C24002d0> f84446A;

        /* renamed from: B */
        public HashSet<Integer> f84447B;

        /* renamed from: a */
        public int f84448a;

        /* renamed from: b */
        public int f84449b;

        /* renamed from: c */
        public int f84450c;

        /* renamed from: d */
        public int f84451d;

        /* renamed from: e */
        public int f84452e;

        /* renamed from: f */
        public int f84453f;

        /* renamed from: g */
        public int f84454g;

        /* renamed from: h */
        public int f84455h;

        /* renamed from: i */
        public int f84456i;

        /* renamed from: j */
        public int f84457j;

        /* renamed from: k */
        public boolean f84458k;

        /* renamed from: l */
        public AbstractC55507l0<String> f84459l;

        /* renamed from: m */
        public int f84460m;

        /* renamed from: n */
        public AbstractC55507l0<String> f84461n;

        /* renamed from: o */
        public int f84462o;

        /* renamed from: p */
        public int f84463p;

        /* renamed from: q */
        public int f84464q;

        /* renamed from: r */
        public AbstractC55507l0<String> f84465r;

        /* renamed from: s */
        public b f84466s;

        /* renamed from: t */
        public AbstractC55507l0<String> f84467t;

        /* renamed from: u */
        public int f84468u;

        /* renamed from: v */
        public int f84469v;

        /* renamed from: w */
        public boolean f84470w;

        /* renamed from: x */
        public boolean f84471x;

        /* renamed from: y */
        public boolean f84472y;

        /* renamed from: z */
        public boolean f84473z;

        @Deprecated
        public c() {
            this.f84448a = Integer.MAX_VALUE;
            this.f84449b = Integer.MAX_VALUE;
            this.f84450c = Integer.MAX_VALUE;
            this.f84451d = Integer.MAX_VALUE;
            this.f84456i = Integer.MAX_VALUE;
            this.f84457j = Integer.MAX_VALUE;
            this.f84458k = true;
            this.f84459l = AbstractC55507l0.m172888A();
            this.f84460m = 0;
            this.f84461n = AbstractC55507l0.m172888A();
            this.f84462o = 0;
            this.f84463p = Integer.MAX_VALUE;
            this.f84464q = Integer.MAX_VALUE;
            this.f84465r = AbstractC55507l0.m172888A();
            this.f84466s = b.f84436d;
            this.f84467t = AbstractC55507l0.m172888A();
            this.f84468u = 0;
            this.f84469v = 0;
            this.f84470w = false;
            this.f84471x = false;
            this.f84472y = false;
            this.f84473z = false;
            this.f84446A = new HashMap<>();
            this.f84447B = new HashSet<>();
        }

        /* renamed from: C */
        public C24004e0 mo70589C() {
            return new C24004e0(this);
        }

        /* renamed from: D */
        public c mo70590D(int i14) {
            Iterator<C24002d0> it = this.f84446A.values().iterator();
            while (it.hasNext()) {
                if (it.next().m70554a() == i14) {
                    it.remove();
                }
            }
            return this;
        }

        /* renamed from: E */
        public final void m70591E(C24004e0 c24004e0) {
            this.f84448a = c24004e0.f84410a;
            this.f84449b = c24004e0.f84411b;
            this.f84450c = c24004e0.f84412c;
            this.f84451d = c24004e0.f84413d;
            this.f84452e = c24004e0.f84414e;
            this.f84453f = c24004e0.f84415f;
            this.f84454g = c24004e0.f84416g;
            this.f84455h = c24004e0.f84417h;
            this.f84456i = c24004e0.f84418i;
            this.f84457j = c24004e0.f84419j;
            this.f84458k = c24004e0.f84420k;
            this.f84459l = c24004e0.f84421l;
            this.f84460m = c24004e0.f84422m;
            this.f84461n = c24004e0.f84423n;
            this.f84462o = c24004e0.f84424o;
            this.f84463p = c24004e0.f84425p;
            this.f84464q = c24004e0.f84426q;
            this.f84465r = c24004e0.f84427r;
            this.f84466s = c24004e0.f84428s;
            this.f84467t = c24004e0.f84429t;
            this.f84468u = c24004e0.f84430u;
            this.f84469v = c24004e0.f84431v;
            this.f84470w = c24004e0.f84432w;
            this.f84471x = c24004e0.f84433x;
            this.f84472y = c24004e0.f84434y;
            this.f84473z = c24004e0.f84435z;
            this.f84447B = new HashSet<>(c24004e0.f84409B);
            this.f84446A = new HashMap<>(c24004e0.f84408A);
        }

        /* renamed from: F */
        public c m70592F(C24004e0 c24004e0) {
            m70591E(c24004e0);
            return this;
        }

        /* renamed from: G */
        public c mo70593G(int i14) {
            this.f84469v = i14;
            return this;
        }

        /* renamed from: H */
        public c mo70594H(C24002d0 c24002d0) {
            mo70590D(c24002d0.m70554a());
            this.f84446A.put(c24002d0.f84372a, c24002d0);
            return this;
        }

        /* renamed from: I */
        public c mo70595I(Context context) {
            if (C4197k0.f23020a >= 19) {
                m70596J(context);
            }
            return this;
        }

        /* renamed from: J */
        public final void m70596J(Context context) {
            CaptioningManager captioningManager;
            if ((C4197k0.f23020a >= 23 || Looper.myLooper() != null) && (captioningManager = (CaptioningManager) context.getSystemService("captioning")) != null && captioningManager.isEnabled()) {
                this.f84468u = 1088;
                Locale locale = captioningManager.getLocale();
                if (locale != null) {
                    this.f84467t = AbstractC55507l0.m172889B(C4197k0.m19249e0(locale));
                }
            }
        }

        /* renamed from: K */
        public c mo70597K(int i14, boolean z14) {
            if (z14) {
                this.f84447B.add(Integer.valueOf(i14));
                return this;
            }
            this.f84447B.remove(Integer.valueOf(i14));
            return this;
        }

        /* renamed from: L */
        public c mo70598L(int i14, int i15, boolean z14) {
            this.f84456i = i14;
            this.f84457j = i15;
            this.f84458k = z14;
            return this;
        }

        /* renamed from: M */
        public c mo70599M(Context context, boolean z14) {
            Point pointM19222T = C4197k0.m19222T(context);
            return mo70598L(pointM19222T.x, pointM19222T.y, z14);
        }

        public c(Context context) {
            this();
            mo70595I(context);
            mo70599M(context, true);
        }

        public c(C24004e0 c24004e0) {
            m70591E(c24004e0);
        }
    }
}
