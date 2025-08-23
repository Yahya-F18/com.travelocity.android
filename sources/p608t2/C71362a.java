package p608t2;

import java.util.HashMap;
import p608t2.C71366e;
import p629u2.InterfaceC74668e;
import p660v2.C77130d;
import p660v2.C77131e;

/* compiled from: ConstraintReference.java */
/* renamed from: t2.a */
/* loaded from: classes.dex */
public class C71362a implements InterfaceC71365d {

    /* renamed from: a */
    public Object f285903a;

    /* renamed from: a0 */
    public float f285904a0;

    /* renamed from: b */
    public final C71366e f285905b;

    /* renamed from: b0 */
    public float f285906b0;

    /* renamed from: d0 */
    public C71363b f285910d0;

    /* renamed from: e0 */
    public C71363b f285912e0;

    /* renamed from: f0 */
    public Object f285914f0;

    /* renamed from: g0 */
    public C77131e f285916g0;

    /* renamed from: h0 */
    public HashMap<String, Integer> f285918h0;

    /* renamed from: i0 */
    public HashMap<String, Float> f285920i0;

    /* renamed from: c */
    public String f285907c = null;

    /* renamed from: d */
    public InterfaceC74668e f285909d = null;

    /* renamed from: e */
    public int f285911e = 0;

    /* renamed from: f */
    public int f285913f = 0;

    /* renamed from: g */
    public float f285915g = -1.0f;

    /* renamed from: h */
    public float f285917h = -1.0f;

    /* renamed from: i */
    public float f285919i = 0.5f;

    /* renamed from: j */
    public float f285921j = 0.5f;

    /* renamed from: k */
    public int f285922k = 0;

    /* renamed from: l */
    public int f285923l = 0;

    /* renamed from: m */
    public int f285924m = 0;

    /* renamed from: n */
    public int f285925n = 0;

    /* renamed from: o */
    public int f285926o = 0;

    /* renamed from: p */
    public int f285927p = 0;

    /* renamed from: q */
    public int f285928q = 0;

    /* renamed from: r */
    public int f285929r = 0;

    /* renamed from: s */
    public int f285930s = 0;

    /* renamed from: t */
    public int f285931t = 0;

    /* renamed from: u */
    public int f285932u = 0;

    /* renamed from: v */
    public int f285933v = 0;

    /* renamed from: w */
    public int f285934w = 0;

    /* renamed from: x */
    public int f285935x = 0;

    /* renamed from: y */
    public float f285936y = Float.NaN;

    /* renamed from: z */
    public float f285937z = Float.NaN;

    /* renamed from: A */
    public float f285877A = Float.NaN;

    /* renamed from: B */
    public float f285878B = Float.NaN;

    /* renamed from: C */
    public float f285879C = Float.NaN;

    /* renamed from: D */
    public float f285880D = Float.NaN;

    /* renamed from: E */
    public float f285881E = Float.NaN;

    /* renamed from: F */
    public float f285882F = Float.NaN;

    /* renamed from: G */
    public float f285883G = Float.NaN;

    /* renamed from: H */
    public float f285884H = Float.NaN;

    /* renamed from: I */
    public float f285885I = Float.NaN;

    /* renamed from: J */
    public int f285886J = 0;

    /* renamed from: K */
    public Object f285887K = null;

    /* renamed from: L */
    public Object f285888L = null;

    /* renamed from: M */
    public Object f285889M = null;

    /* renamed from: N */
    public Object f285890N = null;

    /* renamed from: O */
    public Object f285891O = null;

    /* renamed from: P */
    public Object f285892P = null;

    /* renamed from: Q */
    public Object f285893Q = null;

    /* renamed from: R */
    public Object f285894R = null;

    /* renamed from: S */
    public Object f285895S = null;

    /* renamed from: T */
    public Object f285896T = null;

    /* renamed from: U */
    public Object f285897U = null;

    /* renamed from: V */
    public Object f285898V = null;

    /* renamed from: W */
    public Object f285899W = null;

    /* renamed from: X */
    public Object f285900X = null;

    /* renamed from: Y */
    public Object f285901Y = null;

    /* renamed from: Z */
    public Object f285902Z = null;

    /* renamed from: c0 */
    public C71366e.c f285908c0 = null;

