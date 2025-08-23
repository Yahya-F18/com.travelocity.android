package p660v2;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import p502p2.C59326c;
import p502p2.C59327d;
import p608t2.C71367f;
import p660v2.C77130d;
import p690w2.AbstractC78696p;
import p690w2.C78683c;
import p690w2.C78686f;
import p690w2.C78692l;
import p690w2.C78694n;

/* compiled from: ConstraintWidget.java */
/* renamed from: v2.e */
/* loaded from: classes.dex */
public class C77131e {

    /* renamed from: K0 */
    public static float f313284K0 = 0.5f;

    /* renamed from: A */
    public int f313285A;

    /* renamed from: A0 */
    public int f313286A0;

    /* renamed from: B */
    public float f313287B;

    /* renamed from: B0 */
    public boolean f313288B0;

    /* renamed from: C */
    public int f313289C;

    /* renamed from: C0 */
    public boolean f313290C0;

    /* renamed from: D */
    public int f313291D;

    /* renamed from: D0 */
    public float[] f313292D0;

    /* renamed from: E */
    public float f313293E;

    /* renamed from: E0 */
    public C77131e[] f313294E0;

    /* renamed from: F */
    public int f313295F;

    /* renamed from: F0 */
    public C77131e[] f313296F0;

    /* renamed from: G */
    public float f313297G;

    /* renamed from: G0 */
    public C77131e f313298G0;

    /* renamed from: H */
    public int[] f313299H;

    /* renamed from: H0 */
    public C77131e f313300H0;

    /* renamed from: I */
    public float f313301I;

    /* renamed from: I0 */
    public int f313302I0;

    /* renamed from: J */
    public boolean f313303J;

    /* renamed from: J0 */
    public int f313304J0;

    /* renamed from: K */
    public boolean f313305K;

    /* renamed from: L */
    public boolean f313306L;

    /* renamed from: M */
    public int f313307M;

    /* renamed from: N */
    public int f313308N;

    /* renamed from: O */
    public C77130d f313309O;

    /* renamed from: P */
    public C77130d f313310P;

    /* renamed from: Q */
    public C77130d f313311Q;

    /* renamed from: R */
    public C77130d f313312R;

    /* renamed from: S */
    public C77130d f313313S;

    /* renamed from: T */
    public C77130d f313314T;

    /* renamed from: U */
    public C77130d f313315U;

    /* renamed from: V */
    public C77130d f313316V;

    /* renamed from: W */
    public C77130d[] f313317W;

    /* renamed from: X */
    public ArrayList<C77130d> f313318X;

    /* renamed from: Y */
    public boolean[] f313319Y;

    /* renamed from: Z */
    public b[] f313320Z;

    /* renamed from: a */
    public boolean f313321a;

    /* renamed from: a0 */
    public C77131e f313322a0;

    /* renamed from: b */
    public AbstractC78696p[] f313323b;

    /* renamed from: b0 */
    public int f313324b0;

    /* renamed from: c */
    public C78683c f313325c;

    /* renamed from: c0 */
    public int f313326c0;

    /* renamed from: d */
    public C78683c f313327d;

    /* renamed from: d0 */
    public float f313328d0;

    /* renamed from: e */
    public C78692l f313329e;

    /* renamed from: e0 */
    public int f313330e0;

    /* renamed from: f */
    public C78694n f313331f;

    /* renamed from: f0 */
    public int f313332f0;

    /* renamed from: g */
    public boolean[] f313333g;

    /* renamed from: g0 */
    public int f313334g0;

    /* renamed from: h */
    public boolean f313335h;

    /* renamed from: h0 */
    public int f313336h0;

    /* renamed from: i */
    public boolean f313337i;

    /* renamed from: i0 */
    public int f313338i0;

    /* renamed from: j */
    public boolean f313339j;

    /* renamed from: j0 */
    public int f313340j0;

    /* renamed from: k */
    public boolean f313341k;

    /* renamed from: k0 */
    public int f313342k0;

    /* renamed from: l */
    public int f313343l;

    /* renamed from: l0 */
    public int f313344l0;

    /* renamed from: m */
    public int f313345m;

    /* renamed from: m0 */
    public int f313346m0;

    /* renamed from: n */
    public C71367f f313347n;

    /* renamed from: n0 */
    public int f313348n0;

    /* renamed from: o */
    public String f313349o;

    /* renamed from: o0 */
    public float f313350o0;

    /* renamed from: p */
    public boolean f313351p;

    /* renamed from: p0 */
    public float f313352p0;

    /* renamed from: q */
    public boolean f313353q;

    /* renamed from: q0 */
    public Object f313354q0;

    /* renamed from: r */
    public boolean f313355r;

    /* renamed from: r0 */
    public int f313356r0;

    /* renamed from: s */
    public boolean f313357s;

    /* renamed from: s0 */
    public int f313358s0;

    /* renamed from: t */
    public int f313359t;

    /* renamed from: t0 */
    public boolean f313360t0;

    /* renamed from: u */
    public int f313361u;

    /* renamed from: u0 */
    public String f313362u0;

    /* renamed from: v */
    public int f313363v;

    /* renamed from: v0 */
    public String f313364v0;

    /* renamed from: w */
    public int f313365w;

    /* renamed from: w0 */
    public boolean f313366w0;

    /* renamed from: x */
    public int f313367x;

    /* renamed from: x0 */
    public boolean f313368x0;

    /* renamed from: y */
    public int[] f313369y;

    /* renamed from: y0 */
    public boolean f313370y0;

    /* renamed from: z */
    public int f313371z;

    /* renamed from: z0 */
    public int f313372z0;

    /* compiled from: ConstraintWidget.java */
    /* renamed from: v2.e$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f313373a;

        /* renamed from: b */
        public static final /* synthetic */ int[] f313374b;

