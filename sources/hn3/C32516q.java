package hn3;

/* compiled from: Dependency.java */
/* renamed from: hn3.q */
/* loaded from: classes10.dex */
public final class C32516q {

    /* renamed from: a */
    public final C32499a0<?> f122236a;

    /* renamed from: b */
    public final int f122237b;

    /* renamed from: c */
    public final int f122238c;

    public C32516q(Class<?> cls, int i14, int i15) {
        this((C32499a0<?>) C32499a0.m96196b(cls), i14, i15);
    }

    /* renamed from: a */
    public static C32516q m96271a(Class<?> cls) {
        return new C32516q(cls, 0, 2);
    }

    /* renamed from: b */
    public static String m96272b(int i14) {
        if (i14 == 0) {
            return "direct";
        }
        if (i14 == 1) {
            return "provider";
        }
        if (i14 == 2) {
            return "deferred";
        }
        throw new AssertionError("Unsupported injection: " + i14);
    }

    @Deprecated
    /* renamed from: h */
    public static C32516q m96273h(Class<?> cls) {
        return new C32516q(cls, 0, 0);
    }

    /* renamed from: i */
    public static C32516q m96274i(C32499a0<?> c32499a0) {
        return new C32516q(c32499a0, 0, 1);
    }

    /* renamed from: j */
    public static C32516q m96275j(Class<?> cls) {
        return new C32516q(cls, 0, 1);
    }

    /* renamed from: k */
    public static C32516q m96276k(C32499a0<?> c32499a0) {
        return new C32516q(c32499a0, 1, 0);
    }

    /* renamed from: l */
    public static C32516q m96277l(Class<?> cls) {
        return new C32516q(cls, 1, 0);
    }

    /* renamed from: m */
    public static C32516q m96278m(C32499a0<?> c32499a0) {
        return new C32516q(c32499a0, 1, 1);
    }

    /* renamed from: n */
    public static C32516q m96279n(Class<?> cls) {
        return new C32516q(cls, 1, 1);
    }

    /* renamed from: o */
    public static C32516q m96280o(Class<?> cls) {
        return new C32516q(cls, 2, 0);
    }

    /* renamed from: c */
    public C32499a0<?> m96281c() {
        return this.f122236a;
    }

    /* renamed from: d */
    public boolean m96282d() {
        return this.f122238c == 2;
    }

    /* renamed from: e */
    public boolean m96283e() {
        return this.f122238c == 0;
    }

    public boolean equals(Object obj) {
        if (obj instanceof C32516q) {
            C32516q c32516q = (C32516q) obj;
            if (this.f122236a.equals(c32516q.f122236a) && this.f122237b == c32516q.f122237b && this.f122238c == c32516q.f122238c) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: f */
    public boolean m96284f() {
        return this.f122237b == 1;
    }

    /* renamed from: g */
    public boolean m96285g() {
        return this.f122237b == 2;
    }

    public int hashCode() {
        return this.f122238c ^ ((((this.f122236a.hashCode() ^ 1000003) * 1000003) ^ this.f122237b) * 1000003);
    }

    public String toString() {
        StringBuilder sb4 = new StringBuilder("Dependency{anInterface=");
        sb4.append(this.f122236a);
        sb4.append(", type=");
        int i14 = this.f122237b;
        sb4.append(i14 == 1 ? "required" : i14 == 0 ? "optional" : "set");
        sb4.append(", injection=");
        sb4.append(m96272b(this.f122238c));
        sb4.append("}");
        return sb4.toString();
    }

    public C32516q(C32499a0<?> c32499a0, int i14, int i15) {
        this.f122236a = (C32499a0) C32525z.m96302c(c32499a0, "Null dependency anInterface.");
        this.f122237b = i14;
        this.f122238c = i15;
    }
}