    /* compiled from: ConstraintReference.java */
    /* renamed from: t2.a$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f285938a;

        static {
            int[] iArr = new int[C71366e.c.values().length];
            f285938a = iArr;
            try {
                iArr[C71366e.c.LEFT_TO_LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f285938a[C71366e.c.LEFT_TO_RIGHT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f285938a[C71366e.c.RIGHT_TO_LEFT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f285938a[C71366e.c.RIGHT_TO_RIGHT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f285938a[C71366e.c.START_TO_START.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f285938a[C71366e.c.START_TO_END.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f285938a[C71366e.c.END_TO_START.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f285938a[C71366e.c.END_TO_END.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f285938a[C71366e.c.TOP_TO_TOP.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f285938a[C71366e.c.TOP_TO_BOTTOM.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f285938a[C71366e.c.BOTTOM_TO_TOP.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f285938a[C71366e.c.BOTTOM_TO_BOTTOM.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f285938a[C71366e.c.BASELINE_TO_BOTTOM.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f285938a[C71366e.c.BASELINE_TO_TOP.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f285938a[C71366e.c.BASELINE_TO_BASELINE.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f285938a[C71366e.c.CIRCULAR_CONSTRAINT.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f285938a[C71366e.c.CENTER_HORIZONTALLY.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                f285938a[C71366e.c.CENTER_VERTICALLY.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
        }
    }

    public C71362a(C71366e c71366e) {
        Object obj = C71363b.f285940j;
        this.f285910d0 = C71363b.m223211b(obj);
        this.f285912e0 = C71363b.m223211b(obj);
        this.f285918h0 = new HashMap<>();
        this.f285920i0 = new HashMap<>();
        this.f285905b = c71366e;
    }

    /* renamed from: A */
    public final C77131e m223142A(Object obj) {
        if (obj instanceof InterfaceC71365d) {
            return ((InterfaceC71365d) obj).mo223168a();
        }
        return null;
    }

    /* renamed from: B */
    public C71363b m223143B() {
        return this.f285910d0;
    }

    /* renamed from: C */
    public C71362a m223144C(C71363b c71363b) {
        return m223164W(c71363b);
    }

    /* renamed from: D */
    public C71362a m223145D(float f14) {
        this.f285919i = f14;
        return this;
    }

    /* renamed from: E */
    public C71362a m223146E() {
        if (this.f285887K != null) {
            this.f285908c0 = C71366e.c.LEFT_TO_LEFT;
            return this;
        }
        this.f285908c0 = C71366e.c.LEFT_TO_RIGHT;
        return this;
    }

    /* renamed from: F */
    public C71362a m223147F(Object obj) {
        this.f285908c0 = C71366e.c.LEFT_TO_LEFT;
        this.f285887K = obj;
        return this;
    }

    /* renamed from: G */
    public C71362a m223148G(Object obj) {
        this.f285908c0 = C71366e.c.LEFT_TO_RIGHT;
        this.f285888L = obj;
        return this;
    }

    /* renamed from: H */
    public C71362a mo223149H(int i14) {
        C71366e.c cVar = this.f285908c0;
        if (cVar == null) {
            this.f285922k = i14;
            this.f285923l = i14;
            this.f285924m = i14;
            this.f285925n = i14;
            this.f285926o = i14;
            this.f285927p = i14;
            return this;
        }
        switch (a.f285938a[cVar.ordinal()]) {
            case 1:
            case 2:
                this.f285922k = i14;
                break;
            case 3:
            case 4:
                this.f285923l = i14;
                break;
            case 5:
            case 6:
                this.f285924m = i14;
                break;
            case 7:
            case 8:
                this.f285925n = i14;
                break;
            case 9:
            case 10:
                this.f285926o = i14;
                break;
            case 11:
            case 12:
                this.f285927p = i14;
                break;
            case 13:
            case 14:
            case 15:
                this.f285934w = i14;
                break;
            case 16:
                this.f285906b0 = i14;
                break;
        }
        return this;
    }

    /* renamed from: I */
    public C71362a mo223150I(Object obj) {
        return mo223149H(this.f285905b.mo15737d(obj));
    }

