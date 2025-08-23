package p442n7;

/* compiled from: Target.java */
/* renamed from: n7.c */
/* loaded from: classes12.dex */
public final class C53795c {

    /* renamed from: e */
    public static final C53795c f215632e;

    /* renamed from: f */
    public static final C53795c f215633f;

    /* renamed from: g */
    public static final C53795c f215634g;

    /* renamed from: h */
    public static final C53795c f215635h;

    /* renamed from: i */
    public static final C53795c f215636i;

    /* renamed from: j */
    public static final C53795c f215637j;

    /* renamed from: a */
    public final float[] f215638a;

    /* renamed from: b */
    public final float[] f215639b;

    /* renamed from: c */
    public final float[] f215640c = new float[3];

    /* renamed from: d */
    public boolean f215641d = true;

    static {
        C53795c c53795c = new C53795c();
        f215632e = c53795c;
        m168637m(c53795c);
        m168640p(c53795c);
        C53795c c53795c2 = new C53795c();
        f215633f = c53795c2;
        m168639o(c53795c2);
        m168640p(c53795c2);
        C53795c c53795c3 = new C53795c();
        f215634g = c53795c3;
        m168636l(c53795c3);
        m168640p(c53795c3);
        C53795c c53795c4 = new C53795c();
        f215635h = c53795c4;
        m168637m(c53795c4);
        m168638n(c53795c4);
        C53795c c53795c5 = new C53795c();
        f215636i = c53795c5;
        m168639o(c53795c5);
        m168638n(c53795c5);
        C53795c c53795c6 = new C53795c();
        f215637j = c53795c6;
        m168636l(c53795c6);
        m168638n(c53795c6);
    }

    public C53795c() {
        float[] fArr = new float[3];
        this.f215638a = fArr;
        float[] fArr2 = new float[3];
        this.f215639b = fArr2;
        m168641r(fArr);
        m168641r(fArr2);
        m168653q();
    }

    /* renamed from: l */
    public static void m168636l(C53795c c53795c) {
        float[] fArr = c53795c.f215639b;
        fArr[1] = 0.26f;
        fArr[2] = 0.45f;
    }

    /* renamed from: m */
    public static void m168637m(C53795c c53795c) {
        float[] fArr = c53795c.f215639b;
        fArr[0] = 0.55f;
        fArr[1] = 0.74f;
    }

    /* renamed from: n */
    public static void m168638n(C53795c c53795c) {
        float[] fArr = c53795c.f215638a;
        fArr[1] = 0.3f;
        fArr[2] = 0.4f;
    }

    /* renamed from: o */
    public static void m168639o(C53795c c53795c) {
        float[] fArr = c53795c.f215639b;
        fArr[0] = 0.3f;
        fArr[1] = 0.5f;
        fArr[2] = 0.7f;
    }

    /* renamed from: p */
    public static void m168640p(C53795c c53795c) {
        float[] fArr = c53795c.f215638a;
        fArr[0] = 0.35f;
        fArr[1] = 1.0f;
    }

    /* renamed from: r */
    public static void m168641r(float[] fArr) {
        fArr[0] = 0.0f;
        fArr[1] = 0.5f;
        fArr[2] = 1.0f;
    }

    /* renamed from: a */
    public float m168642a() {
        return this.f215640c[1];
    }

    /* renamed from: b */
    public float m168643b() {
        return this.f215639b[2];
    }

    /* renamed from: c */
    public float m168644c() {
        return this.f215638a[2];
    }

    /* renamed from: d */
    public float m168645d() {
        return this.f215639b[0];
    }

    /* renamed from: e */
    public float m168646e() {
        return this.f215638a[0];
    }

    /* renamed from: f */
    public float m168647f() {
        return this.f215640c[2];
    }

    /* renamed from: g */
    public float m168648g() {
        return this.f215640c[0];
    }

    /* renamed from: h */
    public float m168649h() {
        return this.f215639b[1];
    }

    /* renamed from: i */
    public float m168650i() {
        return this.f215638a[1];
    }

    /* renamed from: j */
    public boolean m168651j() {
        return this.f215641d;
    }

    /* renamed from: k */
    public void m168652k() {
        int length = this.f215640c.length;
        float f14 = 0.0f;
        for (int i14 = 0; i14 < length; i14++) {
            float f15 = this.f215640c[i14];
            if (f15 > 0.0f) {
                f14 += f15;
            }
        }
        if (f14 != 0.0f) {
            int length2 = this.f215640c.length;
            for (int i15 = 0; i15 < length2; i15++) {
                float[] fArr = this.f215640c;
                float f16 = fArr[i15];
                if (f16 > 0.0f) {
                    fArr[i15] = f16 / f14;
                }
            }
        }
    }

    /* renamed from: q */
    public final void m168653q() {
        float[] fArr = this.f215640c;
        fArr[0] = 0.24f;
        fArr[1] = 0.52f;
        fArr[2] = 0.24f;
    }
}