        static {
            int[] iArr = new int[b.values().length];
            f313374b = iArr;
            try {
                iArr[b.FIXED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f313374b[b.WRAP_CONTENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f313374b[b.MATCH_PARENT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f313374b[b.MATCH_CONSTRAINT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            int[] iArr2 = new int[C77130d.b.values().length];
            f313373a = iArr2;
            try {
                iArr2[C77130d.b.LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f313373a[C77130d.b.TOP.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f313373a[C77130d.b.RIGHT.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f313373a[C77130d.b.BOTTOM.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f313373a[C77130d.b.BASELINE.ordinal()] = 5;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f313373a[C77130d.b.CENTER.ordinal()] = 6;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f313373a[C77130d.b.CENTER_X.ordinal()] = 7;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f313373a[C77130d.b.CENTER_Y.ordinal()] = 8;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f313373a[C77130d.b.NONE.ordinal()] = 9;
            } catch (NoSuchFieldError unused13) {
            }
        }
    }

    /* compiled from: ConstraintWidget.java */
    /* renamed from: v2.e$b */
    public enum b {
        FIXED,
        WRAP_CONTENT,
        MATCH_CONSTRAINT,
        MATCH_PARENT
    }

    public C77131e() {
        this.f313321a = false;
        this.f313323b = new AbstractC78696p[2];
        this.f313329e = null;
        this.f313331f = null;
        this.f313333g = new boolean[]{true, true};
        this.f313335h = false;
        this.f313337i = true;
        this.f313339j = false;
        this.f313341k = true;
        this.f313343l = -1;
        this.f313345m = -1;
        this.f313347n = new C71367f(this);
        this.f313351p = false;
        this.f313353q = false;
        this.f313355r = false;
        this.f313357s = false;
        this.f313359t = -1;
        this.f313361u = -1;
        this.f313363v = 0;
        this.f313365w = 0;
        this.f313367x = 0;
        this.f313369y = new int[2];
        this.f313371z = 0;
        this.f313285A = 0;
        this.f313287B = 1.0f;
        this.f313289C = 0;
        this.f313291D = 0;
        this.f313293E = 1.0f;
        this.f313295F = -1;
        this.f313297G = 1.0f;
        this.f313299H = new int[]{Integer.MAX_VALUE, Integer.MAX_VALUE};
        this.f313301I = 0.0f;
        this.f313303J = false;
        this.f313306L = false;
        this.f313307M = 0;
        this.f313308N = 0;
        this.f313309O = new C77130d(this, C77130d.b.LEFT);
        this.f313310P = new C77130d(this, C77130d.b.TOP);
        this.f313311Q = new C77130d(this, C77130d.b.RIGHT);
        this.f313312R = new C77130d(this, C77130d.b.BOTTOM);
        this.f313313S = new C77130d(this, C77130d.b.BASELINE);
        this.f313314T = new C77130d(this, C77130d.b.CENTER_X);
        this.f313315U = new C77130d(this, C77130d.b.CENTER_Y);
        C77130d c77130d = new C77130d(this, C77130d.b.CENTER);
        this.f313316V = c77130d;
        this.f313317W = new C77130d[]{this.f313309O, this.f313311Q, this.f313310P, this.f313312R, this.f313313S, c77130d};
        this.f313318X = new ArrayList<>();
        this.f313319Y = new boolean[2];
        b bVar = b.FIXED;
        this.f313320Z = new b[]{bVar, bVar};
        this.f313322a0 = null;
        this.f313324b0 = 0;
        this.f313326c0 = 0;
        this.f313328d0 = 0.0f;
        this.f313330e0 = -1;
        this.f313332f0 = 0;
        this.f313334g0 = 0;
        this.f313336h0 = 0;
        this.f313338i0 = 0;
        this.f313340j0 = 0;
        this.f313342k0 = 0;
        this.f313344l0 = 0;
        float f14 = f313284K0;
        this.f313350o0 = f14;
        this.f313352p0 = f14;
        this.f313356r0 = 0;
        this.f313358s0 = 0;
        this.f313360t0 = false;
        this.f313362u0 = null;
        this.f313364v0 = null;
        this.f313370y0 = false;
        this.f313372z0 = 0;
        this.f313286A0 = 0;
        this.f313292D0 = new float[]{-1.0f, -1.0f};
        this.f313294E0 = new C77131e[]{null, null};
        this.f313296F0 = new C77131e[]{null, null};
        this.f313298G0 = null;
        this.f313300H0 = null;
        this.f313302I0 = -1;
        this.f313304J0 = -1;
        m242001d();
    }

    /* renamed from: A */
    public b m241943A() {
        return this.f313320Z[0];
    }

    /* renamed from: A0 */
    public final void m241944A0(StringBuilder sb4, String str, int i14, int i15) {
        if (i14 == i15) {
            return;
        }
        sb4.append(str);
        sb4.append(" :   ");
        sb4.append(i14);
        sb4.append(",\n");
    }

    /* renamed from: B */
    public int m241945B() {
        C77130d c77130d = this.f313309O;
        int i14 = c77130d != null ? c77130d.f313270g : 0;
        C77130d c77130d2 = this.f313311Q;
        return c77130d2 != null ? i14 + c77130d2.f313270g : i14;
    }

    /* renamed from: B0 */
    public final void m241946B0(StringBuilder sb4, String str, float f14, int i14) {
        if (f14 == 0.0f) {
            return;
        }
        sb4.append(str);
        sb4.append(" :  [");
        sb4.append(f14);
        sb4.append(",");
        sb4.append(i14);
        sb4.append("");
        sb4.append("],\n");
    }

    /* renamed from: C */
    public int m241947C() {
        return this.f313307M;
    }

    /* renamed from: C0 */
    public void m241948C0(int i14) {
        this.f313344l0 = i14;
        this.f313303J = i14 > 0;
    }

    /* renamed from: D */
    public int m241949D() {
        return this.f313308N;
    }

    /* renamed from: D0 */
    public void m241950D0(Object obj) {
        this.f313354q0 = obj;
    }

    /* renamed from: E */
    public int m241951E() {
        return m241993Z();
    }

    /* renamed from: E0 */
    public void m241952E0(String str) {
        this.f313362u0 = str;
    }

    /* renamed from: F */
    public int m241953F(int i14) {
        if (i14 == 0) {
            return m241991Y();
        }
        if (i14 == 1) {
            return m242053x();
        }
        return 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0086 A[PHI: r0
  0x0086: PHI (r0v2 int) = (r0v1 int), (r0v0 int), (r0v0 int), (r0v0 int), (r0v0 int), (r0v0 int) binds: [B:46:0x0086, B:36:0x007f, B:24:0x0051, B:26:0x0057, B:28:0x0063, B:30:0x0067] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:39:0x0086 -> B:40:0x0087). Please report as a decompilation issue!!! */
    /* renamed from: F0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void m241954F0(java.lang.String r9) {
        /*
            r8 = this;
            r0 = 0
            if (r9 == 0) goto L90
            int r1 = r9.length()
            if (r1 != 0) goto Lb
            goto L90
        Lb:
            int r1 = r9.length()
            r2 = 44
            int r2 = r9.indexOf(r2)
            r3 = 0
            r4 = 1
            r5 = -1
            if (r2 <= 0) goto L39
            int r6 = r1 + (-1)
            if (r2 >= r6) goto L39
            java.lang.String r6 = r9.substring(r3, r2)
            java.lang.String r7 = "W"
            boolean r7 = r6.equalsIgnoreCase(r7)
            if (r7 == 0) goto L2b
            goto L36
        L2b:
            java.lang.String r3 = "H"
            boolean r3 = r6.equalsIgnoreCase(r3)
            if (r3 == 0) goto L35
            r3 = r4
            goto L36
        L35:
            r3 = r5
        L36:
            int r2 = r2 + r4
            r5 = r3
            r3 = r2
        L39:
            r2 = 58
            int r2 = r9.indexOf(r2)
            if (r2 < 0) goto L77
            int r1 = r1 - r4
            if (r2 >= r1) goto L77
            java.lang.String r1 = r9.substring(r3, r2)
            int r2 = r2 + r4
            java.lang.String r9 = r9.substring(r2)
            int r2 = r1.length()
            if (r2 <= 0) goto L86
            int r2 = r9.length()
            if (r2 <= 0) goto L86
            float r1 = java.lang.Float.parseFloat(r1)     // Catch: java.lang.NumberFormatException -> L86
            float r9 = java.lang.Float.parseFloat(r9)     // Catch: java.lang.NumberFormatException -> L86
            int r2 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r2 <= 0) goto L86
            int r2 = (r9 > r0 ? 1 : (r9 == r0 ? 0 : -1))
            if (r2 <= 0) goto L86
            if (r5 != r4) goto L71
            float r9 = r9 / r1
            float r9 = java.lang.Math.abs(r9)     // Catch: java.lang.NumberFormatException -> L86
            goto L87
        L71:
            float r1 = r1 / r9
            float r9 = java.lang.Math.abs(r1)     // Catch: java.lang.NumberFormatException -> L86
            goto L87
        L77:
            java.lang.String r9 = r9.substring(r3)
            int r1 = r9.length()
            if (r1 <= 0) goto L86
            float r9 = java.lang.Float.parseFloat(r9)     // Catch: java.lang.NumberFormatException -> L86
            goto L87
        L86:
            r9 = r0
        L87:
            int r0 = (r9 > r0 ? 1 : (r9 == r0 ? 0 : -1))
            if (r0 <= 0) goto L8f
            r8.f313328d0 = r9
            r8.f313330e0 = r5
        L8f:
            return
        L90:
            r8.f313328d0 = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p660v2.C77131e.m241954F0(java.lang.String):void");
    }

    /* renamed from: G */
    public int m241955G() {
        return this.f313299H[1];
    }

    /* renamed from: G0 */
    public void m241956G0(int i14) {
        if (this.f313303J) {
            int i15 = i14 - this.f313344l0;
            int i16 = this.f313326c0 + i15;
            this.f313334g0 = i15;
            this.f313310P.m241941t(i15);
            this.f313312R.m241941t(i16);
            this.f313313S.m241941t(i14);
            this.f313353q = true;
        }
    }

    /* renamed from: H */
    public int m241957H() {
        return this.f313299H[0];
    }

    /* renamed from: H0 */
    public void m241958H0(int i14, int i15) {
        if (this.f313351p) {
            return;
        }
        this.f313309O.m241941t(i14);
        this.f313311Q.m241941t(i15);
        this.f313332f0 = i14;
        this.f313324b0 = i15 - i14;
        this.f313351p = true;
    }

    /* renamed from: I */
    public int m241959I() {
        return this.f313348n0;
    }

    /* renamed from: I0 */
    public void m241960I0(int i14) {
        this.f313309O.m241941t(i14);
        this.f313332f0 = i14;
    }

    /* renamed from: J */
    public int m241961J() {
        return this.f313346m0;
    }

    /* renamed from: J0 */
    public void m241962J0(int i14) {
        this.f313310P.m241941t(i14);
        this.f313334g0 = i14;
    }

    /* renamed from: K */
    public C77131e m241963K(int i14) {
        C77130d c77130d;
        C77130d c77130d2;
        if (i14 != 0) {
            if (i14 == 1 && (c77130d2 = (c77130d = this.f313312R).f313269f) != null && c77130d2.f313269f == c77130d) {
                return c77130d2.f313267d;
            }
            return null;
        }
        C77130d c77130d3 = this.f313311Q;
        C77130d c77130d4 = c77130d3.f313269f;
        if (c77130d4 == null || c77130d4.f313269f != c77130d3) {
            return null;
        }
        return c77130d4.f313267d;
    }

    /* renamed from: K0 */
    public void m241964K0(int i14, int i15) {
        if (this.f313353q) {
            return;
        }
        this.f313310P.m241941t(i14);
        this.f313312R.m241941t(i15);
        this.f313334g0 = i14;
        this.f313326c0 = i15 - i14;
        if (this.f313303J) {
            this.f313313S.m241941t(i14 + this.f313344l0);
        }
        this.f313353q = true;
    }

    /* renamed from: L */
    public C77131e m241965L() {
        return this.f313322a0;
    }

    /* renamed from: L0 */
    public void m241966L0(int i14, int i15, int i16, int i17) {
        int i18;
        int i19;
        int i24 = i16 - i14;
        int i25 = i17 - i15;
        this.f313332f0 = i14;
        this.f313334g0 = i15;
        if (this.f313358s0 == 8) {
            this.f313324b0 = 0;
            this.f313326c0 = 0;
            return;
        }
        b[] bVarArr = this.f313320Z;
        b bVar = bVarArr[0];
        b bVar2 = b.FIXED;
        if (bVar == bVar2 && i24 < (i19 = this.f313324b0)) {
            i24 = i19;
        }
        if (bVarArr[1] == bVar2 && i25 < (i18 = this.f313326c0)) {
            i25 = i18;
        }
        this.f313324b0 = i24;
        this.f313326c0 = i25;
        int i26 = this.f313348n0;
        if (i25 < i26) {
            this.f313326c0 = i26;
        }
        int i27 = this.f313346m0;
        if (i24 < i27) {
            this.f313324b0 = i27;
        }
        int i28 = this.f313285A;
        if (i28 > 0 && bVar == b.MATCH_CONSTRAINT) {
            this.f313324b0 = Math.min(this.f313324b0, i28);
        }
        int i29 = this.f313291D;
        if (i29 > 0 && this.f313320Z[1] == b.MATCH_CONSTRAINT) {
            this.f313326c0 = Math.min(this.f313326c0, i29);
        }
        int i34 = this.f313324b0;
        if (i24 != i34) {
            this.f313343l = i34;
        }
        int i35 = this.f313326c0;
        if (i25 != i35) {
            this.f313345m = i35;
        }
    }

    /* renamed from: M */
    public C77131e m241967M(int i14) {
        C77130d c77130d;
        C77130d c77130d2;
        if (i14 != 0) {
            if (i14 == 1 && (c77130d2 = (c77130d = this.f313310P).f313269f) != null && c77130d2.f313269f == c77130d) {
                return c77130d2.f313267d;
            }
            return null;
        }
        C77130d c77130d3 = this.f313309O;
        C77130d c77130d4 = c77130d3.f313269f;
        if (c77130d4 == null || c77130d4.f313269f != c77130d3) {
            return null;
        }
        return c77130d4.f313267d;
    }

    /* renamed from: M0 */
    public void m241968M0(boolean z14) {
        this.f313303J = z14;
    }

    /* renamed from: N */
    public int m241969N() {
        return m241993Z() + this.f313324b0;
    }

    /* renamed from: N0 */
    public void m241970N0(int i14) {
        this.f313326c0 = i14;
        int i15 = this.f313348n0;
        if (i14 < i15) {
            this.f313326c0 = i15;
        }
    }

    /* renamed from: O */
    public AbstractC78696p m241971O(int i14) {
        if (i14 == 0) {
            return this.f313329e;
        }
        if (i14 == 1) {
            return this.f313331f;
        }
        return null;
    }

    /* renamed from: O0 */
    public void m241972O0(float f14) {
        this.f313350o0 = f14;
    }

    /* renamed from: P */
    public void mo241973P(StringBuilder sb4) {
        sb4.append("  " + this.f313349o + ":{\n");
        StringBuilder sb5 = new StringBuilder();
        sb5.append("    actualWidth:");
        sb5.append(this.f313324b0);
        sb4.append(sb5.toString());
        sb4.append("\n");
        sb4.append("    actualHeight:" + this.f313326c0);
        sb4.append("\n");
        sb4.append("    actualLeft:" + this.f313332f0);
        sb4.append("\n");
        sb4.append("    actualTop:" + this.f313334g0);
        sb4.append("\n");
        m241977R(sb4, "left", this.f313309O);
        m241977R(sb4, "top", this.f313310P);
        m241977R(sb4, "right", this.f313311Q);
        m241977R(sb4, "bottom", this.f313312R);
        m241977R(sb4, "baseline", this.f313313S);
        m241977R(sb4, "centerX", this.f313314T);
        m241977R(sb4, "centerY", this.f313315U);
        m241975Q(sb4, "    width", this.f313324b0, this.f313346m0, this.f313299H[0], this.f313343l, this.f313371z, this.f313365w, this.f313287B, this.f313292D0[0]);
        m241975Q(sb4, "    height", this.f313326c0, this.f313348n0, this.f313299H[1], this.f313345m, this.f313289C, this.f313367x, this.f313293E, this.f313292D0[1]);
        m241946B0(sb4, "    dimensionRatio", this.f313328d0, this.f313330e0);
        m242058z0(sb4, "    horizontalBias", this.f313350o0, f313284K0);
        m242058z0(sb4, "    verticalBias", this.f313352p0, f313284K0);
        m241944A0(sb4, "    horizontalChainStyle", this.f313372z0, 0);
        m241944A0(sb4, "    verticalChainStyle", this.f313286A0, 0);
        sb4.append("  }");
    }

    /* renamed from: P0 */
    public void m241974P0(int i14) {
        this.f313372z0 = i14;
    }

    /* renamed from: Q */
    public final void m241975Q(StringBuilder sb4, String str, int i14, int i15, int i16, int i17, int i18, int i19, float f14, float f15) {
        sb4.append(str);
        sb4.append(" :  {\n");
        m241944A0(sb4, "      size", i14, 0);
        m241944A0(sb4, "      min", i15, 0);
        m241944A0(sb4, "      max", i16, Integer.MAX_VALUE);
        m241944A0(sb4, "      matchMin", i18, 0);
        m241944A0(sb4, "      matchDef", i19, 0);
        m242058z0(sb4, "      matchPercent", f14, 1.0f);
        sb4.append("    },\n");
    }

    /* renamed from: Q0 */
    public void m241976Q0(int i14, int i15) {
        this.f313332f0 = i14;
        int i16 = i15 - i14;
        this.f313324b0 = i16;
        int i17 = this.f313346m0;
        if (i16 < i17) {
            this.f313324b0 = i17;
        }
    }

    /* renamed from: R */
    public final void m241977R(StringBuilder sb4, String str, C77130d c77130d) {
        if (c77130d.f313269f == null) {
            return;
        }
        sb4.append("    ");
        sb4.append(str);
        sb4.append(" : [ '");
        sb4.append(c77130d.f313269f);
        sb4.append("'");
        if (c77130d.f313271h != Integer.MIN_VALUE || c77130d.f313270g != 0) {
            sb4.append(",");
            sb4.append(c77130d.f313270g);
            if (c77130d.f313271h != Integer.MIN_VALUE) {
                sb4.append(",");
                sb4.append(c77130d.f313271h);
                sb4.append(",");
            }
        }
        sb4.append(" ] ,\n");
    }

    /* renamed from: R0 */
    public void m241978R0(b bVar) {
        this.f313320Z[0] = bVar;
    }

    /* renamed from: S */
    public int m241979S() {
        return m241995a0();
    }

    /* renamed from: S0 */
    public void m241980S0(int i14, int i15, int i16, float f14) {
        this.f313365w = i14;
        this.f313371z = i15;
        if (i16 == Integer.MAX_VALUE) {
            i16 = 0;
        }
        this.f313285A = i16;
        this.f313287B = f14;
        if (f14 <= 0.0f || f14 >= 1.0f || i14 != 0) {
            return;
        }
        this.f313365w = 2;
    }

    /* renamed from: T */
    public float m241981T() {
        return this.f313352p0;
    }

    /* renamed from: T0 */
    public void m241982T0(float f14) {
        this.f313292D0[0] = f14;
    }

    /* renamed from: U */
    public int m241983U() {
        return this.f313286A0;
    }

    /* renamed from: U0 */
    public void m241984U0(int i14, boolean z14) {
        this.f313319Y[i14] = z14;
    }

    /* renamed from: V */
    public b m241985V() {
        return this.f313320Z[1];
    }

    /* renamed from: V0 */
    public void m241986V0(boolean z14) {
        this.f313305K = z14;
    }

    /* renamed from: W */
    public int m241987W() {
        int i14 = this.f313309O != null ? this.f313310P.f313270g : 0;
        return this.f313311Q != null ? i14 + this.f313312R.f313270g : i14;
    }

    /* renamed from: W0 */
    public void m241988W0(boolean z14) {
        this.f313306L = z14;
    }

    /* renamed from: X */
    public int m241989X() {
        return this.f313358s0;
    }

    /* renamed from: X0 */
    public void m241990X0(int i14, int i15) {
        this.f313307M = i14;
        this.f313308N = i15;
        m241996a1(false);
    }

    /* renamed from: Y */
    public int m241991Y() {
        if (this.f313358s0 == 8) {
            return 0;
        }
        return this.f313324b0;
    }

    /* renamed from: Y0 */
    public void m241992Y0(int i14) {
        this.f313299H[1] = i14;
    }

    /* renamed from: Z */
    public int m241993Z() {
        C77131e c77131e = this.f313322a0;
        return (c77131e == null || !(c77131e instanceof C77132f)) ? this.f313332f0 : ((C77132f) c77131e).f313386S0 + this.f313332f0;
    }

    /* renamed from: Z0 */
    public void m241994Z0(int i14) {
        this.f313299H[0] = i14;
    }

    /* renamed from: a0 */
    public int m241995a0() {
        C77131e c77131e = this.f313322a0;
        return (c77131e == null || !(c77131e instanceof C77132f)) ? this.f313334g0 : ((C77132f) c77131e).f313387T0 + this.f313334g0;
    }

    /* renamed from: a1 */
    public void m241996a1(boolean z14) {
        this.f313337i = z14;
    }

    /* renamed from: b0 */
    public boolean m241997b0() {
        return this.f313303J;
    }

    /* renamed from: b1 */
    public void m241998b1(int i14) {
        if (i14 < 0) {
            this.f313348n0 = 0;
        } else {
            this.f313348n0 = i14;
        }
    }

    /* renamed from: c0 */
    public boolean m241999c0(int i14) {
        if (i14 == 0) {
            return (this.f313309O.f313269f != null ? 1 : 0) + (this.f313311Q.f313269f != null ? 1 : 0) < 2;
        }
        return ((this.f313310P.f313269f != null ? 1 : 0) + (this.f313312R.f313269f != null ? 1 : 0)) + (this.f313313S.f313269f != null ? 1 : 0) < 2;
    }

    /* renamed from: c1 */
    public void m242000c1(int i14) {
        if (i14 < 0) {
            this.f313346m0 = 0;
        } else {
            this.f313346m0 = i14;
        }
    }

    /* renamed from: d */
    public final void m242001d() {
        this.f313318X.add(this.f313309O);
        this.f313318X.add(this.f313310P);
        this.f313318X.add(this.f313311Q);
        this.f313318X.add(this.f313312R);
        this.f313318X.add(this.f313314T);
        this.f313318X.add(this.f313315U);
        this.f313318X.add(this.f313316V);
        this.f313318X.add(this.f313313S);
    }

    /* renamed from: d0 */
    public boolean m242002d0() {
        int size = this.f313318X.size();
        for (int i14 = 0; i14 < size; i14++) {
            if (this.f313318X.get(i14).m241934m()) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: d1 */
    public void m242003d1(int i14, int i15) {
        this.f313332f0 = i14;
        this.f313334g0 = i15;
    }

    /* renamed from: e */
    public void m242004e(C77132f c77132f, C59327d c59327d, HashSet<C77131e> hashSet, int i14, boolean z14) {
        if (z14) {
            if (!hashSet.contains(this)) {
                return;
            }
            C77137k.m242165a(c77132f, c59327d, this);
            hashSet.remove(this);
            mo241908g(c59327d, c77132f.m242081W1(64));
        }
        if (i14 == 0) {
            HashSet<C77130d> hashSetM241925d = this.f313309O.m241925d();
            if (hashSetM241925d != null) {
                Iterator<C77130d> it = hashSetM241925d.iterator();
                while (it.hasNext()) {
                    it.next().f313267d.m242004e(c77132f, c59327d, hashSet, i14, true);
                }
            }
            HashSet<C77130d> hashSetM241925d2 = this.f313311Q.m241925d();
            if (hashSetM241925d2 != null) {
                Iterator<C77130d> it4 = hashSetM241925d2.iterator();
                while (it4.hasNext()) {
                    it4.next().f313267d.m242004e(c77132f, c59327d, hashSet, i14, true);
                }
                return;
            }
            return;
        }
        HashSet<C77130d> hashSetM241925d3 = this.f313310P.m241925d();
        if (hashSetM241925d3 != null) {
            Iterator<C77130d> it5 = hashSetM241925d3.iterator();
            while (it5.hasNext()) {
                it5.next().f313267d.m242004e(c77132f, c59327d, hashSet, i14, true);
            }
        }
        HashSet<C77130d> hashSetM241925d4 = this.f313312R.m241925d();
        if (hashSetM241925d4 != null) {
            Iterator<C77130d> it6 = hashSetM241925d4.iterator();
            while (it6.hasNext()) {
                it6.next().f313267d.m242004e(c77132f, c59327d, hashSet, i14, true);
            }
        }
        HashSet<C77130d> hashSetM241925d5 = this.f313313S.m241925d();
        if (hashSetM241925d5 != null) {
            Iterator<C77130d> it7 = hashSetM241925d5.iterator();
            while (it7.hasNext()) {
                it7.next().f313267d.m242004e(c77132f, c59327d, hashSet, i14, true);
            }
        }
    }

    /* renamed from: e0 */
    public boolean m242005e0() {
        return (this.f313343l == -1 && this.f313345m == -1) ? false : true;
    }

    /* renamed from: e1 */
    public void m242006e1(C77131e c77131e) {
        this.f313322a0 = c77131e;
    }

    /* renamed from: f */
    public boolean m242007f() {
        return (this instanceof C77138l) || (this instanceof C77134h);
    }

    /* renamed from: f0 */
    public boolean m242008f0(int i14, int i15) {
        C77130d c77130d;
        C77130d c77130d2;
        if (i14 == 0) {
            C77130d c77130d3 = this.f313309O.f313269f;
            return c77130d3 != null && c77130d3.m241935n() && (c77130d2 = this.f313311Q.f313269f) != null && c77130d2.m241935n() && (this.f313311Q.f313269f.m241926e() - this.f313311Q.m241927f()) - (this.f313309O.f313269f.m241926e() + this.f313309O.m241927f()) >= i15;
        }
        C77130d c77130d4 = this.f313310P.f313269f;
        if (c77130d4 != null && c77130d4.m241935n() && (c77130d = this.f313312R.f313269f) != null && c77130d.m241935n() && (this.f313312R.f313269f.m241926e() - this.f313312R.m241927f()) - (this.f313310P.f313269f.m241926e() + this.f313310P.m241927f()) >= i15) {
            return true;
        }
        return false;
    }

    /* renamed from: f1 */
    public void m242009f1(float f14) {
        this.f313352p0 = f14;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:185:0x02be  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x02c9  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x02cf  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x02d9  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x02e5  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x02eb  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x02ee  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x02f0  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x030b  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x036a  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x03f4  */
    /* JADX WARN: Removed duplicated region for block: B:261:0x0449  */
    /* JADX WARN: Removed duplicated region for block: B:264:0x045b  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x045d  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x0460  */
    /* JADX WARN: Removed duplicated region for block: B:304:0x0537  */
    /* JADX WARN: Removed duplicated region for block: B:306:0x053e  */
    /* JADX WARN: Removed duplicated region for block: B:309:0x0554  */
    /* JADX WARN: Removed duplicated region for block: B:313:0x056f  */
    /* JADX WARN: Type inference failed for: r21v10 */
    /* JADX WARN: Type inference failed for: r21v3 */
    /* JADX WARN: Type inference failed for: r21v4 */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void mo241908g(p502p2.C59327d r51, boolean r52) {
        /*
            Method dump skipped, instructions count: 1427
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p660v2.C77131e.mo241908g(p2.d, boolean):void");
    }

    /* renamed from: g0 */
    public void m242010g0(C77130d.b bVar, C77131e c77131e, C77130d.b bVar2, int i14, int i15) {
        mo242032o(bVar).m241923b(c77131e.mo242032o(bVar2), i14, i15, true);
    }

    /* renamed from: g1 */
    public void m242011g1(int i14) {
        this.f313286A0 = i14;
    }

    /* renamed from: h */
    public boolean mo241909h() {
        return this.f313358s0 != 8;
    }

    /* renamed from: h0 */
    public final boolean m242012h0(int i14) {
        C77130d c77130d;
        C77130d c77130d2;
        int i15 = i14 * 2;
        C77130d[] c77130dArr = this.f313317W;
        C77130d c77130d3 = c77130dArr[i15];
        C77130d c77130d4 = c77130d3.f313269f;
        return (c77130d4 == null || c77130d4.f313269f == c77130d3 || (c77130d2 = (c77130d = c77130dArr[i15 + 1]).f313269f) == null || c77130d2.f313269f != c77130d) ? false : true;
    }

    /* renamed from: h1 */
    public void m242013h1(int i14, int i15) {
        this.f313334g0 = i14;
        int i16 = i15 - i14;
        this.f313326c0 = i16;
        int i17 = this.f313348n0;
        if (i16 < i17) {
            this.f313326c0 = i17;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:113:0x01ce  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:345:0x054e  */
    /* JADX WARN: Removed duplicated region for block: B:347:0x0557 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:366:0x058e  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:376:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00e2  */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m242014i(p502p2.C59327d r31, boolean r32, boolean r33, boolean r34, boolean r35, p502p2.C59332i r36, p502p2.C59332i r37, p660v2.C77131e.b r38, boolean r39, p660v2.C77130d r40, p660v2.C77130d r41, int r42, int r43, int r44, int r45, float r46, boolean r47, boolean r48, boolean r49, boolean r50, boolean r51, int r52, int r53, int r54, int r55, float r56, boolean r57) {
        /*
            Method dump skipped, instructions count: 1430
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p660v2.C77131e.m242014i(p2.d, boolean, boolean, boolean, boolean, p2.i, p2.i, v2.e$b, boolean, v2.d, v2.d, int, int, int, int, float, boolean, boolean, boolean, boolean, boolean, int, int, int, int, float, boolean):void");
    }

    /* renamed from: i0 */
    public boolean m242015i0() {
        return this.f313355r;
    }

    /* renamed from: i1 */
    public void m242016i1(b bVar) {
        this.f313320Z[1] = bVar;
    }

    /* renamed from: j */
    public void m242017j(C77130d.b bVar, C77131e c77131e, C77130d.b bVar2, int i14) {
        C77130d.b bVar3;
        C77130d.b bVar4;
        boolean z14;
        C77130d.b bVar5 = C77130d.b.CENTER;
        if (bVar == bVar5) {
            if (bVar2 != bVar5) {
                C77130d.b bVar6 = C77130d.b.LEFT;
                if (bVar2 == bVar6 || bVar2 == C77130d.b.RIGHT) {
                    m242017j(bVar6, c77131e, bVar2, 0);
                    m242017j(C77130d.b.RIGHT, c77131e, bVar2, 0);
                    mo242032o(bVar5).m241922a(c77131e.mo242032o(bVar2), 0);
                    return;
                }
                C77130d.b bVar7 = C77130d.b.TOP;
                if (bVar2 == bVar7 || bVar2 == C77130d.b.BOTTOM) {
                    m242017j(bVar7, c77131e, bVar2, 0);
                    m242017j(C77130d.b.BOTTOM, c77131e, bVar2, 0);
                    mo242032o(bVar5).m241922a(c77131e.mo242032o(bVar2), 0);
                    return;
                }
                return;
            }
            C77130d.b bVar8 = C77130d.b.LEFT;
            C77130d c77130dMo242032o = mo242032o(bVar8);
            C77130d.b bVar9 = C77130d.b.RIGHT;
            C77130d c77130dMo242032o2 = mo242032o(bVar9);
            C77130d.b bVar10 = C77130d.b.TOP;
            C77130d c77130dMo242032o3 = mo242032o(bVar10);
            C77130d.b bVar11 = C77130d.b.BOTTOM;
            C77130d c77130dMo242032o4 = mo242032o(bVar11);
            boolean z15 = true;
            if ((c77130dMo242032o == null || !c77130dMo242032o.m241936o()) && (c77130dMo242032o2 == null || !c77130dMo242032o2.m241936o())) {
                m242017j(bVar8, c77131e, bVar8, 0);
                m242017j(bVar9, c77131e, bVar9, 0);
                z14 = true;
            } else {
                z14 = false;
            }
            if ((c77130dMo242032o3 == null || !c77130dMo242032o3.m241936o()) && (c77130dMo242032o4 == null || !c77130dMo242032o4.m241936o())) {
                m242017j(bVar10, c77131e, bVar10, 0);
                m242017j(bVar11, c77131e, bVar11, 0);
            } else {
                z15 = false;
            }
            if (z14 && z15) {
                mo242032o(bVar5).m241922a(c77131e.mo242032o(bVar5), 0);
                return;
            }
            if (z14) {
                C77130d.b bVar12 = C77130d.b.CENTER_X;
                mo242032o(bVar12).m241922a(c77131e.mo242032o(bVar12), 0);
                return;
            } else {
                if (z15) {
                    C77130d.b bVar13 = C77130d.b.CENTER_Y;
                    mo242032o(bVar13).m241922a(c77131e.mo242032o(bVar13), 0);
                    return;
                }
                return;
            }
        }
        C77130d.b bVar14 = C77130d.b.CENTER_X;
        if (bVar == bVar14 && (bVar2 == (bVar4 = C77130d.b.LEFT) || bVar2 == C77130d.b.RIGHT)) {
            C77130d c77130dMo242032o5 = mo242032o(bVar4);
            C77130d c77130dMo242032o6 = c77131e.mo242032o(bVar2);
            C77130d c77130dMo242032o7 = mo242032o(C77130d.b.RIGHT);
            c77130dMo242032o5.m241922a(c77130dMo242032o6, 0);
            c77130dMo242032o7.m241922a(c77130dMo242032o6, 0);
            mo242032o(bVar14).m241922a(c77130dMo242032o6, 0);
            return;
        }
        C77130d.b bVar15 = C77130d.b.CENTER_Y;
        if (bVar == bVar15 && (bVar2 == (bVar3 = C77130d.b.TOP) || bVar2 == C77130d.b.BOTTOM)) {
            C77130d c77130dMo242032o8 = c77131e.mo242032o(bVar2);
            mo242032o(bVar3).m241922a(c77130dMo242032o8, 0);
            mo242032o(C77130d.b.BOTTOM).m241922a(c77130dMo242032o8, 0);
            mo242032o(bVar15).m241922a(c77130dMo242032o8, 0);
            return;
        }
        if (bVar == bVar14 && bVar2 == bVar14) {
            C77130d.b bVar16 = C77130d.b.LEFT;
            mo242032o(bVar16).m241922a(c77131e.mo242032o(bVar16), 0);
            C77130d.b bVar17 = C77130d.b.RIGHT;
            mo242032o(bVar17).m241922a(c77131e.mo242032o(bVar17), 0);
            mo242032o(bVar14).m241922a(c77131e.mo242032o(bVar2), 0);
            return;
        }
        if (bVar == bVar15 && bVar2 == bVar15) {
            C77130d.b bVar18 = C77130d.b.TOP;
            mo242032o(bVar18).m241922a(c77131e.mo242032o(bVar18), 0);
            C77130d.b bVar19 = C77130d.b.BOTTOM;
            mo242032o(bVar19).m241922a(c77131e.mo242032o(bVar19), 0);
            mo242032o(bVar15).m241922a(c77131e.mo242032o(bVar2), 0);
            return;
        }
        C77130d c77130dMo242032o9 = mo242032o(bVar);
        C77130d c77130dMo242032o10 = c77131e.mo242032o(bVar2);
        if (c77130dMo242032o9.m241937p(c77130dMo242032o10)) {
            C77130d.b bVar20 = C77130d.b.BASELINE;
            if (bVar == bVar20) {
                C77130d c77130dMo242032o11 = mo242032o(C77130d.b.TOP);
                C77130d c77130dMo242032o12 = mo242032o(C77130d.b.BOTTOM);
                if (c77130dMo242032o11 != null) {
                    c77130dMo242032o11.m241938q();
                }
                if (c77130dMo242032o12 != null) {
                    c77130dMo242032o12.m241938q();
                }
            } else if (bVar == C77130d.b.TOP || bVar == C77130d.b.BOTTOM) {
                C77130d c77130dMo242032o13 = mo242032o(bVar20);
                if (c77130dMo242032o13 != null) {
                    c77130dMo242032o13.m241938q();
                }
                C77130d c77130dMo242032o14 = mo242032o(bVar5);
                if (c77130dMo242032o14.m241931j() != c77130dMo242032o10) {
                    c77130dMo242032o14.m241938q();
                }
                C77130d c77130dM241928g = mo242032o(bVar).m241928g();
                C77130d c77130dMo242032o15 = mo242032o(bVar15);
                if (c77130dMo242032o15.m241936o()) {
                    c77130dM241928g.m241938q();
                    c77130dMo242032o15.m241938q();
                }
            } else if (bVar == C77130d.b.LEFT || bVar == C77130d.b.RIGHT) {
                C77130d c77130dMo242032o16 = mo242032o(bVar5);
                if (c77130dMo242032o16.m241931j() != c77130dMo242032o10) {
                    c77130dMo242032o16.m241938q();
                }
                C77130d c77130dM241928g2 = mo242032o(bVar).m241928g();
                C77130d c77130dMo242032o17 = mo242032o(bVar14);
                if (c77130dMo242032o17.m241936o()) {
                    c77130dM241928g2.m241938q();
                    c77130dMo242032o17.m241938q();
                }
            }
            c77130dMo242032o9.m241922a(c77130dMo242032o10, i14);
        }
    }

    /* renamed from: j0 */
    public boolean m242018j0(int i14) {
        return this.f313319Y[i14];
    }

    /* renamed from: j1 */
    public void m242019j1(int i14, int i15, int i16, float f14) {
        this.f313367x = i14;
        this.f313289C = i15;
        if (i16 == Integer.MAX_VALUE) {
            i16 = 0;
        }
        this.f313291D = i16;
        this.f313293E = f14;
        if (f14 <= 0.0f || f14 >= 1.0f || i14 != 0) {
            return;
        }
        this.f313367x = 2;
    }

    /* renamed from: k */
    public void m242020k(C77130d c77130d, C77130d c77130d2, int i14) {
        if (c77130d.m241929h() == this) {
            m242017j(c77130d.m241932k(), c77130d2.m241929h(), c77130d2.m241932k(), i14);
        }
    }

    /* renamed from: k0 */
    public boolean m242021k0() {
        C77130d c77130d = this.f313309O;
        C77130d c77130d2 = c77130d.f313269f;
        if (c77130d2 != null && c77130d2.f313269f == c77130d) {
            return true;
        }
        C77130d c77130d3 = this.f313311Q;
        C77130d c77130d4 = c77130d3.f313269f;
        return c77130d4 != null && c77130d4.f313269f == c77130d3;
    }

    /* renamed from: k1 */
    public void m242022k1(float f14) {
        this.f313292D0[1] = f14;
    }

    /* renamed from: l */
    public void m242023l(C77131e c77131e, float f14, int i14) {
        C77130d.b bVar = C77130d.b.CENTER;
        m242010g0(bVar, c77131e, bVar, i14, 0);
        this.f313301I = f14;
    }

    /* renamed from: l0 */
    public boolean m242024l0() {
        return this.f313305K;
    }

    /* renamed from: l1 */
    public void m242025l1(int i14) {
        this.f313358s0 = i14;
    }

    /* renamed from: m */
    public void m242026m(C59327d c59327d) {
        c59327d.m185621q(this.f313309O);
        c59327d.m185621q(this.f313310P);
        c59327d.m185621q(this.f313311Q);
        c59327d.m185621q(this.f313312R);
        if (this.f313344l0 > 0) {
            c59327d.m185621q(this.f313313S);
        }
    }

    /* renamed from: m0 */
    public boolean m242027m0() {
        C77130d c77130d = this.f313310P;
        C77130d c77130d2 = c77130d.f313269f;
        if (c77130d2 != null && c77130d2.f313269f == c77130d) {
            return true;
        }
        C77130d c77130d3 = this.f313312R;
        C77130d c77130d4 = c77130d3.f313269f;
        return c77130d4 != null && c77130d4.f313269f == c77130d3;
    }

    /* renamed from: m1 */
    public void m242028m1(int i14) {
        this.f313324b0 = i14;
        int i15 = this.f313346m0;
        if (i14 < i15) {
            this.f313324b0 = i15;
        }
    }

    /* renamed from: n */
    public void m242029n() {
        if (this.f313329e == null) {
            this.f313329e = new C78692l(this);
        }
        if (this.f313331f == null) {
            this.f313331f = new C78694n(this);
        }
    }

    /* renamed from: n0 */
    public boolean m242030n0() {
        return this.f313306L;
    }

    /* renamed from: n1 */
    public void m242031n1(int i14) {
        if (i14 < 0 || i14 > 3) {
            return;
        }
        this.f313363v = i14;
    }

    /* renamed from: o */
    public C77130d mo242032o(C77130d.b bVar) {
        switch (a.f313373a[bVar.ordinal()]) {
            case 1:
                return this.f313309O;
            case 2:
                return this.f313310P;
            case 3:
                return this.f313311Q;
            case 4:
                return this.f313312R;
            case 5:
                return this.f313313S;
            case 6:
                return this.f313316V;
            case 7:
                return this.f313314T;
            case 8:
                return this.f313315U;
            case 9:
                return null;
            default:
                throw new AssertionError(bVar.name());
        }
    }

    /* renamed from: o0 */
    public boolean m242033o0() {
        return this.f313337i && this.f313358s0 != 8;
    }

    /* renamed from: o1 */
    public void m242034o1(int i14) {
        this.f313332f0 = i14;
    }

    /* renamed from: p */
    public int m242035p() {
        return this.f313344l0;
    }

    /* renamed from: p0 */
    public boolean mo241910p0() {
        if (this.f313351p) {
            return true;
        }
        return this.f313309O.m241935n() && this.f313311Q.m241935n();
    }

    /* renamed from: p1 */
    public void m242036p1(int i14) {
        this.f313334g0 = i14;
    }

    /* renamed from: q */
    public float m242037q(int i14) {
        if (i14 == 0) {
            return this.f313350o0;
        }
        if (i14 == 1) {
            return this.f313352p0;
        }
        return -1.0f;
    }

    /* renamed from: q0 */
    public boolean mo241911q0() {
        if (this.f313353q) {
            return true;
        }
        return this.f313310P.m241935n() && this.f313312R.m241935n();
    }

    /* renamed from: q1 */
    public void m242038q1(boolean z14, boolean z15, boolean z16, boolean z17) {
        if (this.f313295F == -1) {
            if (z16 && !z17) {
                this.f313295F = 0;
            } else if (!z16 && z17) {
                this.f313295F = 1;
                if (this.f313330e0 == -1) {
                    this.f313297G = 1.0f / this.f313297G;
                }
            }
        }
        if (this.f313295F == 0 && (!this.f313310P.m241936o() || !this.f313312R.m241936o())) {
            this.f313295F = 1;
        } else if (this.f313295F == 1 && (!this.f313309O.m241936o() || !this.f313311Q.m241936o())) {
            this.f313295F = 0;
        }
        if (this.f313295F == -1 && (!this.f313310P.m241936o() || !this.f313312R.m241936o() || !this.f313309O.m241936o() || !this.f313311Q.m241936o())) {
            if (this.f313310P.m241936o() && this.f313312R.m241936o()) {
                this.f313295F = 0;
            } else if (this.f313309O.m241936o() && this.f313311Q.m241936o()) {
                this.f313297G = 1.0f / this.f313297G;
                this.f313295F = 1;
            }
        }
        if (this.f313295F == -1) {
            int i14 = this.f313371z;
            if (i14 > 0 && this.f313289C == 0) {
                this.f313295F = 0;
            } else {
                if (i14 != 0 || this.f313289C <= 0) {
                    return;
                }
                this.f313297G = 1.0f / this.f313297G;
                this.f313295F = 1;
            }
        }
    }

    /* renamed from: r */
    public int m242039r() {
        return m241995a0() + this.f313326c0;
    }

    /* renamed from: r0 */
    public boolean m242040r0() {
        return this.f313357s;
    }

    /* renamed from: r1 */
    public void mo242041r1(boolean z14, boolean z15) {
        int i14;
        int i15;
        boolean zM247104k = z14 & this.f313329e.m247104k();
        boolean zM247104k2 = z15 & this.f313331f.m247104k();
        C78692l c78692l = this.f313329e;
        int i16 = c78692l.f322693h.f322639g;
        C78694n c78694n = this.f313331f;
        int i17 = c78694n.f322693h.f322639g;
        int i18 = c78692l.f322694i.f322639g;
        int i19 = c78694n.f322694i.f322639g;
        int i24 = i19 - i17;
        if (i18 - i16 < 0 || i24 < 0 || i16 == Integer.MIN_VALUE || i16 == Integer.MAX_VALUE || i17 == Integer.MIN_VALUE || i17 == Integer.MAX_VALUE || i18 == Integer.MIN_VALUE || i18 == Integer.MAX_VALUE || i19 == Integer.MIN_VALUE || i19 == Integer.MAX_VALUE) {
            i18 = 0;
            i16 = 0;
            i19 = 0;
            i17 = 0;
        }
        int i25 = i18 - i16;
        int i26 = i19 - i17;
        if (zM247104k) {
            this.f313332f0 = i16;
        }
        if (zM247104k2) {
            this.f313334g0 = i17;
        }
        if (this.f313358s0 == 8) {
            this.f313324b0 = 0;
            this.f313326c0 = 0;
            return;
        }
        if (zM247104k) {
            if (this.f313320Z[0] == b.FIXED && i25 < (i15 = this.f313324b0)) {
                i25 = i15;
            }
            this.f313324b0 = i25;
            int i27 = this.f313346m0;
            if (i25 < i27) {
                this.f313324b0 = i27;
            }
        }
        if (zM247104k2) {
            if (this.f313320Z[1] == b.FIXED && i26 < (i14 = this.f313326c0)) {
                i26 = i14;
            }
            this.f313326c0 = i26;
            int i28 = this.f313348n0;
            if (i26 < i28) {
                this.f313326c0 = i28;
            }
        }
    }

    /* renamed from: s */
    public Object m242042s() {
        return this.f313354q0;
    }

    /* renamed from: s0 */
    public void m242043s0() {
        this.f313355r = true;
    }

    /* renamed from: s1 */
    public void mo242044s1(C59327d c59327d, boolean z14) {
        C78694n c78694n;
        C78692l c78692l;
        int iM185627y = c59327d.m185627y(this.f313309O);
        int iM185627y2 = c59327d.m185627y(this.f313310P);
        int iM185627y3 = c59327d.m185627y(this.f313311Q);
        int iM185627y4 = c59327d.m185627y(this.f313312R);
        if (z14 && (c78692l = this.f313329e) != null) {
            C78686f c78686f = c78692l.f322693h;
            if (c78686f.f322642j) {
                C78686f c78686f2 = c78692l.f322694i;
                if (c78686f2.f322642j) {
                    iM185627y = c78686f.f322639g;
                    iM185627y3 = c78686f2.f322639g;
                }
            }
        }
        if (z14 && (c78694n = this.f313331f) != null) {
            C78686f c78686f3 = c78694n.f322693h;
            if (c78686f3.f322642j) {
                C78686f c78686f4 = c78694n.f322694i;
                if (c78686f4.f322642j) {
                    iM185627y2 = c78686f3.f322639g;
                    iM185627y4 = c78686f4.f322639g;
                }
            }
        }
        int i14 = iM185627y4 - iM185627y2;
        if (iM185627y3 - iM185627y < 0 || i14 < 0 || iM185627y == Integer.MIN_VALUE || iM185627y == Integer.MAX_VALUE || iM185627y2 == Integer.MIN_VALUE || iM185627y2 == Integer.MAX_VALUE || iM185627y3 == Integer.MIN_VALUE || iM185627y3 == Integer.MAX_VALUE || iM185627y4 == Integer.MIN_VALUE || iM185627y4 == Integer.MAX_VALUE) {
            iM185627y = 0;
            iM185627y4 = 0;
            iM185627y2 = 0;
            iM185627y3 = 0;
        }
        m241966L0(iM185627y, iM185627y2, iM185627y3, iM185627y4);
    }

    /* renamed from: t */
    public String m242045t() {
        return this.f313362u0;
    }

    /* renamed from: t0 */
    public void m242046t0() {
        this.f313357s = true;
    }

    public String toString() {
        String str;
        StringBuilder sb4 = new StringBuilder();
        String str2 = "";
        if (this.f313364v0 != null) {
            str = "type: " + this.f313364v0 + " ";
        } else {
            str = "";
        }
        sb4.append(str);
        if (this.f313362u0 != null) {
            str2 = "id: " + this.f313362u0 + " ";
        }
        sb4.append(str2);
        sb4.append("(");
        sb4.append(this.f313332f0);
        sb4.append(", ");
        sb4.append(this.f313334g0);
        sb4.append(") - (");
        sb4.append(this.f313324b0);
        sb4.append(" x ");
        sb4.append(this.f313326c0);
        sb4.append(")");
        return sb4.toString();
    }

    /* renamed from: u */
    public b m242047u(int i14) {
        if (i14 == 0) {
            return m241943A();
        }
        if (i14 == 1) {
            return m241985V();
        }
        return null;
    }

    /* renamed from: u0 */
    public boolean m242048u0() {
        b[] bVarArr = this.f313320Z;
        b bVar = bVarArr[0];
        b bVar2 = b.MATCH_CONSTRAINT;
        return bVar == bVar2 && bVarArr[1] == bVar2;
    }

    /* renamed from: v */
    public float m242049v() {
        return this.f313328d0;
    }

    /* renamed from: v0 */
    public void mo242050v0() {
        this.f313309O.m241938q();
        this.f313310P.m241938q();
        this.f313311Q.m241938q();
        this.f313312R.m241938q();
        this.f313313S.m241938q();
        this.f313314T.m241938q();
        this.f313315U.m241938q();
        this.f313316V.m241938q();
        this.f313322a0 = null;
        this.f313301I = 0.0f;
        this.f313324b0 = 0;
        this.f313326c0 = 0;
        this.f313328d0 = 0.0f;
        this.f313330e0 = -1;
        this.f313332f0 = 0;
        this.f313334g0 = 0;
        this.f313340j0 = 0;
        this.f313342k0 = 0;
        this.f313344l0 = 0;
        this.f313346m0 = 0;
        this.f313348n0 = 0;
        float f14 = f313284K0;
        this.f313350o0 = f14;
        this.f313352p0 = f14;
        b[] bVarArr = this.f313320Z;
        b bVar = b.FIXED;
        bVarArr[0] = bVar;
        bVarArr[1] = bVar;
        this.f313354q0 = null;
        this.f313356r0 = 0;
        this.f313358s0 = 0;
        this.f313364v0 = null;
        this.f313366w0 = false;
        this.f313368x0 = false;
        this.f313372z0 = 0;
        this.f313286A0 = 0;
        this.f313288B0 = false;
        this.f313290C0 = false;
        float[] fArr = this.f313292D0;
        fArr[0] = -1.0f;
        fArr[1] = -1.0f;
        this.f313359t = -1;
        this.f313361u = -1;
        int[] iArr = this.f313299H;
        iArr[0] = Integer.MAX_VALUE;
        iArr[1] = Integer.MAX_VALUE;
        this.f313365w = 0;
        this.f313367x = 0;
        this.f313287B = 1.0f;
        this.f313293E = 1.0f;
        this.f313285A = Integer.MAX_VALUE;
        this.f313291D = Integer.MAX_VALUE;
        this.f313371z = 0;
        this.f313289C = 0;
        this.f313335h = false;
        this.f313295F = -1;
        this.f313297G = 1.0f;
        this.f313370y0 = false;
        boolean[] zArr = this.f313333g;
        zArr[0] = true;
        zArr[1] = true;
        this.f313306L = false;
        boolean[] zArr2 = this.f313319Y;
        zArr2[0] = false;
        zArr2[1] = false;
        this.f313337i = true;
        int[] iArr2 = this.f313369y;
        iArr2[0] = 0;
        iArr2[1] = 0;
        this.f313343l = -1;
        this.f313345m = -1;
    }

    /* renamed from: w */
    public int m242051w() {
        return this.f313330e0;
    }

    /* renamed from: w0 */
    public void m242052w0() {
        C77131e c77131eM241965L = m241965L();
        if (c77131eM241965L != null && (c77131eM241965L instanceof C77132f) && ((C77132f) m241965L()).m242074O1()) {
            return;
        }
        int size = this.f313318X.size();
        for (int i14 = 0; i14 < size; i14++) {
            this.f313318X.get(i14).m241938q();
        }
    }

    /* renamed from: x */
    public int m242053x() {
        if (this.f313358s0 == 8) {
            return 0;
        }
        return this.f313326c0;
    }

    /* renamed from: x0 */
    public void m242054x0() {
        this.f313351p = false;
        this.f313353q = false;
        this.f313355r = false;
        this.f313357s = false;
        int size = this.f313318X.size();
        for (int i14 = 0; i14 < size; i14++) {
            this.f313318X.get(i14).m241939r();
        }
    }

    /* renamed from: y */
    public float m242055y() {
        return this.f313350o0;
    }

    /* renamed from: y0 */
    public void mo242056y0(C59326c c59326c) {
        this.f313309O.m241940s(c59326c);
        this.f313310P.m241940s(c59326c);
        this.f313311Q.m241940s(c59326c);
        this.f313312R.m241940s(c59326c);
        this.f313313S.m241940s(c59326c);
        this.f313316V.m241940s(c59326c);
        this.f313314T.m241940s(c59326c);
        this.f313315U.m241940s(c59326c);
    }

    /* renamed from: z */
    public int m242057z() {
        return this.f313372z0;
    }

    /* renamed from: z0 */
    public final void m242058z0(StringBuilder sb4, String str, float f14, float f15) {
        if (f14 == f15) {
            return;
        }
        sb4.append(str);
        sb4.append(" :   ");
        sb4.append(f14);
        sb4.append(",\n");
    }

    public C77131e(int i14, int i15, int i16, int i17) {
        this.f313321a = false;
        this.f313323b = new AbstractC78696p[2];
        this.f313329e = null;
        this.f313331f = null;
        this.f313333g = new boolean[]{true, true};
        this.f313335h = false;
        this.f313337i = true;
        this.f313339j = false;
        this.f313341k = true;
        this.f313343l = -1;
        this.f313345m = -1;
        this.f313347n = new C71367f(this);
        this.f313351p = false;
        this.f313353q = false;
        this.f313355r = false;
        this.f313357s = false;
        this.f313359t = -1;
        this.f313361u = -1;
        this.f313363v = 0;
        this.f313365w = 0;
        this.f313367x = 0;
        this.f313369y = new int[2];
        this.f313371z = 0;
        this.f313285A = 0;
        this.f313287B = 1.0f;
        this.f313289C = 0;
        this.f313291D = 0;
        this.f313293E = 1.0f;
        this.f313295F = -1;
        this.f313297G = 1.0f;
        this.f313299H = new int[]{Integer.MAX_VALUE, Integer.MAX_VALUE};
        this.f313301I = 0.0f;
        this.f313303J = false;
        this.f313306L = false;
        this.f313307M = 0;
        this.f313308N = 0;
        this.f313309O = new C77130d(this, C77130d.b.LEFT);
        this.f313310P = new C77130d(this, C77130d.b.TOP);
        this.f313311Q = new C77130d(this, C77130d.b.RIGHT);
        this.f313312R = new C77130d(this, C77130d.b.BOTTOM);
        this.f313313S = new C77130d(this, C77130d.b.BASELINE);
        this.f313314T = new C77130d(this, C77130d.b.CENTER_X);
        this.f313315U = new C77130d(this, C77130d.b.CENTER_Y);
        C77130d c77130d = new C77130d(this, C77130d.b.CENTER);
        this.f313316V = c77130d;
        this.f313317W = new C77130d[]{this.f313309O, this.f313311Q, this.f313310P, this.f313312R, this.f313313S, c77130d};
        this.f313318X = new ArrayList<>();
        this.f313319Y = new boolean[2];
        b bVar = b.FIXED;
        this.f313320Z = new b[]{bVar, bVar};
        this.f313322a0 = null;
        this.f313328d0 = 0.0f;
        this.f313330e0 = -1;
        this.f313336h0 = 0;
        this.f313338i0 = 0;
        this.f313340j0 = 0;
        this.f313342k0 = 0;
        this.f313344l0 = 0;
        float f14 = f313284K0;
        this.f313350o0 = f14;
        this.f313352p0 = f14;
        this.f313356r0 = 0;
        this.f313358s0 = 0;
        this.f313360t0 = false;
        this.f313362u0 = null;
        this.f313364v0 = null;
        this.f313370y0 = false;
        this.f313372z0 = 0;
        this.f313286A0 = 0;
        this.f313292D0 = new float[]{-1.0f, -1.0f};
        this.f313294E0 = new C77131e[]{null, null};
        this.f313296F0 = new C77131e[]{null, null};
        this.f313298G0 = null;
        this.f313300H0 = null;
        this.f313302I0 = -1;
        this.f313304J0 = -1;
        this.f313332f0 = i14;
        this.f313334g0 = i15;
        this.f313324b0 = i16;
        this.f313326c0 = i17;
        m242001d();
    }

    public C77131e(int i14, int i15) {
        this(0, 0, i14, i15);
    }
}