    /* renamed from: J */
    public C71362a m223151J(int i14) {
        C71366e.c cVar = this.f285908c0;
        if (cVar == null) {
            this.f285928q = i14;
            this.f285929r = i14;
            this.f285930s = i14;
            this.f285931t = i14;
            this.f285932u = i14;
            this.f285933v = i14;
            return this;
        }
        switch (a.f285938a[cVar.ordinal()]) {
            case 1:
            case 2:
                this.f285928q = i14;
                break;
            case 3:
            case 4:
                this.f285929r = i14;
                break;
            case 5:
            case 6:
                this.f285930s = i14;
                break;
            case 7:
            case 8:
                this.f285931t = i14;
                break;
            case 9:
            case 10:
                this.f285932u = i14;
                break;
            case 11:
            case 12:
                this.f285933v = i14;
                break;
            case 13:
            case 14:
            case 15:
                this.f285935x = i14;
                break;
        }
        return this;
    }

    /* renamed from: K */
    public C71362a m223152K(Object obj) {
        return m223151J(this.f285905b.mo15737d(obj));
    }

    /* renamed from: L */
    public C71362a m223153L(float f14) {
        this.f285936y = f14;
        return this;
    }

    /* renamed from: M */
    public C71362a m223154M(float f14) {
        this.f285937z = f14;
        return this;
    }

    /* renamed from: N */
    public C71362a m223155N() {
        if (this.f285889M != null) {
            this.f285908c0 = C71366e.c.RIGHT_TO_LEFT;
            return this;
        }
        this.f285908c0 = C71366e.c.RIGHT_TO_RIGHT;
        return this;
    }

    /* renamed from: O */
    public C71362a m223156O(Object obj) {
        this.f285908c0 = C71366e.c.RIGHT_TO_LEFT;
        this.f285889M = obj;
        return this;
    }

    /* renamed from: P */
    public C71362a m223157P(Object obj) {
        this.f285908c0 = C71366e.c.RIGHT_TO_RIGHT;
        this.f285890N = obj;
        return this;
    }

    /* renamed from: Q */
    public C71362a m223158Q(float f14) {
        this.f285877A = f14;
        return this;
    }

    /* renamed from: R */
    public C71362a m223159R(float f14) {
        this.f285878B = f14;
        return this;
    }

    /* renamed from: S */
    public C71362a m223160S(float f14) {
        this.f285879C = f14;
        return this;
    }

    /* renamed from: T */
    public C71362a m223161T(float f14) {
        this.f285884H = f14;
        return this;
    }

    /* renamed from: U */
    public C71362a m223162U(float f14) {
        this.f285885I = f14;
        return this;
    }

    /* renamed from: V */
    public void m223163V(InterfaceC74668e interfaceC74668e) {
        this.f285909d = interfaceC74668e;
        if (interfaceC74668e != null) {
            mo223170b(interfaceC74668e.mo223168a());
        }
    }

    /* renamed from: W */
    public C71362a m223164W(C71363b c71363b) {
        this.f285912e0 = c71363b;
        return this;
    }

    /* renamed from: X */
    public void m223165X(int i14) {
        this.f285911e = i14;
    }

    /* renamed from: Y */
    public void m223166Y(float f14) {
        this.f285915g = f14;
    }

    /* renamed from: Z */
    public void m223167Z(String str) {
        this.f285907c = str;
    }

    @Override // p608t2.InterfaceC71365d
    /* renamed from: a */
    public C77131e mo223168a() {
        if (this.f285916g0 == null) {
            C77131e c77131eM223203t = m223203t();
            this.f285916g0 = c77131eM223203t;
            c77131eM223203t.m241950D0(this.f285914f0);
        }
        return this.f285916g0;
    }

    /* renamed from: a0 */
    public void m223169a0(int i14) {
        this.f285913f = i14;
    }

    @Override // p608t2.InterfaceC71365d
    public void apply() {
        if (this.f285916g0 == null) {
            return;
        }
        InterfaceC74668e interfaceC74668e = this.f285909d;
        if (interfaceC74668e != null) {
            interfaceC74668e.apply();
        }
        this.f285910d0.m223217h(this.f285905b, this.f285916g0, 0);
        this.f285912e0.m223217h(this.f285905b, this.f285916g0, 1);
        m223204u();
        m223182h(this.f285916g0, this.f285887K, C71366e.c.LEFT_TO_LEFT);
        m223182h(this.f285916g0, this.f285888L, C71366e.c.LEFT_TO_RIGHT);
        m223182h(this.f285916g0, this.f285889M, C71366e.c.RIGHT_TO_LEFT);
        m223182h(this.f285916g0, this.f285890N, C71366e.c.RIGHT_TO_RIGHT);
        m223182h(this.f285916g0, this.f285891O, C71366e.c.START_TO_START);
        m223182h(this.f285916g0, this.f285892P, C71366e.c.START_TO_END);
        m223182h(this.f285916g0, this.f285893Q, C71366e.c.END_TO_START);
        m223182h(this.f285916g0, this.f285894R, C71366e.c.END_TO_END);
        m223182h(this.f285916g0, this.f285895S, C71366e.c.TOP_TO_TOP);
        m223182h(this.f285916g0, this.f285896T, C71366e.c.TOP_TO_BOTTOM);
        m223182h(this.f285916g0, this.f285897U, C71366e.c.BOTTOM_TO_TOP);
        m223182h(this.f285916g0, this.f285898V, C71366e.c.BOTTOM_TO_BOTTOM);
        m223182h(this.f285916g0, this.f285899W, C71366e.c.BASELINE_TO_BASELINE);
        m223182h(this.f285916g0, this.f285900X, C71366e.c.BASELINE_TO_TOP);
        m223182h(this.f285916g0, this.f285901Y, C71366e.c.BASELINE_TO_BOTTOM);
        m223182h(this.f285916g0, this.f285902Z, C71366e.c.CIRCULAR_CONSTRAINT);
        int i14 = this.f285911e;
        if (i14 != 0) {
            this.f285916g0.m241974P0(i14);
        }
        int i15 = this.f285913f;
        if (i15 != 0) {
            this.f285916g0.m242011g1(i15);
        }
        float f14 = this.f285915g;
        if (f14 != -1.0f) {
            this.f285916g0.m241982T0(f14);
        }
        float f15 = this.f285917h;
        if (f15 != -1.0f) {
            this.f285916g0.m242022k1(f15);
        }
        this.f285916g0.m241972O0(this.f285919i);
        this.f285916g0.m242009f1(this.f285921j);
        C77131e c77131e = this.f285916g0;
        C71367f c71367f = c77131e.f313347n;
        c71367f.f286008f = this.f285936y;
        c71367f.f286009g = this.f285937z;
        c71367f.f286010h = this.f285877A;
        c71367f.f286011i = this.f285878B;
        c71367f.f286012j = this.f285879C;
        c71367f.f286013k = this.f285880D;
        c71367f.f286014l = this.f285881E;
        c71367f.f286015m = this.f285882F;
        c71367f.f286016n = this.f285884H;
        c71367f.f286017o = this.f285885I;
        c71367f.f286018p = this.f285883G;
        int i16 = this.f285886J;
        c71367f.f286020r = i16;
        c77131e.m242025l1(i16);
        HashMap<String, Integer> map = this.f285918h0;
        if (map != null) {
            for (String str : map.keySet()) {
                this.f285916g0.f313347n.m223256g(str, 902, this.f285918h0.get(str).intValue());
            }
        }
        HashMap<String, Float> map2 = this.f285920i0;
        if (map2 != null) {
            for (String str2 : map2.keySet()) {
                this.f285916g0.f313347n.m223255f(str2, 901, this.f285920i0.get(str2).floatValue());
            }
        }
    }

    @Override // p608t2.InterfaceC71365d
    /* renamed from: b */
    public void mo223170b(C77131e c77131e) {
        if (c77131e == null) {
            return;
        }
        this.f285916g0 = c77131e;
        c77131e.m241950D0(this.f285914f0);
    }

    /* renamed from: b0 */
    public void m223171b0(float f14) {
        this.f285917h = f14;
    }

    @Override // p608t2.InterfaceC71365d
    /* renamed from: c */
    public void mo223172c(Object obj) {
        this.f285903a = obj;
    }

    /* renamed from: c0 */
    public void m223173c0(Object obj) {
        this.f285914f0 = obj;
        C77131e c77131e = this.f285916g0;
        if (c77131e != null) {
            c77131e.m241950D0(obj);
        }
    }

    @Override // p608t2.InterfaceC71365d
    /* renamed from: d */
    public InterfaceC74668e mo223174d() {
        return this.f285909d;
    }

    /* renamed from: d0 */
    public C71362a m223175d0(C71363b c71363b) {
        this.f285910d0 = c71363b;
        return this;
    }

    /* renamed from: e */
    public void m223176e(String str, int i14) {
        this.f285918h0.put(str, Integer.valueOf(i14));
    }

    /* renamed from: e0 */
    public C71362a m223177e0() {
        if (this.f285891O != null) {
            this.f285908c0 = C71366e.c.START_TO_START;
            return this;
        }
        this.f285908c0 = C71366e.c.START_TO_END;
        return this;
    }

    /* renamed from: f */
    public void m223178f(String str, float f14) {
        if (this.f285920i0 == null) {
            this.f285920i0 = new HashMap<>();
        }
        this.f285920i0.put(str, Float.valueOf(f14));
    }

    /* renamed from: f0 */
    public C71362a m223179f0(Object obj) {
        this.f285908c0 = C71366e.c.START_TO_END;
        this.f285892P = obj;
        return this;
    }

    /* renamed from: g */
    public C71362a m223180g(float f14) {
        this.f285883G = f14;
        return this;
    }

    /* renamed from: g0 */
    public C71362a m223181g0(Object obj) {
        this.f285908c0 = C71366e.c.START_TO_START;
        this.f285891O = obj;
        return this;
    }

    @Override // p608t2.InterfaceC71365d
    public Object getKey() {
        return this.f285903a;
    }

    /* renamed from: h */
    public final void m223182h(C77131e c77131e, Object obj, C71366e.c cVar) {
        C77131e c77131eM223142A = m223142A(obj);
        if (c77131eM223142A == null) {
            return;
        }
        int[] iArr = a.f285938a;
        int i14 = iArr[cVar.ordinal()];
        switch (iArr[cVar.ordinal()]) {
            case 1:
                C77130d.b bVar = C77130d.b.LEFT;
                c77131e.mo242032o(bVar).m241923b(c77131eM223142A.mo242032o(bVar), this.f285922k, this.f285928q, false);
                break;
            case 2:
                c77131e.mo242032o(C77130d.b.LEFT).m241923b(c77131eM223142A.mo242032o(C77130d.b.RIGHT), this.f285922k, this.f285928q, false);
                break;
            case 3:
                c77131e.mo242032o(C77130d.b.RIGHT).m241923b(c77131eM223142A.mo242032o(C77130d.b.LEFT), this.f285923l, this.f285929r, false);
                break;
            case 4:
                C77130d.b bVar2 = C77130d.b.RIGHT;
                c77131e.mo242032o(bVar2).m241923b(c77131eM223142A.mo242032o(bVar2), this.f285923l, this.f285929r, false);
                break;
            case 5:
                C77130d.b bVar3 = C77130d.b.LEFT;
                c77131e.mo242032o(bVar3).m241923b(c77131eM223142A.mo242032o(bVar3), this.f285924m, this.f285930s, false);
                break;
            case 6:
                c77131e.mo242032o(C77130d.b.LEFT).m241923b(c77131eM223142A.mo242032o(C77130d.b.RIGHT), this.f285924m, this.f285930s, false);
                break;
            case 7:
                c77131e.mo242032o(C77130d.b.RIGHT).m241923b(c77131eM223142A.mo242032o(C77130d.b.LEFT), this.f285925n, this.f285931t, false);
                break;
            case 8:
                C77130d.b bVar4 = C77130d.b.RIGHT;
                c77131e.mo242032o(bVar4).m241923b(c77131eM223142A.mo242032o(bVar4), this.f285925n, this.f285931t, false);
                break;
            case 9:
                C77130d.b bVar5 = C77130d.b.TOP;
                c77131e.mo242032o(bVar5).m241923b(c77131eM223142A.mo242032o(bVar5), this.f285926o, this.f285932u, false);
                break;
            case 10:
                c77131e.mo242032o(C77130d.b.TOP).m241923b(c77131eM223142A.mo242032o(C77130d.b.BOTTOM), this.f285926o, this.f285932u, false);
                break;
            case 11:
                c77131e.mo242032o(C77130d.b.BOTTOM).m241923b(c77131eM223142A.mo242032o(C77130d.b.TOP), this.f285927p, this.f285933v, false);
                break;
            case 12:
                C77130d.b bVar6 = C77130d.b.BOTTOM;
                c77131e.mo242032o(bVar6).m241923b(c77131eM223142A.mo242032o(bVar6), this.f285927p, this.f285933v, false);
                break;
            case 13:
                c77131e.m242010g0(C77130d.b.BASELINE, c77131eM223142A, C77130d.b.BOTTOM, this.f285934w, this.f285935x);
                break;
            case 14:
                c77131e.m242010g0(C77130d.b.BASELINE, c77131eM223142A, C77130d.b.TOP, this.f285934w, this.f285935x);
                break;
            case 15:
                C77130d.b bVar7 = C77130d.b.BASELINE;
                c77131e.m242010g0(bVar7, c77131eM223142A, bVar7, this.f285934w, this.f285935x);
                break;
            case 16:
                c77131e.m242023l(c77131eM223142A, this.f285904a0, (int) this.f285906b0);
                break;
        }
    }

    /* renamed from: h0 */
    public C71362a m223183h0() {
        if (this.f285895S != null) {
            this.f285908c0 = C71366e.c.TOP_TO_TOP;
            return this;
        }
        this.f285908c0 = C71366e.c.TOP_TO_BOTTOM;
        return this;
    }

    /* renamed from: i */
    public C71362a m223184i() {
        this.f285908c0 = C71366e.c.BASELINE_TO_BASELINE;
        return this;
    }

    /* renamed from: i0 */
    public C71362a m223185i0(Object obj) {
        this.f285908c0 = C71366e.c.TOP_TO_BOTTOM;
        this.f285896T = obj;
        return this;
    }

    /* renamed from: j */
    public C71362a m223186j(Object obj) {
        this.f285908c0 = C71366e.c.BASELINE_TO_BASELINE;
        this.f285899W = obj;
        return this;
    }

    /* renamed from: j0 */
    public C71362a m223187j0(Object obj) {
        this.f285908c0 = C71366e.c.TOP_TO_TOP;
        this.f285895S = obj;
        return this;
    }

    /* renamed from: k */
    public C71362a m223188k(Object obj) {
        this.f285908c0 = C71366e.c.BASELINE_TO_BOTTOM;
        this.f285901Y = obj;
        return this;
    }

    /* renamed from: k0 */
    public C71362a m223189k0(float f14) {
        this.f285880D = f14;
        return this;
    }

    /* renamed from: l */
    public C71362a m223190l(Object obj) {
        this.f285908c0 = C71366e.c.BASELINE_TO_TOP;
        this.f285900X = obj;
        return this;
    }

    /* renamed from: l0 */
    public C71362a m223191l0(float f14) {
        this.f285881E = f14;
        return this;
    }

    /* renamed from: m */
    public C71362a m223192m() {
        if (this.f285897U != null) {
            this.f285908c0 = C71366e.c.BOTTOM_TO_TOP;
            return this;
        }
        this.f285908c0 = C71366e.c.BOTTOM_TO_BOTTOM;
        return this;
    }

    /* renamed from: m0 */
    public C71362a m223193m0(float f14) {
        this.f285882F = f14;
        return this;
    }

    /* renamed from: n */
    public C71362a m223194n(Object obj) {
        this.f285908c0 = C71366e.c.BOTTOM_TO_BOTTOM;
        this.f285898V = obj;
        return this;
    }

    /* renamed from: n0 */
    public C71362a m223195n0(float f14) {
        this.f285921j = f14;
        return this;
    }

    /* renamed from: o */
    public C71362a m223196o(Object obj) {
        this.f285908c0 = C71366e.c.BOTTOM_TO_TOP;
        this.f285897U = obj;
        return this;
    }

    /* renamed from: o0 */
    public C71362a m223197o0(int i14) {
        this.f285886J = i14;
        return this;
    }

    /* renamed from: p */
    public C71362a m223198p(Object obj, float f14, float f15) {
        this.f285902Z = m223208y(obj);
        this.f285904a0 = f14;
        this.f285906b0 = f15;
        this.f285908c0 = C71366e.c.CIRCULAR_CONSTRAINT;
        return this;
    }

    /* renamed from: p0 */
    public C71362a m223199p0(C71363b c71363b) {
        return m223175d0(c71363b);
    }

    /* renamed from: q */
    public C71362a m223200q() {
        C71366e.c cVar = this.f285908c0;
        if (cVar == null) {
            this.f285887K = null;
            this.f285888L = null;
            this.f285922k = 0;
            this.f285889M = null;
            this.f285890N = null;
            this.f285923l = 0;
            this.f285891O = null;
            this.f285892P = null;
            this.f285924m = 0;
            this.f285893Q = null;
            this.f285894R = null;
            this.f285925n = 0;
            this.f285895S = null;
            this.f285896T = null;
            this.f285926o = 0;
            this.f285897U = null;
            this.f285898V = null;
            this.f285927p = 0;
            this.f285899W = null;
            this.f285902Z = null;
            this.f285919i = 0.5f;
            this.f285921j = 0.5f;
            this.f285928q = 0;
            this.f285929r = 0;
            this.f285930s = 0;
            this.f285931t = 0;
            this.f285932u = 0;
            this.f285933v = 0;
            return this;
        }
        switch (a.f285938a[cVar.ordinal()]) {
            case 1:
            case 2:
                this.f285887K = null;
                this.f285888L = null;
                this.f285922k = 0;
                this.f285928q = 0;
                break;
            case 3:
            case 4:
                this.f285889M = null;
                this.f285890N = null;
                this.f285923l = 0;
                this.f285929r = 0;
                break;
            case 5:
            case 6:
                this.f285891O = null;
                this.f285892P = null;
                this.f285924m = 0;
                this.f285930s = 0;
                break;
            case 7:
            case 8:
                this.f285893Q = null;
                this.f285894R = null;
                this.f285925n = 0;
                this.f285931t = 0;
                break;
            case 9:
            case 10:
                this.f285895S = null;
                this.f285896T = null;
                this.f285926o = 0;
                this.f285932u = 0;
                break;
            case 11:
            case 12:
                this.f285897U = null;
                this.f285898V = null;
                this.f285927p = 0;
                this.f285933v = 0;
                break;
            case 15:
                this.f285899W = null;
                break;
            case 16:
                this.f285902Z = null;
                break;
        }
        return this;
    }

    /* renamed from: r */
    public C71362a m223201r() {
        m223177e0().m223200q();
        m223205v().m223200q();
        m223146E().m223200q();
        m223155N().m223200q();
        return this;
    }

    /* renamed from: s */
    public C71362a m223202s() {
        m223183h0().m223200q();
        m223184i().m223200q();
        m223192m().m223200q();
        return this;
    }

    /* renamed from: t */
    public C77131e m223203t() {
        return new C77131e(m223143B().m223220k(), m223209z().m223220k());
    }

    /* renamed from: u */
    public final void m223204u() {
        this.f285887K = m223208y(this.f285887K);
        this.f285888L = m223208y(this.f285888L);
        this.f285889M = m223208y(this.f285889M);
        this.f285890N = m223208y(this.f285890N);
        this.f285891O = m223208y(this.f285891O);
        this.f285892P = m223208y(this.f285892P);
        this.f285893Q = m223208y(this.f285893Q);
        this.f285894R = m223208y(this.f285894R);
        this.f285895S = m223208y(this.f285895S);
        this.f285896T = m223208y(this.f285896T);
        this.f285897U = m223208y(this.f285897U);
        this.f285898V = m223208y(this.f285898V);
        this.f285899W = m223208y(this.f285899W);
        this.f285900X = m223208y(this.f285900X);
        this.f285901Y = m223208y(this.f285901Y);
    }

    /* renamed from: v */
    public C71362a m223205v() {
        if (this.f285893Q != null) {
            this.f285908c0 = C71366e.c.END_TO_START;
            return this;
        }
        this.f285908c0 = C71366e.c.END_TO_END;
        return this;
    }

    /* renamed from: w */
    public C71362a m223206w(Object obj) {
        this.f285908c0 = C71366e.c.END_TO_END;
        this.f285894R = obj;
        return this;
    }

    /* renamed from: x */
    public C71362a m223207x(Object obj) {
        this.f285908c0 = C71366e.c.END_TO_START;
        this.f285893Q = obj;
        return this;
    }

    /* renamed from: y */
    public final Object m223208y(Object obj) {
        if (obj == null) {
            return null;
        }
        return !(obj instanceof C71362a) ? this.f285905b.m223243n(obj) : obj;
    }

    /* renamed from: z */
    public C71363b m223209z() {
        return this.f285912e0;
    }
}
